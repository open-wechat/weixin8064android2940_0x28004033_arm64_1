package com.tencent.wechat.aff.affroam;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l1 extends ZidlBaseCaller {

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_esFfd8OmK f202493a;

    public l1() {
        ZIDL_esFfd8OmK zIDL_esFfd8OmK = new ZIDL_esFfd8OmK();
        this.f202493a = zIDL_esFfd8OmK;
        this.zidlCreateName = "affroam.RoamBackupper@Create";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_esFfd8OmK.ZIDL_esFfd8OmC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public void a(ArrayList arrayList, boolean z16, h1 h1Var) {
        this.f202493a.ZIDL_GV(this.nativeHandler, h1Var, ZidlUtil.stringListToArray(arrayList), z16);
    }

    public void b(long j16, long j17, j1 j1Var) {
        this.f202493a.ZIDL_FV(this.nativeHandler, j1Var, j16, j17);
    }

    public long c(String str) {
        return this.f202493a.ZIDL_O(this.nativeHandler, str);
    }

    public int d(long j16) {
        return this.f202493a.ZIDL_B(this.nativeHandler, j16);
    }

    public void e(String str, long j16, long j17, String str2, k1 k1Var) {
        this.f202493a.ZIDL_KV(this.nativeHandler, k1Var, str, j16, j17, str2);
    }

    public p0 f(o oVar) {
        return (p0) ZidlUtil.mmpbUnSerialize(p0.f202533r, this.f202493a.ZIDL_D(this.nativeHandler, oVar.toByteArrayOrNull()));
    }

    public p0 g(l0 l0Var) {
        return (p0) ZidlUtil.mmpbUnSerialize(p0.f202533r, this.f202493a.ZIDL_E(this.nativeHandler, l0Var.toByteArrayOrNull()));
    }

    public void h(e eVar) {
        this.f202493a.ZIDL_H(this.nativeHandler, eVar.toByteArrayOrNull());
    }

    public void i() {
        this.f202493a.ZIDL_I(this.nativeHandler);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        i1 i1Var = new i1(this, this.nativeHandler);
        i1Var.f202456c = this.nativeHandler;
        i1Var.f202454a = this.zidlIdentity;
        i1Var.f202455b = this.zidlSvrIdentity;
    }
}
