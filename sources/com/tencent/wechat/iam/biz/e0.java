package com.tencent.wechat.iam.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e0 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f203004b = new e0();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_pjvjmq0eK f203005a;

    public e0() {
        ZIDL_pjvjmq0eK zIDL_pjvjmq0eK = new ZIDL_pjvjmq0eK();
        this.f203005a = zIDL_pjvjmq0eK;
        this.zidlCreateName = "biz.IamBizProfileNativeToCppManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_biz", "aff_biz");
        zIDL_pjvjmq0eK.ZIDL_pjvjmq0eC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(int i16, int i17, z zVar) {
        this.f203005a.ZIDL_FV(this.nativeHandler, zVar, i16, i17);
    }

    public void b(int i16) {
        this.f203005a.ZIDL_C(this.nativeHandler, i16);
    }

    public void c(a0 a0Var) {
        this.f203005a.ZIDL_DV(this.nativeHandler, a0Var);
    }

    public void d(b0 b0Var) {
        this.f203005a.ZIDL_BV(this.nativeHandler, b0Var);
    }

    public void e(int i16, int i17, c0 c0Var) {
        this.f203005a.ZIDL_GV(this.nativeHandler, c0Var, i16, i17);
    }

    public void f(ArrayList arrayList) {
        this.f203005a.ZIDL_A(this.nativeHandler, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    public void g() {
        this.f203005a.ZIDL_H(this.nativeHandler);
    }

    public void h() {
        this.f203005a.ZIDL_I(this.nativeHandler);
    }

    public void i(String str, d0 d0Var) {
        this.f203005a.f202992a.put(str, d0Var);
    }

    public void j(String str) {
        this.f203005a.f202992a.remove(str);
    }
}
