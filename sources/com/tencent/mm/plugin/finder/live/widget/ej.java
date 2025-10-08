package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;

/* loaded from: classes3.dex */
public final class ej {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.ul f111702a;

    /* renamed from: b, reason: collision with root package name */
    public MagicRewardView f111703b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f111704c;

    public ej(com.tencent.mm.plugin.finder.live.plugin.ul plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f111702a = plugin;
    }

    public final void a(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayMagicRewardWidget", source.concat(" hideGift"), null);
        zs4.b.g(new aj(this));
    }
}
