package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class lm extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f107360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(kn knVar, ViewGroup viewGroup) {
        super(2);
        this.f107360d = knVar;
        this.f107361e = viewGroup;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        dm dmVar = (dm) this.f107360d.A.get(this.f107361e);
        if (dmVar != null) {
            dmVar.d(zBooleanValue);
        }
        return oh5.f0.f319900a;
    }
}
