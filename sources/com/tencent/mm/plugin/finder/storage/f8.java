package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f8 f119650d = new f8();

    public f8() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "\u8d34\u7247\u5e7f\u544a\u5b9e\u9645\u64ad\u653e\u65f6\u95f4\u9650\u5236(S)", null);
        aVar.a("FINDER_CROSS_PLATFORM_CARD_ACTUAL_DURATION_LIMIT", ph5.c0.i(-1, 0, 3, 5, 10), ph5.c0.i("default", "0", "3", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT));
        return aVar;
    }
}
