package com.tencent.mm.feature.performance.adpf;

import android.os.PowerManager;

/* loaded from: classes10.dex */
public final class a0 implements PowerManager.OnThermalStatusChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f63444a;

    public a0(di5.l lVar) {
        this.f63444a = lVar;
    }

    @Override // android.os.PowerManager.OnThermalStatusChangedListener
    public final void onThermalStatusChanged(int i16) {
        this.f63444a.invoke(Integer.valueOf(i16));
    }
}
