package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ik extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ od2.s4 f107012b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f107013c;

    public ik(od2.s4 s4Var, kotlin.jvm.internal.f0 f0Var) {
        this.f107012b = s4Var;
        this.f107013c = f0Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        if (this.f107012b.getItemViewType(i16) == 0) {
            return 1;
        }
        return this.f107013c.f292775d;
    }
}
