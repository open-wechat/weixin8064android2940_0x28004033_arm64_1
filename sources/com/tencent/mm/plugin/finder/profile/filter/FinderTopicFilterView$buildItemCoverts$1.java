package com.tencent.mm.plugin.finder.profile.filter;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.m2;
import com.tencent.mm.plugin.finder.convert.wv;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/profile/filter/FinderTopicFilterView$buildItemCoverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicFilterView$buildItemCoverts$1 implements s {
    @Override // c75.s
    public r getItemConvert(int type) {
        if (type == 1) {
            return new wv();
        }
        if (type == 2) {
            return new m2();
        }
        String str = z.f182616a;
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderTopicFilterView", "type invalid", new Object[0]);
        return new l2();
    }
}
