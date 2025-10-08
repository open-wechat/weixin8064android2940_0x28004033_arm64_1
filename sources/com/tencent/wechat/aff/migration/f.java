package com.tencent.wechat.aff.migration;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.u;

/* loaded from: classes15.dex */
public class f extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final f f202951b = new f();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_t1VLdSnZK f202952a;

    public f() {
        ZIDL_t1VLdSnZK zIDL_t1VLdSnZK = new ZIDL_t1VLdSnZK();
        this.f202952a = zIDL_t1VLdSnZK;
        this.zidlCreateName = "affroam.MigrationManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_roam", "aff_biz");
        zIDL_t1VLdSnZK.ZIDL_t1VLdSnZC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public u a() {
        return (u) ZidlUtil.mmpbUnSerialize(u.f244811m, this.f202952a.ZIDL_F(this.nativeHandler));
    }

    public void b(String str, String str2) {
        this.f202952a.ZIDL_A(this.nativeHandler, str, str2);
    }

    public void c(e eVar) {
        this.f202952a.ZIDL_IV(this.nativeHandler, eVar);
    }

    public void d(String str, String str2) {
        this.f202952a.ZIDL_C(this.nativeHandler, str, str2);
    }

    public void e() {
        this.f202952a.ZIDL_K(this.nativeHandler);
    }

    public void f() {
        this.f202952a.ZIDL_B(this.nativeHandler);
    }
}
