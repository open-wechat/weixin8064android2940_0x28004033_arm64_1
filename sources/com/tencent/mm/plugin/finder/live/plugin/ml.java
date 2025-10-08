package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ml implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul f107457d;

    public ml(ul ulVar) {
        this.f107457d = ulVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        com.tencent.mm.plugin.finder.live.widget.ej ejVar;
        if (((Boolean) obj).booleanValue() && (ejVar = this.f107457d.f108574q) != null) {
            ejVar.a("editingCustomGift");
        }
        return oh5.f0.f319900a;
    }
}
