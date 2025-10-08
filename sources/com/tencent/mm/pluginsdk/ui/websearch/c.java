package com.tencent.mm.pluginsdk.ui.websearch;

import com.tencent.mm.pluginsdk.ui.k3;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebSearchVoiceInputLayoutImpl f181592d;

    public c(WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl) {
        this.f181592d = webSearchVoiceInputLayoutImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f181592d.f181585s;
        k3Var.f180471s = 5;
        k3Var.f180472t.cancel();
        k3Var.invalidateSelf();
    }
}
