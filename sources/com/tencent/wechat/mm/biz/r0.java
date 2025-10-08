package com.tencent.wechat.mm.biz;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes8.dex */
public class r0 extends ZidlBaseCaller {

    /* renamed from: b */
    public static final r0 f203461b = new r0();

    /* renamed from: a */
    public final ZIDL_sfAZE4pW3K f203462a;

    public r0() {
        ZIDL_sfAZE4pW3K zIDL_sfAZE4pW3K = new ZIDL_sfAZE4pW3K();
        this.f203462a = zIDL_sfAZE4pW3K;
        this.zidlCreateName = "biz.BizDynamicCardMrg@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("aff_biz", "aff_biz");
        zIDL_sfAZE4pW3K.ZIDL_sfAZE4pW3C(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public boolean a(long j16, int i16) {
        return this.f203462a.ZIDL_F(this.nativeHandler, j16, i16);
    }

    public l2 b(int i16) {
        return (l2) ZidlUtil.mmpbUnSerialize(l2.f203292e, this.f203462a.ZIDL_B(this.nativeHandler, i16));
    }

    public void c(int i16, String str, String str2) {
        this.f203462a.ZIDL_A(this.nativeHandler, i16, str, str2);
    }

    public boolean d(long j16, String str) {
        return this.f203462a.ZIDL_E(this.nativeHandler, j16, str);
    }

    public boolean e(String str, String str2) {
        return this.f203462a.ZIDL_C(this.nativeHandler, str, str2);
    }

    public boolean f(String str, String str2) {
        return this.f203462a.ZIDL_D(this.nativeHandler, str, str2);
    }
}
