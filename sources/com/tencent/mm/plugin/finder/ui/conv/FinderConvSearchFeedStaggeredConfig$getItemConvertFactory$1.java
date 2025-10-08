package com.tencent.mm.plugin.finder.ui.conv;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.cg;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.mj;
import com.tencent.mm.plugin.finder.convert.ug;
import com.tencent.mm.plugin.finder.convert.wg;
import com.tencent.mm.plugin.finder.convert.xi;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedStaggeredConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderConvSearchFeedStaggeredConfig$getItemConvertFactory$1 implements s {
    final /* synthetic */ di5.l $extraMap;
    final /* synthetic */ c this$0;

    public FinderConvSearchFeedStaggeredConfig$getItemConvertFactory$1(c cVar, di5.l lVar) {
        this.this$0 = cVar;
        this.$extraMap = lVar;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        r rVar;
        if (type == -7) {
            return new wg();
        }
        if (type == -5) {
            return new ug();
        }
        if (type == -3) {
            return new xi();
        }
        if (type != 2) {
            if (type != 4) {
                if (type == 9) {
                    c cVar = this.this$0;
                    return new mj(cVar.f120653a, cVar.f120654b, null, null, 12, null);
                }
                if (type == 26214) {
                    return new l();
                }
                if (type != 3001) {
                    if (type != 3002) {
                        di5.l lVar = this.$extraMap;
                        return (lVar == null || (rVar = (r) lVar.invoke(Integer.valueOf(type))) == null) ? new l2() : rVar;
                    }
                }
            }
            c cVar2 = this.this$0;
            return new mj(cVar2.f120653a, cVar2.f120654b, null, cVar2.f121337d, 4, null);
        }
        c cVar3 = this.this$0;
        return new cg(cVar3.f120653a, cVar3.f120654b, null, cVar3.f121337d, 4, null);
    }
}
