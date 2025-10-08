package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes7.dex */
public class s1 extends ZidlBaseCaller {

    /* renamed from: a */
    public final ZIDL_esFfH6f8K f202588a;

    public s1() {
        ZIDL_esFfH6f8K zIDL_esFfH6f8K = new ZIDL_esFfH6f8K();
        this.f202588a = zIDL_esFfH6f8K;
        this.zidlCreateName = "affroam.RoamDeviceManager@Create";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfH6f8K.ZIDL_esFfH6f8C(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public void a(n1 n1Var) {
        this.f202588a.ZIDL_DV(this.nativeHandler, n1Var);
    }

    public void b(q1 q1Var) {
        this.f202588a.ZIDL_EV(this.nativeHandler, q1Var);
    }

    public void c(r1 r1Var) {
        this.f202588a.ZIDL_HV(this.nativeHandler, r1Var);
    }

    public int d(String str) {
        return this.f202588a.ZIDL_B(this.nativeHandler, str);
    }

    public void e(String str, o1 o1Var) {
        this.f202588a.f202343a.put(str, o1Var);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        p1 p1Var = new p1(this, this.nativeHandler);
        p1Var.f202547c = this.nativeHandler;
        p1Var.f202545a = this.zidlIdentity;
        p1Var.f202546b = this.zidlSvrIdentity;
    }
}
