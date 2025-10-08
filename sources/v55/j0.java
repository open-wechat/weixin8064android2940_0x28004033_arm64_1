package v55;

import com.tencent.mm.sdk.platformtools.m2;
import wm4.a3;
import wm4.s3;

/* loaded from: classes4.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f378925a = new j0();

    public final boolean a() {
        boolean z16 = c1.f378898a.i(y.RepairerConfig_Global_ShowImageQuery_Int, 0) == 1;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_image_query_entrance, false);
        m2.j("MicroMsg.ImageQueryEntranceConfig", "getImageQueryEntranceConfig >> result: " + zNa + ", repairConfig: " + z16, null);
        return zNa || z16;
    }

    public final boolean b() {
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        a3 a3Var = a3.f393682a;
        ((lc0.a0) bv4.n0.c(lc0.a0.class)).getClass();
        s3 s3Var = s3.f393929a;
        String strF = a3Var.f("MODEL_CHAT_CLS_MODEL");
        boolean z16 = !(strF == null || strF.length() == 0);
        String strF2 = a3Var.f("MODEL_CHAT_CLS_MAP");
        boolean z17 = !(strF2 == null || strF2.length() == 0);
        String strF3 = a3Var.f("MODEL_FACE_FEATURE");
        boolean z18 = !(strF3 == null || strF3.length() == 0);
        String strA = s3Var.a("MODEL_OCR_REC_MODEL");
        boolean z19 = !(strA == null || strA.length() == 0);
        String strA2 = s3Var.a("MODEL_OCR_DET");
        boolean z26 = !(strA2 == null || strA2.length() == 0);
        String strA3 = s3Var.a("MODEL_OCR_REC_MAP");
        boolean z27 = !(strA3 == null || strA3.length() == 0);
        String strF4 = a3Var.f("MODEL_MOBILE_POLICY_DB");
        boolean z28 = !(strF4 == null || strF4.length() == 0);
        String strF5 = a3Var.f("MODEL_FACE_DETECT");
        boolean z29 = !(strF5 == null || strF5.length() == 0);
        String strF6 = a3Var.f("MODEL_FACE_ALIGNMENT");
        boolean z36 = !(strF6 == null || strF6.length() == 0);
        String strF7 = a3Var.f("MODEL_FACE3D_XBIN");
        boolean z37 = !(strF7 == null || strF7.length() == 0);
        m2.j("MicroMsg.ImageQueryEntranceConfig", "checkModelFileExit >> clsExit: " + z16 + ", clsClazzNameExit: " + z16 + ", faceExit: " + z18 + ", ocrExit: " + z19 + ", facePoliticalDbExit: " + z28 + ", ocrDetExit: " + z26 + ", ocrRecExit: " + z27 + ", detectModelPathExit: " + z29 + ", alignModelPathExit: " + z36 + ", coreModelPathExit: " + z37, null);
        return z16 && z17 && z18 && z19 && z26 && z27 && z29 && z28 && z36 && z37;
    }
}
