package com.tencent.mm.pluginsdk.ui.websearch;

import com.tencent.mm.pluginsdk.ui.k3;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f181593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebSearchVoiceInputLayoutImpl f181594e;

    public d(WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl, boolean z16) {
        this.f181594e = webSearchVoiceInputLayoutImpl;
        this.f181593d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3 k3Var = this.f181594e.f181585s;
        k3Var.getClass();
        if (!this.f181593d) {
            k3Var.f180471s = 3;
        }
        k3Var.f180469q = true;
        k3Var.invalidateSelf();
    }
}
