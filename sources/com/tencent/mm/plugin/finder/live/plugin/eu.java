package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class eu extends i {

    /* renamed from: p, reason: collision with root package name */
    public final LinearBubbleAnimateContainer f106566p;

    /* renamed from: q, reason: collision with root package name */
    public int f106567q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu(LinearBubbleAnimateContainer container, aj0.c statusMonitor) {
        super(container, statusMonitor, null);
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106566p = container;
        container.addOnLayoutChangeListener(new cu(this));
        if (v0()) {
            if (md2.k4.f304092a.z1(container)) {
                container.setTranslationX(0.0f);
            } else {
                container.setTranslationX(r4.B0(this) - ((int) container.getContext().getResources().getDimension(R.dimen.f36462bl)));
            }
        }
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        this.f106567q = micUserMap.size();
        ah0.v.V(new du(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
