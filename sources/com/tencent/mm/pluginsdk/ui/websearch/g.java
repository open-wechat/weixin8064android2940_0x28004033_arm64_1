package com.tencent.mm.pluginsdk.ui.websearch;

import com.tencent.mm.pluginsdk.ui.k3;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f181597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebSearchVoiceInputLayoutImpl f181598e;

    public g(WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl, int i16) {
        this.f181598e = webSearchVoiceInputLayoutImpl;
        this.f181597d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f181598e.f181585s;
        k3Var.getClass();
        k3Var.f180469q = this.f181597d < 28;
        k3Var.invalidateSelf();
    }
}
