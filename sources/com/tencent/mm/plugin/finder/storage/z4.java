package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z4 f120739d = new z4();

    public z4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(30, "\u5f39\u5e55\u70b9\u8d5e\u6570\u5916\u663e\u9608\u503c", null);
        aVar.a("FINDER_BULLET_LIKE_COUNT_SHOW_THRESHOLD", ph5.c0.i(1, 10, 30, 100), ph5.c0.i("1", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "100"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_video_bullet_like_count_threshold, false, 2, null);
        return aVar;
    }
}
