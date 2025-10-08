package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class n0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149795d;

    public n0(MultiCodeMaskView multiCodeMaskView) {
        this.f149795d = multiCodeMaskView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        int i16 = MultiCodeMaskView.f149293v;
        MultiCodeMaskView multiCodeMaskView = this.f149795d;
        multiCodeMaskView.getClass();
        multiCodeMaskView.e(1.0f, 0.8f, multiCodeMaskView.f149307t, new j0(multiCodeMaskView, new m0(1, multiCodeMaskView)));
        return true;
    }
}
