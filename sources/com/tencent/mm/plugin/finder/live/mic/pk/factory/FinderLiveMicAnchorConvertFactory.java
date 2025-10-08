package com.tencent.mm.plugin.finder.live.mic.pk.factory;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import da2.a;
import fa2.b;
import fa2.c;
import fa2.f;
import fa2.i;
import fa2.l;
import fa2.n;
import fa2.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tb2.e;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/pk/factory/FinderLiveMicAnchorConvertFactory;", "Lc75/s;", "Lcom/tencent/mm/plugin/finder/convert/l2;", "createFinderEmptyConvert", "", "type", "Lc75/r;", "getItemConvert", "Ltb2/e;", "liveData", "Ltb2/e;", "getLiveData", "()Ltb2/e;", "Lda2/a;", "callback", "Lda2/a;", "getCallback", "()Lda2/a;", "<init>", "(Ltb2/e;Lda2/a;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveMicAnchorConvertFactory implements s {
    private final a callback;
    private final e liveData;

    public FinderLiveMicAnchorConvertFactory(e liveData, a aVar) {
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
        switch (type) {
            case 1:
                return new i(this.callback);
            case 2:
                return new n(this.callback);
            case 3:
                return new fa2.o();
            case 4:
                return new l(this.callback);
            case 5:
                return new c();
            case 6:
                return new f(this.liveData, this.callback);
            case 7:
                return new b(this.callback);
            case 8:
                return new fa2.s();
            case 9:
                return new f(this.liveData, this.callback);
            case 10:
                return new fa2.r();
            case 11:
                return new q(this.liveData, this.callback);
            default:
                return createFinderEmptyConvert();
        }
    }

    public final e getLiveData() {
        return this.liveData;
    }

    public /* synthetic */ FinderLiveMicAnchorConvertFactory(e eVar, a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this(eVar, (i16 & 2) != 0 ? null : aVar);
    }
}
