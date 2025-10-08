package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class ia extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ia f119816d = new ia();

    public ia() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "Feed\u5b89\u5168\u68c0\u67e5cgi\u8f6e\u8be2\u95f4\u9694", null);
        aVar.a("FINDER_FEED_SAFE_CHECK_INTERVAL_SEC", ph5.c0.i(0, 10, 20, 30), ph5.c0.i("\u7528\u540e\u53f0", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", PayuSecureEncrypt.ENCRYPT_VERSION_HASH));
        return aVar;
    }
}
