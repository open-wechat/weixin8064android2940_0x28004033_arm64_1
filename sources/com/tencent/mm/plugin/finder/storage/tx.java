package com.tencent.mm.plugin.finder.storage;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* loaded from: classes6.dex */
public final class tx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final tx f120472d = new tx();

    public tx() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "\u53ea\u770b\u67d0\u4e2afeed", null);
        aVar.a("USERINFO_FINDER_CARE_FEED_TYPE_INT", ph5.c0.i(-1, 2, 4, 8), ph5.c0.i(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, "FINDER_FEED_PHOTO", "FINDER_FEED_VIDEO", "FINDER_FEED_MIX_MEDIA"));
        return aVar;
    }
}
