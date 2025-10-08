package com.tencent.mm.plugin.scanner;

/* loaded from: classes3.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f149411e;

    public i0(MultiCodeMaskView multiCodeMaskView, m0 m0Var) {
        this.f149410d = multiCodeMaskView;
        this.f149411e = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiCodeMaskView multiCodeMaskView = this.f149410d;
        multiCodeMaskView.e(0.8f, 1.0f, multiCodeMaskView.f149308u, this.f149411e);
    }
}
