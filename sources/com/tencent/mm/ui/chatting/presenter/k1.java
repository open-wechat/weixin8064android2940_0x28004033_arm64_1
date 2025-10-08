package com.tencent.mm.ui.chatting.presenter;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import nt0.n8;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f189948d;

    /* renamed from: e */
    public final /* synthetic */ int f189949e;

    /* renamed from: f */
    public final /* synthetic */ u1 f189950f;

    public k1(u1 u1Var, boolean z16, int i16) {
        this.f189950f = u1Var;
        this.f189948d = z16;
        this.f189949e = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr;
        Cursor cursorA;
        LinkedList linkedList;
        String str;
        u1 u1Var;
        LinkedList linkedList2;
        Object[] objArr2;
        String str2;
        String str3;
        Cursor cursorA2;
        Cursor cursor;
        u1 u1Var2;
        LinkedList linkedList3;
        Cursor cursorA3;
        int i16;
        boolean z16 = this.f189948d;
        u1 u1Var3 = this.f189950f;
        if (z16) {
            if (u1Var3.f190019h == -1) {
                u1Var3.f190028t = ((k8) n8.b().v()).s4(u1Var3.f190018g);
            } else {
                u1Var3.f190028t = n8.b().k().k(u1Var3.f190018g, u1Var3.f190019h);
            }
        }
        int i17 = 200;
        int i18 = this.f189949e;
        if (i18 >= 0 && (i16 = u1Var3.f190028t - i18) > 200) {
            i17 = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "offset:%s limit:%s", Integer.valueOf(i18), Integer.valueOf(i17));
        LinkedList linkedList4 = new LinkedList();
        long j16 = u1Var3.f190019h;
        ArrayList arrayList = u1Var3.f190016e;
        if (j16 == -1) {
            cursorA = ((k8) n8.b().v()).r1(u1Var3.f190018g, arrayList.size() - u1Var3.f190027s, i17);
            objArr = null;
        } else {
            com.tencent.mm.storage.v vVarK = n8.b().k();
            String str4 = u1Var3.f190018g;
            long j17 = u1Var3.f190019h;
            int size = arrayList.size() - u1Var3.f190027s;
            vVarK.getClass();
            if (str4 == null || str4.length() == 0) {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatMessageStorage", "getImgMessage fail, argument is invalid", null);
                cursorA = null;
            } else {
                String strE = vVarK.e(str4);
                StringBuilder sb6 = new StringBuilder("select * from ( select * from ");
                sb6.append(strE);
                sb6.append("  INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  where");
                sb6.append(vVarK.i(str4));
                sb6.append(vVarK.n(str4, j17));
                sb6.append("AND type IN (3,39,13,43,62,44,268435505,486539313) order by createTime DESC limit ");
                vVarK.f183377a.getClass();
                sb6.append(i17);
                sb6.append(" OFFSET ");
                sb6.append(size);
                sb6.append(") order by createTime ASC ");
                String string = sb6.toString();
                objArr = null;
                cursorA = vVarK.d().a(string, null, 0);
            }
        }
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] NULL == cursor ", objArr);
            return;
        }
        long j18 = 0;
        while (cursorA.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                if (j18 != jA) {
                    linkedList4.add(new com.tencent.mm.ui.chatting.adapter.w(i8Var.getCreateTime()));
                    u1Var3.f190027s++;
                }
                linkedList4.add(new com.tencent.mm.ui.chatting.adapter.w(i8Var));
                j18 = jA;
            } catch (Throwable th6) {
                cursorA.close();
                throw th6;
            }
        }
        cursorA.close();
        LinkedList linkedList5 = new LinkedList();
        if (linkedList4.size() - u1Var3.f190027s == i17) {
            long j19 = ((com.tencent.mm.ui.chatting.adapter.w) linkedList4.get(0)).f186813d;
            long jB = com.tencent.mm.ui.gridviewheaders.a.e().b(j19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] list size:%s start:%s end:%s", Integer.valueOf(linkedList4.size()), Long.valueOf(jB), Long.valueOf(j19));
            if (u1Var3.f190019h == -1) {
                s53.e0 e0VarV = n8.b().v();
                String str5 = u1Var3.f190018g;
                k8 k8Var = (k8) e0VarV;
                k8Var.getClass();
                if (str5 == null || str5.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", null);
                    cursorA3 = null;
                } else {
                    cursorA3 = k8Var.f183579r.a("select * from " + k8Var.ya(str5) + " where" + k8Var.Ba(str5) + "AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime >= " + jB + " AND createTime< " + j19 + " order by createTime ASC", null, 2);
                }
                cursor = cursorA3;
                u1Var = u1Var3;
                linkedList2 = linkedList4;
                str = "MicroMsg.MediaHistoryGalleryPresenter";
            } else {
                com.tencent.mm.storage.v vVarK2 = n8.b().k();
                str = "MicroMsg.MediaHistoryGalleryPresenter";
                String str6 = u1Var3.f190018g;
                long j26 = u1Var3.f190019h;
                vVarK2.getClass();
                if (str6 == null) {
                    u1Var = u1Var3;
                    linkedList2 = linkedList4;
                    objArr2 = 0;
                    str2 = "MicroMsg.BizChatMessageStorage";
                    str3 = "getImgMessage fail, argument is invalid";
                } else if (str6.length() == 0) {
                    u1Var = u1Var3;
                    linkedList2 = linkedList4;
                    str2 = "MicroMsg.BizChatMessageStorage";
                    str3 = "getImgMessage fail, argument is invalid";
                    objArr2 = 0;
                } else {
                    linkedList2 = linkedList4;
                    String strE2 = vVarK2.e(str6);
                    u1Var = u1Var3;
                    StringBuilder sb7 = new StringBuilder("select * from ");
                    sb7.append(strE2);
                    sb7.append("  INDEXED BY bizmessageBizChatIdTypeCreateTimeIndex  where");
                    sb7.append(vVarK2.n(str6, j26));
                    sb7.append("AND type IN (3,39,13,43,62,44,268435505,486539313) AND createTime >= ");
                    vVarK2.f183377a.getClass();
                    sb7.append(jB);
                    sb7.append(" AND createTime< ");
                    sb7.append(j19);
                    sb7.append(" order by createTime ASC");
                    cursorA2 = vVarK2.d().a(sb7.toString(), null, 0);
                    cursor = cursorA2;
                }
                com.tencent.mm.sdk.platformtools.m2.e(str2, str3, objArr2);
                cursorA2 = objArr2;
                cursor = cursorA2;
            }
            Date date = new Date(j19);
            long jA2 = com.tencent.mm.ui.gridviewheaders.a.e().a(date);
            while (cursor != null) {
                try {
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    i8 i8Var2 = new i8();
                    i8Var2.convertFrom(cursor);
                    long jA3 = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var2.getCreateTime()));
                    if (jA2 == jA3 || com.tencent.mm.ui.gridviewheaders.a.e().a(date) == jA3) {
                        u1Var2 = u1Var;
                        if (linkedList2.size() > 0 && linkedList5.size() == 0) {
                            linkedList3 = linkedList2;
                            linkedList5.add(0, (com.tencent.mm.ui.chatting.adapter.w) linkedList3.remove(0));
                        }
                        linkedList5.add(new com.tencent.mm.ui.chatting.adapter.w(i8Var2));
                        linkedList2 = linkedList3;
                        u1Var = u1Var2;
                    } else {
                        linkedList5.add(new com.tencent.mm.ui.chatting.adapter.w(i8Var2.getCreateTime()));
                        u1Var2 = u1Var;
                        u1Var2.f190027s++;
                        jA2 = jA3;
                    }
                    linkedList3 = linkedList2;
                    linkedList5.add(new com.tencent.mm.ui.chatting.adapter.w(i8Var2));
                    linkedList2 = linkedList3;
                    u1Var = u1Var2;
                } catch (Throwable th7) {
                    cursor.close();
                    throw th7;
                }
            }
            linkedList = linkedList2;
            if (cursor != null) {
                cursor.close();
            }
        } else {
            linkedList = linkedList4;
            str = "MicroMsg.MediaHistoryGalleryPresenter";
        }
        LinkedList linkedList6 = new LinkedList();
        linkedList6.addAll(linkedList5);
        linkedList6.addAll(linkedList);
        com.tencent.mm.sdk.platformtools.m2.j(str, "[loadData] linkedList:%s linkedList1:%s finalAddList:%s", Integer.valueOf(linkedList.size()), Integer.valueOf(linkedList5.size()), Integer.valueOf(linkedList6.size()));
        x3.h(new j1(this, linkedList6));
    }
}
