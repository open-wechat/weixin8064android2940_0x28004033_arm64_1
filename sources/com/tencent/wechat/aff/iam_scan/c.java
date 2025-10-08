package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class c extends ZidlBaseCaller {

    /* renamed from: b */
    public static final c f202782b = new c();

    /* renamed from: a */
    public final ZIDL_l42KL3gzK f202783a;

    public c() {
        ZIDL_l42KL3gzK zIDL_l42KL3gzK = new ZIDL_l42KL3gzK();
        this.f202783a = zIDL_l42KL3gzK;
        this.zidlCreateName = "scan.AffQBarExtraManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_scan", "aff_biz");
        zIDL_l42KL3gzK.ZIDL_l42KL3gzC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public k a(String str, int i16, int i17, String str2, int i18, ByteBuffer byteBuffer) {
        return (k) ZidlUtil.mmpbUnSerialize(k.f202873g, this.f202783a.ZIDL_H(this.nativeHandler, str, i16, i17, str2, i18, byteBuffer));
    }

    public k b(String str, int i16, int i17, String str2, int i18, int i19, boolean z16, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, ByteBuffer byteBuffer6, f fVar, ByteBuffer byteBuffer7) {
        return (k) ZidlUtil.mmpbUnSerialize(k.f202873g, this.f202783a.ZIDL_I(this.nativeHandler, str, i16, i17, str2, i18, i19, z16, byteBuffer, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, fVar.toByteArrayOrNull(), byteBuffer7));
    }

    public int c(int i16, int i17, int i18, boolean z16) {
        return this.f202783a.ZIDL_A(this.nativeHandler, i16, i17, i18, z16);
    }

    public int d(ByteBuffer byteBuffer) {
        return this.f202783a.ZIDL_C(this.nativeHandler, byteBuffer);
    }

    public int e() {
        return this.f202783a.ZIDL_B(this.nativeHandler);
    }

    public int[] f(ByteBuffer byteBuffer, j jVar) {
        return this.f202783a.ZIDL_G(this.nativeHandler, byteBuffer, jVar.toByteArrayOrNull());
    }

    public int g(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16, int i17, int i18, int i19, int i26, int i27) {
        return this.f202783a.ZIDL_E(this.nativeHandler, byteBuffer, byteBuffer2, i16, i17, i18, i19, i26, i27);
    }

    public int h(int[] iArr, int i16, int i17, ByteBuffer byteBuffer) {
        return this.f202783a.ZIDL_D(this.nativeHandler, iArr, i16, i17, byteBuffer);
    }

    public int i(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16, int i17) {
        return this.f202783a.ZIDL_F(this.nativeHandler, byteBuffer, byteBuffer2, i16, i17);
    }
}
