package com.tencent.mm.plugin.finder.live.gift;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import di5.l;
import i82.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/gift/FinderLiveChooseGiftFactory;", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "Lcom/tencent/mm/plugin/finder/live/plugin/rk;", "plugin", "Lcom/tencent/mm/plugin/finder/live/plugin/rk;", "getPlugin", "()Lcom/tencent/mm/plugin/finder/live/plugin/rk;", "Lkotlin/Function1;", "Lcom/tencent/mm/plugin/finder/live/plugin/si;", "Loh5/f0;", "bottomSheetClickListener", "Ldi5/l;", "getBottomSheetClickListener", "()Ldi5/l;", "<init>", "(Lcom/tencent/mm/plugin/finder/live/plugin/rk;Ldi5/l;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveChooseGiftFactory implements s {
    private final l bottomSheetClickListener;
    private final rk plugin;

    public FinderLiveChooseGiftFactory(rk plugin, l bottomSheetClickListener) {
        o.g(plugin, "plugin");
        o.g(bottomSheetClickListener, "bottomSheetClickListener");
        this.plugin = plugin;
        this.bottomSheetClickListener = bottomSheetClickListener;
    }

    public final l getBottomSheetClickListener() {
        return this.bottomSheetClickListener;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return new b(this.plugin, this.bottomSheetClickListener);
    }

    public final rk getPlugin() {
        return this.plugin;
    }
}
