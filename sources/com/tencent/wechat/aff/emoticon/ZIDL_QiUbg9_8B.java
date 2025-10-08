package com.tencent.wechat.aff.emoticon;

import com.tencent.mm.vfs.q7;
import com.tencent.wechat.zidl2.ZidlBaseBridge;

/* loaded from: classes8.dex */
class ZIDL_QiUbg9_8B extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public b f202697a;

    public String ZIDL_A() {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        String strB = q7.b("emoticon-temp");
        return strB == null ? "" : strB;
    }

    public String ZIDL_B(int i16) {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    public String ZIDL_C(int i16) {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    public String ZIDL_D() {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        String strB = q7.b("emoticon-shared");
        return strB == null ? "" : strB;
    }

    public String ZIDL_E() {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        String strB = q7.b("emoticon-user-files");
        return strB == null ? "" : strB;
    }

    public String ZIDL_F() {
        ((com.tencent.mm.feature.emoji.d) this.f202697a).getClass();
        String strB = q7.b("emoticon-user-core");
        return strB == null ? "" : strB;
    }

    public String ZIDL_G(String str) {
        this.f202697a.getClass();
        return "";
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202697a = (b) obj;
    }
}
