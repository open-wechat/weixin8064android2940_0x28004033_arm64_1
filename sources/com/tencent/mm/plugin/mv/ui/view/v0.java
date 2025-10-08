package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes10.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f143147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View view, MusicMVCardChooseView musicMVCardChooseView, GalleryItem$MediaItem galleryItem$MediaItem) {
        super(0);
        this.f143145d = view;
        this.f143146e = musicMVCardChooseView;
        this.f143147f = galleryItem$MediaItem;
    }

    @Override // di5.a
    public Object invoke() {
        xa3.w wVarA;
        View view = this.f143145d;
        if (view != null) {
            try {
                ImageView imageView = (ImageView) view.findViewById(R.id.jec);
                kotlin.jvm.internal.o.d(imageView);
                wVarA = xa3.x.a(imageView);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMVCardChooseView", "generate animation info fail:" + e16.getLocalizedMessage(), null);
            }
        } else {
            wVarA = null;
        }
        xa3.g0.f421915c = 2;
        b0 b0Var = this.f143146e.G;
        if (b0Var != null) {
            MusicMvMakerUI musicMvMakerUI = (MusicMvMakerUI) b0Var;
            GalleryItem$MediaItem data = this.f143147f;
            kotlin.jvm.internal.o.g(data, "data");
            if (data instanceof GalleryItem$VideoMediaItem) {
                musicMvMakerUI.R6(wVarA, new bb3.v(musicMvMakerUI, data));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Mv.MusicMvMakerUI", "data must be GalleryItem.VideoMediaItem", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
