package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class z4 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f100265e = {ht4.l0.getCreateSQLs(xa.P, "FinderRedDotFreqControl")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f100266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(ht4.i0 db6) {
        super(db6, xa.P, "FinderRedDotFreqControl", gl.t4.f252612w);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = xa.P;
        this.f100266d = db6;
    }

    @Override // ht4.l0, ht4.g0
    public boolean delete(ht4.f0 f0Var, boolean z16, String[] keys) {
        xa xaVar = (xa) f0Var;
        kotlin.jvm.internal.o.g(keys, "keys");
        if (xaVar == null) {
            return false;
        }
        lt4.i0 i0Var = gl.t4.f252610u;
        i0Var.getClass();
        lt4.a aVar = gl.t4.f252611v;
        String field_freqControlId = xaVar.field_freqControlId;
        kotlin.jvm.internal.o.f(field_freqControlId, "field_freqControlId");
        lt4.h0 h0VarJ = aVar.j(field_freqControlId);
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.c();
        lt4.e eVar = (lt4.e) h0VarJ;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        kotlin.jvm.internal.o.g(table, "table");
        ht4.i0 i0Var2 = this.f100266d;
        int iDelete = i0Var2 != null ? i0Var2.delete(table, strC, strArrE) : -1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfoStorage", "[delete] ret=" + iDelete + " rowId=" + xaVar.systemRowid + " id=" + xaVar.field_freqControlId + " path=" + xaVar.field_dicPath + " isNotify=" + z16, null);
        return iDelete >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var, boolean z16) throws Throwable {
        boolean zH;
        xa xaVar = (xa) f0Var;
        int iUpdate = 0;
        boolean z17 = false;
        if (xaVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfoStorage", "[replace] failure!", null);
        } else {
            String str = xaVar.field_freqControlId;
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqCtrlInfoStorage", "id is null! " + xaVar, null);
                zH = false;
            } else {
                lt4.i0 i0Var = gl.t4.f252610u;
                lt4.a FREQCONTROLID = gl.t4.f252611v;
                kotlin.jvm.internal.o.f(FREQCONTROLID, "FREQCONTROLID");
                lt4.d0 d0VarH = i0Var.h(FREQCONTROLID);
                String field_freqControlId = xaVar.field_freqControlId;
                kotlin.jvm.internal.o.f(field_freqControlId, "field_freqControlId");
                d0VarH.f300465d = FREQCONTROLID.j(field_freqControlId);
                zH = d0VarH.a().h(this.f100266d);
            }
            try {
                iUpdate = zH ? super.update(xaVar, new String[0]) : super.insert(xaVar);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.RedDotFreqCtrlInfoStorage", e16, "isExist=" + zH + " id=" + xaVar.field_freqControlId + " path=" + xaVar.field_dicPath, new Object[iUpdate]);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqCtrlInfoStorage", "[replace] ret=" + iUpdate + " isExist=" + zH + " id=" + xaVar.field_freqControlId + " path=" + xaVar.field_dicPath, null);
            z17 = iUpdate;
        }
        return z17;
    }
}
