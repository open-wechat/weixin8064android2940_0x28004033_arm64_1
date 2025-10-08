package com.tencent.mm.plugin.finder.live.mic.pk.factory;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import da2.c;
import ea2.g;
import ea2.h;
import ea2.l;
import ea2.p;
import ea2.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tb2.e;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/pk/factory/FinderLiveVisitorLinkConvertFactory;", "Lc75/s;", "Lcom/tencent/mm/plugin/finder/convert/l2;", "createFinderEmptyConvert", "", "type", "Lc75/r;", "getItemConvert", "Ltb2/e;", "liveData", "Ltb2/e;", "getLiveData", "()Ltb2/e;", "Lda2/c;", "callback", "Lda2/c;", "getCallback", "()Lda2/c;", "<init>", "(Ltb2/e;Lda2/c;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorLinkConvertFactory implements s {
    private final c callback;
    private final e liveData;

    public FinderLiveVisitorLinkConvertFactory(e liveData, c callback) {
        o.g(liveData, "liveData");
        o.g(callback, "callback");
        this.liveData = liveData;
        this.callback = callback;
    }

    private final l2 createFinderEmptyConvert() {
        String str = z.f182616a;
        m2.o("RecyclerViewAdapterEx", "type invalid", new Object[0]);
        return new l2();
    }

    public final c getCallback() {
        return this.callback;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return type == 1 ? new ea2.o(this.liveData, this.callback) : type == 2 ? new p(this.liveData, this.callback) : type == 3 ? new q(this.liveData, this.callback) : type == 4 ? new l(this.liveData, this.callback) : type == -10000 ? new h() : type == 5 ? new g(this.liveData, this.callback) : createFinderEmptyConvert();
    }

    public final e getLiveData() {
        return this.liveData;
    }
}
