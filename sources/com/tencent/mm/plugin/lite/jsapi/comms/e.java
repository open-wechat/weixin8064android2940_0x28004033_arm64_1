package com.tencent.mm.plugin.lite.jsapi.comms;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f135023d;

    public e(i iVar) {
        this.f135023d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f135023d;
        iVar.f135070a.setVisibility(4);
        if (iVar.f135070a.getParent() != null) {
            iVar.f135070a.h();
            ViewParent parent = iVar.f135070a.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(iVar.f135070a);
        }
    }
}
