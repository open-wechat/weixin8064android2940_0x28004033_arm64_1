package com.tencent.mm.pluginsdk.ui;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class d1 implements com.tencent.mm.ui.tools.j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GetHdHeadImageGalleryView f180369a;

    public d1(GetHdHeadImageGalleryView getHdHeadImageGalleryView, y0 y0Var) {
        this.f180369a = getHdHeadImageGalleryView;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() throws Resources.NotFoundException {
        GetHdHeadImageGalleryView getHdHeadImageGalleryView = this.f180369a;
        if (getHdHeadImageGalleryView.f179478r1 == null || getHdHeadImageGalleryView.f179477q1 == null) {
            return;
        }
        tw4.e1.g(getHdHeadImageGalleryView.getContext(), null, getHdHeadImageGalleryView.getContext().getResources().getStringArray(R.array.f34851t), "", new c1(this));
    }
}
