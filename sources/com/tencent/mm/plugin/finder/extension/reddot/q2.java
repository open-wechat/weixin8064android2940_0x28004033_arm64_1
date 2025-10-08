package com.tencent.mm.plugin.finder.extension.reddot;

import android.database.Cursor;
import com.tencent.mm.autogen.mmdata.rpt.FinderExceptionDetectStruct;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class q2 extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f99995e = {ht4.l0.getCreateSQLs(ra.Q, "FinderRedDotInfo2")};

    /* renamed from: d */
    public final ht4.i0 f99996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(ht4.i0 db6) {
        super(db6, ra.Q, "FinderRedDotInfo2", gl.u4.f252857u);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = ra.Q;
        this.f99996d = db6;
    }

    public final void G0(ra raVar) {
        lk2 lk2Var;
        lk2 lk2Var2;
        String str = raVar != null ? raVar.field_tips_uuid : null;
        if (str == null || str.length() == 0) {
            StringBuilder sb6 = new StringBuilder("[fallbackTipsUuid] tips_uuid=");
            sb6.append((raVar == null || (lk2Var2 = raVar.field_ctrInfo) == null) ? null : lk2Var2.f404151x);
            sb6.append(" field_tipsId=");
            sb6.append(raVar != null ? raVar.field_tipsId : null);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotCtrInfoStorage", sb6.toString(), null);
            String str2 = (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : lk2Var.f404151x;
            if (!(str2 == null || str2.length() == 0) && raVar != null) {
                lk2 lk2Var3 = raVar.field_ctrInfo;
                raVar.field_tips_uuid = lk2Var3 != null ? lk2Var3.f404151x : null;
            }
            String str3 = raVar != null ? raVar.field_tips_uuid : null;
            if (!(str3 == null || str3.length() == 0) || raVar == null) {
                return;
            }
            lk2 lk2Var4 = raVar.field_ctrInfo;
            raVar.field_tips_uuid = lk2Var4 != null ? lk2Var4.f404138h : null;
        }
    }

    public final LinkedList O0(String table) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(table, "table");
        LinkedList linkedList = new LinkedList();
        ht4.i0 i0Var = this.f99996d;
        ht4.e0 e0Var = ra.Q;
        Cursor cursorL = i0Var.l(table, ra.Q.f264827c, null, null, null, null, null);
        if (cursorL != null) {
            try {
                if (cursorL.moveToFirst()) {
                    do {
                        ra raVar = new ra();
                        raVar.convertFrom(cursorL);
                        G0(raVar);
                        if (raVar.field_ctrInfo == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfoStorage", "delete[" + delete(raVar.systemRowid) + "] table=" + table + " tips_uuid=" + raVar.field_tips_uuid + " tipsId=" + raVar.field_tipsId, null);
                        } else {
                            linkedList.add(raVar);
                        }
                    } while (cursorL.moveToNext());
                }
                ai5.b.a(cursorL, null);
            } finally {
            }
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // ht4.l0
    /* renamed from: R0 */
    public boolean replace(ra raVar, boolean z16) throws Throwable {
        boolean zH;
        int iUpdate = 0;
        if (raVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfoStorage", "[replace] failure!", null);
            return false;
        }
        G0(raVar);
        String str = raVar.field_tips_uuid;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotCtrInfoStorage", "tips_uuid is null! " + raVar, null);
            zH = false;
        } else {
            lt4.i0 i0Var = gl.u4.f252855s;
            lt4.a TIPS_UUID = gl.u4.f252856t;
            kotlin.jvm.internal.o.f(TIPS_UUID, "TIPS_UUID");
            lt4.d0 d0VarH = i0Var.h(TIPS_UUID);
            String field_tips_uuid = raVar.field_tips_uuid;
            kotlin.jvm.internal.o.f(field_tips_uuid, "field_tips_uuid");
            d0VarH.f300465d = TIPS_UUID.j(field_tips_uuid);
            zH = d0VarH.a().h(this.f99996d);
        }
        try {
            iUpdate = zH ? super.update(raVar, new String[0]) : super.insert(raVar);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.RedDotCtrInfoStorage", e16, "isExist=" + zH + " tips_uuid=" + raVar.field_tips_uuid + " tipsId=" + raVar.field_tipsId, new Object[iUpdate]);
            FinderExceptionDetectStruct finderExceptionDetectStruct = new FinderExceptionDetectStruct();
            finderExceptionDetectStruct.f53885d = finderExceptionDetectStruct.b("InnerVersion", "1", true);
            finderExceptionDetectStruct.f53886e = 10003L;
            finderExceptionDetectStruct.k();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfoStorage", "[replace] ret=" + iUpdate + " isExist=" + zH + " tips_uuid=" + raVar.field_tips_uuid + " tipsId=" + raVar.field_tipsId, null);
        return iUpdate;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: x0 */
    public boolean delete(ra raVar, boolean z16, String... keys) {
        kotlin.jvm.internal.o.g(keys, "keys");
        if (raVar == null) {
            return false;
        }
        G0(raVar);
        lt4.i0 i0Var = gl.u4.f252855s;
        i0Var.getClass();
        lt4.a aVar = gl.u4.f252856t;
        String field_tips_uuid = raVar.field_tips_uuid;
        kotlin.jvm.internal.o.f(field_tips_uuid, "field_tips_uuid");
        lt4.h0 h0VarJ = aVar.j(field_tips_uuid);
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        int iF = new lt4.f(i0Var.c(), h0VarJ.c(), h0VarJ.e()).f(this.f99996d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotCtrInfoStorage", "[delete] ret=" + iF + " rowId=" + raVar.systemRowid + " tips_uuid=" + raVar.field_tips_uuid + " tipsId=" + raVar.field_tipsId + " isNotify=" + z16, null);
        return iF >= 0;
    }
}
