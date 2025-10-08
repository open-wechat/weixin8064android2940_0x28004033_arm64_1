package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import wq4.al2;

/* loaded from: classes.dex */
public abstract class e extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ViewGroup pluginRoot, aj0.c pluginLiveStatus, al2 al2Var) {
        super(pluginRoot, pluginLiveStatus, al2Var);
        kotlin.jvm.internal.o.g(pluginRoot, "pluginRoot");
        kotlin.jvm.internal.o.g(pluginLiveStatus, "pluginLiveStatus");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public final void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // aj0.a
    public final void q0(int i16, int i17, Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public final void y0() {
    }
}
