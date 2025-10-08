package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class oq implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107749d;

    public oq(nr nrVar) {
        this.f107749d = nrVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        nr nrVar = this.f107749d;
        if (zBooleanValue) {
            nrVar.f107632y.setHint(nrVar.T.getString(R.string.f47729mp2));
            nrVar.K.setVisibility(8);
        } else {
            nrVar.f107632y.setHint(nrVar.f107631x1);
            nrVar.K.setVisibility(0);
        }
        if (!kotlin.jvm.internal.o.b(bool, Boolean.valueOf(nrVar.f107636z1))) {
            nrVar.B1();
        }
        nrVar.f107636z1 = bool.booleanValue();
    }
}
