package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g1 extends ZidlBaseCaller {

    /* renamed from: b */
    public static final g1 f202449b = new g1();

    /* renamed from: a */
    public final ZIDL_esFfJ9_ZpK f202450a;

    public g1() {
        ZIDL_esFfJ9_ZpK zIDL_esFfJ9_ZpK = new ZIDL_esFfJ9_ZpK();
        this.f202450a = zIDL_esFfJ9_ZpK;
        this.zidlCreateName = "affroam.RoamBackupPackageManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfJ9_ZpK.ZIDL_esFfJ9_ZpC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(ArrayList arrayList, b1 b1Var) {
        this.f202450a.ZIDL_AV(this.nativeHandler, b1Var, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    public void b(ArrayList arrayList, c1 c1Var) {
        this.f202450a.ZIDL_HV(this.nativeHandler, c1Var, ZidlUtil.longListToArray(arrayList));
    }

    public void c(boolean z16, d1 d1Var) {
        this.f202450a.ZIDL_CV(this.nativeHandler, d1Var, z16);
    }

    public void d(boolean z16, e1 e1Var) {
        this.f202450a.ZIDL_DV(this.nativeHandler, e1Var, z16);
    }

    public g e(long j16) {
        return (g) ZidlUtil.mmpbUnSerialize(g.f202439p, this.f202450a.ZIDL_E(this.nativeHandler, j16));
    }

    public void f(ArrayList arrayList, f1 f1Var) {
        this.f202450a.ZIDL_FV(this.nativeHandler, f1Var, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }
}
