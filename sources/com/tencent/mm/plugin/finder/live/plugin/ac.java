package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ac implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f105961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dc f105962e;

    public ac(boolean z16, dc dcVar) {
        this.f105961d = z16;
        this.f105962e = dcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.f105961d && !zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "box finish", null);
            dc dcVar = this.f105962e;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "stopBox ".concat(ah0.v.t(dcVar.f106362u)), null);
            ld2.u.n(dcVar, null, null, new cc(dcVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
