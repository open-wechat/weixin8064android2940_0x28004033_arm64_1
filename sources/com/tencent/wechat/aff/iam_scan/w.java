package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class w extends ZidlBaseCaller {

    /* renamed from: b */
    public static final w f202924b = new w();

    /* renamed from: a */
    public final ZIDL_hY0gdKVCK f202925a;

    public w() {
        ZIDL_hY0gdKVCK zIDL_hY0gdKVCK = new ZIDL_hY0gdKVCK();
        this.f202925a = zIDL_hY0gdKVCK;
        this.zidlCreateName = "scan.ScanDecodeQueue@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL_hY0gdKVCK.ZIDL_hY0gdKVCC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public void a(ByteBuffer byteBuffer, n nVar, u uVar) {
        this.f202925a.ZIDL_HV(this.nativeHandler, uVar, byteBuffer, nVar.toByteArrayOrNull());
    }

    public void b(d0 d0Var, v vVar) {
        this.f202925a.ZIDL_BV(this.nativeHandler, vVar, d0Var.toByteArrayOrNull());
    }

    public void c(String str, int i16) {
        this.f202925a.ZIDL_I(this.nativeHandler, str, i16);
    }

    public void d() {
        this.f202925a.ZIDL_C(this.nativeHandler);
    }

    public void e(boolean z16, int i16) {
        this.f202925a.ZIDL_J(this.nativeHandler, z16, i16);
    }

    public void f(f0 f0Var, s sVar) {
        this.f202925a.ZIDL_D(this.nativeHandler, f0Var.toByteArrayOrNull(), ZidlUtil.javaObjToJni2(sVar));
    }

    public void g(f0 f0Var) {
        this.f202925a.ZIDL_F(this.nativeHandler, f0Var.toByteArrayOrNull());
    }
}
