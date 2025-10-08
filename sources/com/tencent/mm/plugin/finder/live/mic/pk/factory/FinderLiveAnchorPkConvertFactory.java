package com.tencent.mm.plugin.finder.live.mic.pk.factory;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import da2.a;
import ea2.b;
import ea2.d;
import ea2.h;
import ea2.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tb2.e;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/pk/factory/FinderLiveAnchorPkConvertFactory;", "Lc75/s;", "Lcom/tencent/mm/plugin/finder/convert/l2;", "createFinderEmptyConvert", "", "type", "Lc75/r;", "getItemConvert", "Ltb2/e;", "liveData", "Ltb2/e;", "getLiveData", "()Ltb2/e;", "Lda2/a;", "callback", "Lda2/a;", "getCallback", "()Lda2/a;", "<init>", "(Ltb2/e;Lda2/a;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAnchorPkConvertFactory implements s {
    private final a callback;
    private final e liveData;

    public FinderLiveAnchorPkConvertFactory(e liveData, a aVar) {
        o.g(liveData, "liveData");
        this.liveData = liveData;
        this.callback = aVar;
    }

    private final l2 createFinderEmptyConvert() {
        String str = z.f182616a;
        m2.o("RecyclerViewAdapterEx", "type invalid", new Object[0]);
        return new l2();
    }

    public final a getCallback() {
        return this.callback;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return type == 1 ? new i() : type == 2 ? new b(this.liveData, this.callback) : type == 3 ? new d(this.liveData, this.callback) : type == 4 ? new ea2.r() : type == -10000 ? new h() : createFinderEmptyConvert();
    }

    public final e getLiveData() {
        return this.liveData;
    }

    public /* synthetic */ FinderLiveAnchorPkConvertFactory(e eVar, a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this(eVar, (i16 & 2) != 0 ? null : aVar);
    }
}
