package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes3.dex */
public final class t implements by0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175759a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f175760b;

    public t(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, Context context) {
        this.f175759a = mPVideoPlayFullScreenView;
        this.f175760b = context;
    }

    @Override // by0.b
    public final void a(by0.a aVar, by0.a aVar2) {
        int i16;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175759a;
        if (mPVideoPlayFullScreenView.L) {
            int i17 = aVar2 == null ? -1 : s.f175756a[aVar2.ordinal()];
            if (i17 == 1) {
                i16 = 0;
            } else if (i17 != 2) {
                return;
            } else {
                i16 = 8;
            }
            mPVideoPlayFullScreenView.K = i16;
            Context context = this.f175760b;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setRequestedOrientation(mPVideoPlayFullScreenView.K);
            int i18 = mPVideoPlayFullScreenView.K;
            if (i18 == 0 || i18 == 8) {
                mPVideoPlayFullScreenView.j();
            } else {
                mPVideoPlayFullScreenView.k();
            }
        }
    }
}
