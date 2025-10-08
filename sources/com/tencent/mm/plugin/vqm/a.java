package com.tencent.mm.plugin.vqm;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class a extends ZidlBaseCaller {

    /* renamed from: b */
    public static final a f167286b = new a();

    /* renamed from: a */
    public final ZIDL_OwbsHO2QK f167287a;

    public a() {
        ZIDL_OwbsHO2QK zIDL_OwbsHO2QK = new ZIDL_OwbsHO2QK();
        this.f167287a = zIDL_OwbsHO2QK;
        this.zidlCreateName = "vqm.VQMAPI@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_vqm", "aff_biz");
        zIDL_OwbsHO2QK.ZIDL_OwbsHO2QC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(f fVar) {
        this.f167287a.ZIDL_B(this.nativeHandler, ZidlUtil.javaObjToJni2(fVar));
    }

    public void b() {
        this.f167287a.ZIDL_E(this.nativeHandler);
    }

    public long c() {
        return this.f167287a.ZIDL_K(this.nativeHandler);
    }

    public void d(d dVar, byte[] bArr) {
        this.f167287a.ZIDL_M(this.nativeHandler, dVar.f167318d, bArr);
    }

    public void e(b0 b0Var, byte[] bArr) {
        this.f167287a.ZIDL_G(this.nativeHandler, b0Var.f167315d, bArr);
    }

    public void launch() {
        this.f167287a.ZIDL_A(this.nativeHandler);
    }
}
