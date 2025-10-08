package jx3;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.sns.model.i4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mt3.u1;
import nt0.w1;
import rg0.j1;
import wq4.r84;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f284546a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f284547b;

    public final boolean a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isExpired", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
        boolean z16 = ((System.currentTimeMillis() / ((long) 1000)) - ((long) i16)) / 86400 >= ((long) i17);
        SnsMethodCalculate.markEndTimeMs("isExpired", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
        return z16;
    }

    public final List b() {
        r84 r84Var;
        String str;
        SnsMethodCalculate.markStartTimeMs("refreshUnreadFailedNotify", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
        int i16 = s5.f154916d;
        SnsMethodCalculate.markStartTimeMs("getListErrorInTimeLine", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        ArrayList arrayList = new ArrayList();
        a2 a2VarIc = l4.ic();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getTimeLineFeedAndPostCoverError", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("getTimeLineErrorAndPostCoverErrorSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        StringBuilder sb6 = new StringBuilder(" (sourceType & 2 != 0 )  AND ");
        a2.o2();
        sb6.append(a2.f156206u);
        sb6.append(" AND  (snsId = 0  ) ");
        String str2 = "select *,rowid from SnsInfo  where (" + sb6.toString() + ") OR (" + (a2.C + " AND " + a2.B) + ")";
        SnsMethodCalculate.markEndTimeMs("getTimeLineErrorAndPostCoverErrorSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorJ = a2VarIc.f156212d.j(str2, null);
        SnsMethodCalculate.markEndTimeMs("getTimeLineFeedAndPostCoverError", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        int count = cursorJ.getCount();
        if (count == 0) {
            cursorJ.close();
            m2.j("MicroMsg.SnsInfoStorageLogic", "getListErrorInTimeLine: originCount = 0", null);
            SnsMethodCalculate.markEndTimeMs("getListErrorInTimeLine", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        } else {
            cursorJ.moveToFirst();
            String strS = w1.s();
            do {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorJ);
                if (strS.equals(snsInfo.getUserName().trim())) {
                    try {
                        r84Var = (r84) new r84().parseFrom(snsInfo.field_postBuf);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
                    }
                    if (r84Var.f408867s != 0 && !r84Var.G) {
                        arrayList.add(snsInfo);
                    }
                }
            } while (cursorJ.moveToNext());
            cursorJ.close();
            m2.j("MicroMsg.SnsInfoStorageLogic", "getListErrorInTimeLine: before filter count:%d, after filter count:%d", Integer.valueOf(count), Integer.valueOf(arrayList.size()));
            SnsMethodCalculate.markEndTimeMs("getListErrorInTimeLine", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        }
        i4 i4VarHb = l4.Hb();
        i4VarHb.getClass();
        SnsMethodCalculate.markStartTimeMs("getFailedItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        LinkedList linkedList = i4VarHb.f154530a.f284531m;
        SnsMethodCalculate.markEndTimeMs("getFailedItem", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        kotlin.jvm.internal.o.f(linkedList, "getFailedItem(...)");
        ArrayList arrayList2 = new ArrayList(linkedList);
        if (!x8.L0(arrayList2)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                Object[] objArr = new Object[1];
                if (lVar == null) {
                    str = "null";
                } else {
                    str = "snsID:" + lVar.f284538d + ", type:" + lVar.f284540f + ", opTime:" + lVar.f284539e;
                }
                objArr[0] = str;
                m2.j("MicroMsg.SnsPostActionFailedHandler", "checkEnableShowErrorIcon errorComment:%s", objArr);
                if (lVar != null && a(lVar.f284539e, 7)) {
                    linkedList.remove(lVar);
                    u1.a(200, 1);
                }
            }
            if (!((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_error_comment_show_enable, true)) {
                m2.j("MicroMsg.SnsPostActionFailedHandler", "checkEnableShowErrorIcon not show comment error", null);
                linkedList.clear();
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            if (a(((SnsInfo) it5.next()).getCreateTime(), 7)) {
                it5.remove();
                u1.a(201, 1);
            }
        }
        LinkedList linkedList2 = new LinkedList(linkedList);
        linkedList2.addAll(arrayList);
        f284547b = !linkedList2.isEmpty();
        j1.u().d().w(589825, Boolean.valueOf(f284547b));
        m2.j("MicroMsg.SnsPostActionFailedHandler", "refreshUnreadFailedNotify count:" + linkedList2.size() + ", hadUnreadFailedNotify:" + f284547b, null);
        SnsMethodCalculate.markEndTimeMs("refreshUnreadFailedNotify", "com.tencent.mm.plugin.sns.snstimeline.SnsPostActionFailedHandler");
        return linkedList2;
    }
}
