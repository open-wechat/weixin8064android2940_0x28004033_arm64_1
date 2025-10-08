package com.tencent.wechat.aff.emoticon;

import com.tencent.mm.vfs.w6;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import eo.i0;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
class ZIDL_QiUbpaAjB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public a f202698a;

    public boolean ZIDL_A(byte[] bArr, String str) {
        a aVar = this.f202698a;
        gf5.l lVar = (gf5.l) ZidlUtil.mmpbUnSerialize(gf5.l.f241796f, bArr);
        ((com.tencent.mm.feature.emoji.b) aVar).getClass();
        w6.v(str);
        return w6.S(str, i0.a(lVar)) != 0;
    }

    public byte[] ZIDL_B(String str) {
        String strN;
        ((com.tencent.mm.feature.emoji.b) this.f202698a).getClass();
        gf5.l lVar = new gf5.l();
        try {
            if (w6.k(str) && (strN = w6.N(str)) != null) {
                Charset charset = wk5.c.f393260a;
                byte[] bytes = strN.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                lVar.parseFrom(bytes);
                byte[] bytes2 = strN.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                lVar.f241798e = bytes2.length;
            }
        } catch (Exception e16) {
            System.out.println((Object) ("read file fail: " + e16.getMessage()));
        }
        return lVar.toByteArrayOrNull();
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202698a = (a) obj;
    }
}
