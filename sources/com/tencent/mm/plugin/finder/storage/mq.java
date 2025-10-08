package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class mq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final mq f120053d = new mq();

    public mq() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u89c6\u9891\u53f7\u5c55\u793a\u8f6c\u53d1\u5230\u4f01\u4e1a\u5fae\u4fe1\u5165\u53e3", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_share_feed_wework_enable, false, 2, null);
        aVar.a("IS_ENABLE_SHARE_WEWORK", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
