package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/nearby/video/NearbyVideoStaggeredConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class NearbyVideoStaggeredConfig$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ di5.l $extraMap;
    final /* synthetic */ r this$0;

    public NearbyVideoStaggeredConfig$getItemConvertFactory$1(r rVar, di5.l lVar) {
        this.this$0 = rVar;
        this.$extraMap = lVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        c75.r rVar;
        if (type != 2) {
            if (type != 4) {
                if (type == 9) {
                    return new dg2.l(this.this$0.f115278a);
                }
                if (type != 3001) {
                    if (type != 3002) {
                        di5.l lVar = this.$extraMap;
                        if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(type))) != null) {
                            return rVar;
                        }
                        this.this$0.getClass();
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        m2.o("FinderGridLayoutConfig", "type invalid", new Object[0]);
                        return new l2();
                    }
                }
            }
            return new o(this.this$0);
        }
        return new p(this.this$0);
    }
}
