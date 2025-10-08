package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class b extends ZidlBaseCaller {

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_nneooqeyK f202781a;

    public b(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2, long j16) {
        ZIDL_nneooqeyK zIDL_nneooqeyK = new ZIDL_nneooqeyK();
        this.f202781a = zIDL_nneooqeyK;
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        this.refCntManagerHandler = j16;
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL_nneooqeyK.ZIDL_nneooqeyC(this, this.zidlCreateName, this.zidlSvrIdentity, null);
    }

    public void a(byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, ByteBuffer byteBuffer) {
        this.f202781a.ZIDL_D(this.nativeHandler, bArr, i16, i17, i18, i19, i26, i27, i28, i29, byteBuffer);
    }

    public g0 b() {
        return (g0) ZidlUtil.mmpbUnSerialize(g0.f202833f, this.f202781a.ZIDL_F(this.nativeHandler));
    }

    public int c(d0 d0Var) {
        return this.f202781a.ZIDL_A(this.nativeHandler, d0Var.toByteArrayOrNull());
    }

    public void d() {
        this.f202781a.ZIDL_B(this.nativeHandler);
    }

    public i e(byte[] bArr, int i16, int i17, float f16, float f17) {
        return (i) ZidlUtil.mmpbUnSerialize(i.f202847g, this.f202781a.ZIDL_C(this.nativeHandler, bArr, i16, i17, f16, f17));
    }

    public int f(int[] iArr, int i16, int i17, ByteBuffer byteBuffer) {
        return this.f202781a.ZIDL_E(this.nativeHandler, iArr, i16, i17, byteBuffer);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        a aVar = new a(this, this.nativeHandler);
        aVar.f202776c = this.nativeHandler;
        aVar.f202774a = this.zidlIdentity;
        aVar.f202775b = this.zidlSvrIdentity;
    }
}
