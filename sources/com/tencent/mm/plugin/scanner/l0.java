package com.tencent.mm.plugin.scanner;

/* loaded from: classes3.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f149420d;

    /* renamed from: e */
    public final /* synthetic */ MultiCodeMaskView f149421e;

    public l0(int i16, MultiCodeMaskView multiCodeMaskView) {
        this.f149420d = i16;
        this.f149421e = multiCodeMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f149420d;
        if (i16 < 2) {
            int i17 = MultiCodeMaskView.f149293v;
            MultiCodeMaskView multiCodeMaskView = this.f149421e;
            multiCodeMaskView.getClass();
            multiCodeMaskView.e(1.0f, 0.8f, multiCodeMaskView.f149307t, new j0(multiCodeMaskView, new m0(i16 + 1, multiCodeMaskView)));
        }
    }
}
