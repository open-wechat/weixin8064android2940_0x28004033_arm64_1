package com.tencent.mm.plugin.magicbrush;

import com.tencent.mm.plugin.magicbrush.IMBAppBrandExportFeature$ServerEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/q4;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/magicbrush/IMBAppBrandExportFeature$ServerEvent;", "Loh5/f0;", "<init>", "()V", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class q4 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        if (!(((IMBAppBrandExportFeature$ServerEvent) obj) instanceof IMBAppBrandExportFeature$ServerEvent.CleanUpPkgImplsEvent)) {
            throw new IllegalArgumentException("Not implemented yet!");
        }
        t6 t6Var = (t6) ((j4) bv4.n0.c(j4.class));
        synchronized (t6Var) {
            t6Var.f139396g.clear();
        }
    }
}
