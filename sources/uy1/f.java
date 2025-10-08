package uy1;

import android.content.Intent;
import android.database.Cursor;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.ba;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import nt0.b2;
import nt0.n8;
import rg0.j1;

/* loaded from: classes6.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f376854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, Looper looper) {
        super(looper);
        this.f376854a = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (a3.f181960a == null || !j1.a()) {
            m2.s("MicroMsg.SubCoreExt", "notifyMsgChangeHandler wrong status", null);
            return;
        }
        Cursor cursorRawQuery = k.sa().rawQuery("select * from OpenMsgListener where (status = ?) ", "1");
        if (cursorRawQuery == null) {
            m2.j("MicroMsg.SubCoreExt", "notifyMsgChangeHandler getValidOpenMsgListener cu == null", null);
            return;
        }
        cursorRawQuery.getCount();
        if (cursorRawQuery.getCount() <= 0) {
            cursorRawQuery.close();
            m2.j("MicroMsg.SubCoreExt", "notifyMsgChangeHandler cu.getCount() <= 0", null);
            return;
        }
        try {
            if (cursorRawQuery.moveToFirst()) {
                HashMap map = new HashMap();
                synchronized (this.f376854a) {
                    map.putAll(this.f376854a.f376864h);
                    this.f376854a.f376864h.clear();
                }
                do {
                    LinkedList linkedList = new LinkedList();
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (map.entrySet() == null) {
                        m2.s("MicroMsg.SubCoreExt", "notifyMsgChangeHandler waitForNotify.entrySet() == null", null);
                        return;
                    }
                    x8 x8Var = new x8();
                    x8Var.convertFrom(cursorRawQuery);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_appId) || com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_packageName)) {
                        m2.s("MicroMsg.SubCoreExt", "notifyMsgChangeHandler wrong msgListener, appid = %s, package = %s", x8Var.field_appId, x8Var.field_packageName);
                    } else {
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            if (str == null) {
                                str = "";
                            }
                            Integer num = (Integer) entry.getValue();
                            p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(str);
                            if (p3VarP != null && !com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.l1()) && p3VarP.g1() <= 0) {
                                m2.j("MicroMsg.SubCoreExt", "notifyMsgChangeHandler no unread in conversation", null);
                            } else if (!b2.S(str) && !d3.E4(str) && !b2.E(str)) {
                                ba baVarX0 = k.ya().x0(x8Var.field_appId, str);
                                if (baVarX0 == null || com.tencent.mm.sdk.platformtools.x8.K0(baVarX0.field_openId) || com.tencent.mm.sdk.platformtools.x8.K0(baVarX0.field_username)) {
                                    Integer num2 = (Integer) this.f376854a.f376864h.get(str);
                                    if (num2 == null) {
                                        this.f376854a.f376864h.put(str, num);
                                    } else {
                                        this.f376854a.f376864h.put(str, Integer.valueOf(num2.intValue() + num.intValue()));
                                    }
                                    linkedList.add(str);
                                } else {
                                    arrayList.add(String.format("%s,%s,%s", baVarX0.field_openId, num, Long.valueOf(System.currentTimeMillis() - 1600)));
                                }
                            }
                        }
                        if (linkedList.size() > 0) {
                            m2.j("MicroMsg.SubCoreExt", "notifyMsgChangeHandler doGetGetUserInfoInApp", null);
                            this.f376854a.aa(x8Var.field_appId, linkedList);
                        }
                        if (arrayList.size() <= 0) {
                            cursorRawQuery.close();
                            m2.j("MicroMsg.SubCoreExt", "notifyMsgChangeHandler userDataList.size() <= 0", null);
                            return;
                        }
                        if (!(x8Var.field_status == 1)) {
                            m2.s("MicroMsg.SubCoreExt", "invalid msgListener, appid = %s, package = %s", x8Var.field_appId, x8Var.field_packageName);
                        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_appId) && !com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_packageName)) {
                            m2.j("MicroMsg.SubCoreExt", "notify app, appId = %s, package = %s", x8Var.field_appId, x8Var.field_packageName);
                            Intent intent = new Intent("com.tencent.mm.plugin.openapi.Intent.ACTION_NOTIFY_MSG");
                            intent.addCategory("com.tencent.mm.category." + x8Var.field_packageName);
                            if (eo.h.c(12)) {
                                intent.setFlags(32);
                            }
                            intent.putExtra("EXTRA_EXT_OPEN_NOTIFY_TYPE", "NEW_MESSAGE");
                            intent.putStringArrayListExtra("EXTRA_EXT_OPEN_USER_DATA", arrayList);
                            a3.f181960a.sendBroadcast(intent);
                        }
                    }
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        } catch (Exception e16) {
            m2.e("MicroMsg.SubCoreExt", "Exception in handleMessage, %s", e16.getMessage());
            cursorRawQuery.close();
        }
    }
}
