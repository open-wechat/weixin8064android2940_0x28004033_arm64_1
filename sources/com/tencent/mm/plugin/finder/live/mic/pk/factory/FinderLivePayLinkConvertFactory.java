package com.tencent.mm.plugin.finder.live.mic.pk.factory;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/pk/factory/FinderLivePayLinkConvertFactory;", "Lc75/s;", "Lcom/tencent/mm/plugin/finder/convert/l2;", "createFinderEmptyConvert", "", "type", "Lc75/r;", "getItemConvert", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLivePayLinkConvertFactory implements s {
    private final l2 createFinderEmptyConvert() {
        String str = z.f182616a;
        m2.o("RecyclerViewAdapterEx", "type invalid", new Object[0]);
        return new l2();
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return type == 1 ? new ea2.s() : createFinderEmptyConvert();
    }
}
