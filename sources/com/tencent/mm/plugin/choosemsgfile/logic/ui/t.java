package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f90176d;

    /* renamed from: e */
    public final /* synthetic */ String f90177e;

    /* renamed from: f */
    public final /* synthetic */ boolean f90178f;

    /* renamed from: g */
    public final /* synthetic */ u f90179g;

    public t(u uVar, String str, String str2, boolean z16) {
        this.f90179g = uVar;
        this.f90176d = str;
        this.f90177e = str2;
        this.f90178f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Cursor cursorA;
        String str;
        String str2;
        String str3;
        LinkedList linkedList;
        Cursor cursorA2;
        LinkedList linkedList2;
        long j16;
        LinkedList linkedList3 = new LinkedList();
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        u uVar = this.f90179g;
        String str4 = uVar.f90146a;
        int i16 = uVar.f90183g;
        k8VarKa.getClass();
        if (str4 == null || str4.length() == 0) {
            m2.e("MicroMsg.MsgInfoStorage", "getAllFileMessage fail, argument is invalid", null);
            cursorA = null;
        } else {
            cursorA = k8VarKa.f183579r.a("select * from ( select * from " + k8VarKa.ya(str4) + " where" + k8VarKa.Ba(str4) + " AND type IN (3,39,13,43,62,44,49,1090519089,268435505)  order by createTime DESC limit 200 OFFSET " + i16 + ") order by createTime ASC ", null, 2);
        }
        if (cursorA == null) {
            m2.e("MicroMsg.ChooseMsgFileUIController", "[loadData] NULL == cursor ", null);
            return;
        }
        long j17 = 0;
        while (true) {
            try {
                boolean zMoveToNext = cursorA.moveToNext();
                str = uVar.f90146a;
                str2 = this.f90177e;
                str3 = this.f90176d;
                if (!zMoveToNext) {
                    break;
                }
                uVar.f90183g++;
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                fo1.a aVarA = go1.d.a(uVar.f90180d, i8Var, str, str3, str2);
                if (aVarA != null) {
                    long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                    if (j17 != jA) {
                        j16 = jA;
                        linkedList3.add(new fo1.c(uVar.f90180d, i8Var.getCreateTime()));
                        uVar.f90184h++;
                    } else {
                        j16 = jA;
                    }
                    linkedList3.add(aVarA);
                    j17 = j16;
                }
            } finally {
                cursorA.close();
            }
        }
        cursorA.close();
        LinkedList linkedList4 = new LinkedList();
        if (linkedList3.size() - uVar.f90184h == 200) {
            long jG = ((fo1.a) linkedList3.get(0)).g();
            String str5 = str3;
            long jB = com.tencent.mm.ui.gridviewheaders.a.e().b(jG);
            LinkedList linkedList5 = linkedList3;
            m2.j("MicroMsg.ChooseMsgFileUIController", "[loadData] list size:%s start:%s end:%s", Integer.valueOf(linkedList3.size()), Long.valueOf(jB), Long.valueOf(jG));
            k8 k8VarKa2 = ((u1) ((i3) j1.s(i3.class))).Ka();
            k8VarKa2.getClass();
            if (str == null || str.length() == 0) {
                cursorA2 = null;
                m2.e("MicroMsg.MsgInfoStorage", "getAllFileMessage fail, argument is invalid", null);
            } else {
                cursorA2 = k8VarKa2.f183579r.a("select * from " + k8VarKa2.ya(str) + " where" + k8VarKa2.Ba(str) + "AND type IN (3,39,13,43,62,44,49,1090519089,268435505) AND createTime >= " + jB + " AND createTime< " + jG + " order by createTime ASC", null, 2);
            }
            Date date = new Date(jG);
            long jA2 = com.tencent.mm.ui.gridviewheaders.a.e().a(date);
            while (cursorA != null) {
                try {
                    if (!cursorA.moveToNext()) {
                        break;
                    }
                    uVar.f90183g++;
                    i8 i8Var2 = new i8();
                    i8Var2.convertFrom(cursorA);
                    String str6 = str5;
                    fo1.a aVarA2 = go1.d.a(uVar.f90180d, i8Var2, str, str6, str2);
                    if (aVarA2 != null) {
                        long jA3 = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var2.getCreateTime()));
                        if (jA2 == jA3 || com.tencent.mm.ui.gridviewheaders.a.e().a(date) == jA3) {
                            if (linkedList5.size() > 0 && linkedList4.size() == 0) {
                                linkedList2 = linkedList5;
                                linkedList4.add(0, (fo1.a) linkedList2.remove(0));
                            }
                            linkedList4.add(aVarA2);
                        } else {
                            linkedList4.add(new fo1.c(uVar.f90180d, i8Var2.getCreateTime()));
                            uVar.f90184h++;
                            jA2 = jA3;
                        }
                        linkedList2 = linkedList5;
                        linkedList4.add(aVarA2);
                    } else {
                        linkedList2 = linkedList5;
                    }
                    linkedList5 = linkedList2;
                    str5 = str6;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            linkedList = linkedList5;
            if (cursorA != null) {
            }
        } else {
            linkedList = linkedList3;
        }
        int size = linkedList.size() + linkedList4.size();
        ArrayList arrayList = uVar.f90148c;
        arrayList.addAll(0, linkedList4);
        arrayList.addAll(linkedList4.size(), linkedList);
        linkedList.clear();
        linkedList4.clear();
        uVar.f90184h = 0;
        m2.j("MicroMsg.ChooseMsgFileUIController", "[loadData] %s", Integer.valueOf(arrayList.size()));
        x3.h(new s(this, size));
    }
}
