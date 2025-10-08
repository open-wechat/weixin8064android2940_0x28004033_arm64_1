package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes10.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143021e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t3 f143022f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(View view, MusicMVCardChooseView musicMVCardChooseView, t3 t3Var) {
        super(0);
        this.f143020d = view;
        this.f143021e = musicMVCardChooseView;
        this.f143022f = t3Var;
    }

    @Override // di5.a
    public Object invoke() {
        xa3.w wVarA;
        try {
            ImageView imageView = (ImageView) this.f143020d.findViewById(R.id.p0n);
            kotlin.jvm.internal.o.d(imageView);
            wVarA = xa3.x.a(imageView);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMVCardChooseView", "generate animation info fail:" + e16.getLocalizedMessage(), null);
            wVarA = null;
        }
        b0 b0Var = this.f143021e.G;
        if (b0Var != null) {
            MusicMvMakerUI musicMvMakerUI = (MusicMvMakerUI) b0Var;
            t3 data = this.f143022f;
            kotlin.jvm.internal.o.g(data, "data");
            musicMvMakerUI.R6(wVarA, new bb3.p0(musicMvMakerUI, data));
        }
        return oh5.f0.f319900a;
    }
}
