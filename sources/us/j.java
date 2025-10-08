package us;

import aw0.b3;
import aw0.t2;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gb0.i1;
import hb0.v0;
import kotlin.jvm.internal.o;
import p53.t0;
import v55.w;

/* loaded from: classes7.dex */
public final class j extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        String strJ = a3.j(R.string.f46568zi);
        o.f(strJ, "getString(...)");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 1, strJ);
        String strK = simpleMsgInfo instanceof g73.d ? ((g73.d) simpleMsgInfo).k() : "";
        ((i1) ((v0) n0.c(v0.class))).getClass();
        t2 t2VarG = b3.g(strK);
        boolean z16 = false;
        if (t2VarG == null) {
            recordDataItem.set(i16 + 2, 1);
            return false;
        }
        recordDataItem.set(i16 + 2, 4);
        m mVarC = n0.c(t0.class);
        o.f(mVarC, "getService(...)");
        String strJ5 = t0.J5((t0) mVarC, simpleMsgInfo, w.f378991s, strK, false, 8, null);
        if (!w6.k(strJ5)) {
            if (((gb0.c) ((dp4.m) n0.c(dp4.m.class))).sa(simpleMsgInfo.getLong(simpleMsgInfo.f236587d + 2)) <= 0) {
                recordDataItem.set(i16 + 2, 1);
            }
        }
        if (recordDataItem.getInteger(i16 + 2) == 4) {
            String strO = w6.o(strJ5);
            if (x8.K0(strO)) {
                strO = ez0.c.a(strJ5) ? "mp4" : "";
            } else {
                o.d(strO);
            }
            recordDataItem.n0(strO);
            String str = t2VarG.F;
            recordDataItem.Y0(str != null ? str : "");
            ao4.d dVar = new ao4.d();
            String strG = t2VarG.g();
            o.f(strG, "getRecvXml(...)");
            dVar.fromXml(strG);
            ao4.c cVarM = dVar.m();
            Integer numValueOf = Integer.valueOf(cVarM.getInteger(cVarM.f8312d + 10));
            if (!Boolean.valueOf(numValueOf.intValue() > 0).booleanValue()) {
                numValueOf = null;
            }
            recordDataItem.t0(numValueOf != null ? numValueOf.intValue() : t2VarG.f9976m);
            ao4.c cVarM2 = dVar.m();
            if (cVarM2.getString(cVarM2.f8312d + 4) != null && (!wk5.n0.K(r2))) {
                z16 = true;
            }
            if (z16) {
                ao4.c cVarM3 = dVar.m();
                recordDataItem.set(i16 + 11, Long.valueOf(cVarM3.getInteger(cVarM3.f8312d + 9)));
                ao4.c cVarM4 = dVar.m();
                recordDataItem.set(i16 + 7, Long.valueOf(cVarM4.getInteger(cVarM4.f8312d + 12)));
                ao4.c cVarM5 = dVar.m();
                recordDataItem.f1(cVarM5.getInteger(cVarM5.f8312d + 15));
                ao4.c cVarM6 = dVar.m();
                recordDataItem.e1(cVarM6.getInteger(cVarM6.f8312d + 16));
            } else {
                recordDataItem.set(i16 + 11, Long.valueOf(t2VarG.f9969f));
                ao4.c cVarM7 = dVar.m();
                recordDataItem.set(i16 + 7, Long.valueOf(cVarM7.getInteger(cVarM7.f8312d + 11)));
                ao4.c cVarM8 = dVar.m();
                recordDataItem.f1(cVarM8.getInteger(cVarM8.f8312d + 13));
                ao4.c cVarM9 = dVar.m();
                recordDataItem.e1(cVarM9.getInteger(cVarM9.f8312d + 14));
            }
        }
        return true;
    }
}
