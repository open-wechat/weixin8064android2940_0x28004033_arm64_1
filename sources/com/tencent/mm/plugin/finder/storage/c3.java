package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c3 f119432d = new c3();

    public c3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5, "Feed\u951a\u70b9\u6700\u5c0f\u64ad\u653e\u65f6\u95f4\u70b9", null);
        o32.g.d(aVar, iw1.c0.clicfg_anchor_show_min_start_time, false, 2, null);
        aVar.a("FinderAnchorShowMinStartTime", ph5.c0.i(5, 10), ph5.c0.i("5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT));
        return aVar;
    }
}
