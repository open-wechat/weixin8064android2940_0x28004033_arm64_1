package com.tencent.mm.plugin.finder.storage;

import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes6.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d3 f119512d = new d3();

    public d3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5, "Feed\u951a\u70b9\u6c14\u6ce1\u5c55\u793a\u65f6\u95f4", null);
        o32.g.d(aVar, iw1.c0.clicfg_anchor_tips_min_duration, false, 2, null);
        aVar.a("FinderAnchorTipsMinDuration", ph5.c0.i(5, 10), ph5.c0.i("5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT));
        return aVar;
    }
}
