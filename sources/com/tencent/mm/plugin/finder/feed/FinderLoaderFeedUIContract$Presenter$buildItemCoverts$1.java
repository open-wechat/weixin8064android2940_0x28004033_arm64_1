package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/feed/FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1 implements c75.s {
    final /* synthetic */ ji this$0;

    public FinderLoaderFeedUIContract$Presenter$buildItemCoverts$1(ji jiVar) {
        this.this$0 = jiVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        if (type == -21) {
            return new com.tencent.mm.plugin.finder.convert.l2();
        }
        if (type == -20) {
            return new com.tencent.mm.plugin.finder.convert.a0();
        }
        if (type == -18) {
            return new com.tencent.mm.plugin.finder.convert.um();
        }
        if (type == -12) {
            return new com.tencent.mm.plugin.finder.convert.cq();
        }
        if (type == 2) {
            ji jiVar = this.this$0;
            return new com.tencent.mm.plugin.finder.convert.ee(jiVar, jiVar.l0(), this.this$0.f101376m, false, 8, null);
        }
        if (type == 4) {
            ji jiVar2 = this.this$0;
            return new com.tencent.mm.plugin.finder.convert.ag(jiVar2.f101378o, jiVar2, jiVar2.l0(), this.this$0.f101376m, false, 16, null);
        }
        if (type == 9) {
            ji jiVar3 = this.this$0;
            xm2.j7 j7Var = jiVar3.f101378o;
            boolean zL0 = jiVar3.l0();
            ji jiVar4 = this.this$0;
            int i16 = jiVar4.f101376m;
            MMActivity context = jiVar4.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            return new com.tencent.mm.plugin.finder.convert.xe(j7Var, jiVar3, zL0, i16, jzVar != null ? jzVar.f126830m : 0);
        }
        if (type == 15) {
            ii iiVar = ii.f101137d;
            ji jiVar5 = this.this$0;
            return new com.tencent.mm.plugin.finder.convert.ji(iiVar, jiVar5, jiVar5.f101376m);
        }
        if (type != 2003) {
            j42.k.a(this.this$0.s(), type);
            return new com.tencent.mm.plugin.finder.convert.l2();
        }
        ji jiVar6 = this.this$0;
        MMActivity activity = jiVar6.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return new com.tencent.mm.plugin.finder.convert.qg(jiVar6, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), 0);
    }
}
