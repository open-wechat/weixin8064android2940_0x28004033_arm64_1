package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class rx implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ tx f108189d;

    public rx(tx txVar) {
        this.f108189d = txVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Float f16 = (Float) obj;
        if (f16 != null) {
            f16.floatValue();
            this.f108189d.f108470p.setAlpha(f16.floatValue());
        }
    }
}
