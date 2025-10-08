package wm4;

import com.tencent.mm.plugin.xlabeffect.IWaveVideoModelResMgr;
import com.tencent.mm.vfs.w6;

@cv4.b
/* loaded from: classes.dex */
public final class l2 extends bv4.w implements lb0.o {
    public int aa(String model) {
        kotlin.jvm.internal.o.g(model, "model");
        k2.f393808a.getClass();
        int iHashCode = model.hashCode();
        if (iHashCode != -594911873) {
            if (iHashCode != 435568920) {
                if (iHashCode == 1366516253 && model.equals("roi_facetext")) {
                    return 1;
                }
            } else if (model.equals("finder_sr")) {
                return 3;
            }
        } else if (model.equals("roi_saliencymap")) {
            return 2;
        }
        return 0;
    }

    public String da(int i16, int i17) {
        k2 k2Var = k2.f393808a;
        k2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "prepare: subtype=" + i16, null);
        String strA = k2Var.a(i16);
        if (k2.f393813f == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "getPathOccasionalCheckCount is initiated. subtype=" + i16, null);
            k2.f393812e.alive();
            kotlinx.coroutines.l.d(k2.f393811d, null, null, new j2(i16, null), 3, null);
        }
        k2.f393813f = (k2.f393813f + 1) % 10;
        if (strA == null) {
            strA = null;
        } else {
            boolean zK = w6.k(strA);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "prepareModel subtype=" + i16 + " modelFile: " + strA + " exist: " + zK, null);
            IWaveVideoModelResMgr iWaveVideoModelResMgr = k2.f393810c;
            if (zK) {
                iWaveVideoModelResMgr.setModelPathWithName(i16, strA);
                String strB = k2Var.b(i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "md5 ".concat(strB), null);
                iWaveVideoModelResMgr.setResFileMd5(i16, strB);
            } else {
                iWaveVideoModelResMgr.setModelPathWithName(i16, null);
                iWaveVideoModelResMgr.setResFileMd5(i16, "md5invalid");
                strA = null;
            }
        }
        if (strA != null) {
            k2Var.c(i16, i17);
            return strA;
        }
        k2Var.c(i16, -1);
        return null;
    }
}
