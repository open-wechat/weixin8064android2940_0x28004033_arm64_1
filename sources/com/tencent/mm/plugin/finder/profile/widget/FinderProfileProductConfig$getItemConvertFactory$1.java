package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.convert.as;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/profile/widget/FinderProfileProductConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileProductConfig$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ b this$0;

    public FinderProfileProductConfig$getItemConvertFactory$1(b bVar) {
        this.this$0 = bVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        if (type == sf2.n1.class.hashCode()) {
            return new as(this.this$0.f117621a);
        }
        com.tencent.mm.sdk.platformtools.m2.o("FinderGridLayoutConfig", "type invalid", new Object[0]);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}
