package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t1 extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final t1 f202600b = new t1();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_esFfzitsK f202601a;

    public t1() {
        ZIDL_esFfzitsK zIDL_esFfzitsK = new ZIDL_esFfzitsK();
        this.f202601a = zIDL_esFfzitsK;
        this.zidlCreateName = "affroam.RoamManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfzitsK.ZIDL_esFfzitsC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(boolean z16) {
        this.f202601a.ZIDL_G(this.nativeHandler, z16);
    }

    public void b(boolean z16) {
        this.f202601a.ZIDL_F(this.nativeHandler, z16);
    }

    public ArrayList c() {
        return ZidlUtil.mmpbListUnSerializeFromBasic(p0.f202533r, this.f202601a.ZIDL_M(this.nativeHandler));
    }

    public boolean d(long j16, ArrayList arrayList) {
        return this.f202601a.ZIDL_U(this.nativeHandler, j16, ZidlUtil.stringListToArray(arrayList));
    }

    public n e(long j16) {
        return (n) ZidlUtil.mmpbUnSerialize(n.f202505f, this.f202601a.ZIDL_O(this.nativeHandler, j16));
    }

    public t f() {
        return (t) ZidlUtil.mmpbUnSerialize(t.f202589e, this.f202601a.ZIDL_T(this.nativeHandler));
    }

    public k0 g(long j16) {
        return (k0) ZidlUtil.mmpbUnSerialize(k0.f202470y, this.f202601a.ZIDL_N(this.nativeHandler, j16));
    }

    public o0 h(long j16) {
        return (o0) ZidlUtil.mmpbUnSerialize(o0.f202519o, this.f202601a.ZIDL_P(this.nativeHandler, j16));
    }

    public int i(String str, String str2, String str3, boolean z16) {
        return this.f202601a.ZIDL_A(this.nativeHandler, str, str2, str3, z16);
    }

    public void j(e0 e0Var) {
        this.f202601a.ZIDL_D(this.nativeHandler, e0Var.toByteArrayOrNull());
    }

    public void k() {
        this.f202601a.ZIDL_C(this.nativeHandler);
    }

    public void l(long j16, long j17) {
        this.f202601a.ZIDL_R(this.nativeHandler, j16, j17);
    }

    public void m(long j16, long j17) {
        this.f202601a.ZIDL_Q(this.nativeHandler, j16, j17);
    }

    public void n(m0 m0Var) {
        this.f202601a.ZIDL_W(this.nativeHandler, m0Var.f202500d);
    }
}
