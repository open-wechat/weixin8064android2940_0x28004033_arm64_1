package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes7.dex */
public class e2 extends ZidlBaseCaller {

    /* renamed from: a */
    public final ZIDL_esFfkZCzK f202431a;

    public e2() {
        ZIDL_esFfkZCzK zIDL_esFfkZCzK = new ZIDL_esFfkZCzK();
        this.f202431a = zIDL_esFfkZCzK;
        this.zidlCreateName = "affroam.RoamTask@Create";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfkZCzK.ZIDL_esFfkZCzC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public p0 a() {
        return (p0) ZidlUtil.mmpbUnSerialize(p0.f202533r, this.f202431a.ZIDL_H(this.nativeHandler));
    }

    public float b() {
        return this.f202431a.ZIDL_I(this.nativeHandler);
    }

    public s0 c() {
        return (s0) ZidlUtil.mmpbUnSerialize(s0.f202581m, this.f202431a.ZIDL_R(this.nativeHandler));
    }

    public int d(p0 p0Var) {
        return this.f202431a.ZIDL_B(this.nativeHandler, p0Var.toByteArrayOrNull());
    }

    public void e(z1 z1Var) {
        this.f202431a.ZIDL_FV(this.nativeHandler, z1Var);
    }

    public void f(a2 a2Var) {
        this.f202431a.ZIDL_DV(this.nativeHandler, a2Var);
    }

    public void g(c2 c2Var) {
        this.f202431a.ZIDL_GV(this.nativeHandler, c2Var);
    }

    public void h(String str, v1 v1Var) {
        this.f202431a.f202361d.put(str, v1Var);
    }

    public void i(String str, x1 x1Var) {
        this.f202431a.f202364g.put(str, x1Var);
    }

    public void j(String str, y1 y1Var) {
        this.f202431a.f202358a.put(str, y1Var);
    }

    public void k(String str, b2 b2Var) {
        this.f202431a.f202359b.put(str, b2Var);
    }

    public void l(String str, d2 d2Var) {
        this.f202431a.f202363f.put(str, d2Var);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        w1 w1Var = new w1(this, this.nativeHandler);
        w1Var.f202627c = this.nativeHandler;
        w1Var.f202625a = this.zidlIdentity;
        w1Var.f202626b = this.zidlSvrIdentity;
    }
}
