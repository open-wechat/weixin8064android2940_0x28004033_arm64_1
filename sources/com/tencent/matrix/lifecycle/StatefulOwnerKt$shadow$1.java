package com.tencent.matrix.lifecycle;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/matrix/lifecycle/StatefulOwnerKt$shadow$1", "Lcom/tencent/matrix/lifecycle/StatefulOwner;", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final class StatefulOwnerKt$shadow$1 extends StatefulOwner {
    final /* synthetic */ boolean $serial;
    final /* synthetic */ IStatefulOwner $this_shadow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatefulOwnerKt$shadow$1(IStatefulOwner iStatefulOwner, boolean z16, boolean z17) {
        super(z17);
        this.$this_shadow = iStatefulOwner;
        this.$serial = z16;
        iStatefulOwner.observeForever(new b1(this));
    }
}
