package com.tencent.mm.plugin.fav.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavUIPhotoInfoEvent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.MMGestureGallery;

/* loaded from: classes13.dex */
public class h1 {

    /* renamed from: a */
    public MMActivity f95475a;

    /* renamed from: b */
    public MMGestureGallery f95476b;

    /* renamed from: c */
    public View f95477c;

    /* renamed from: d */
    public ImageView f95478d;

    /* renamed from: e */
    public g1 f95479e;

    /* renamed from: f */
    public int f95480f;

    /* renamed from: g */
    public int f95481g;

    /* renamed from: h */
    public int f95482h;

    /* renamed from: i */
    public int f95483i;

    /* renamed from: j */
    public float f95484j;

    /* renamed from: k */
    public float f95485k;

    /* renamed from: l */
    public float f95486l;

    /* renamed from: m */
    public float f95487m;

    /* renamed from: n */
    public ValueAnimator f95488n;

    public h1(MMGestureGallery mMGestureGallery, MMActivity mMActivity, g1 g1Var) {
        this.f95476b = mMGestureGallery;
        this.f95475a = mMActivity;
        this.f95479e = g1Var;
        this.f95478d = (ImageView) mMActivity.findViewById(R.id.ght);
        this.f95477c = this.f95475a.findViewById(R.id.m7j);
        this.f95476b.setGalleryScaleListener(new d1(this));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f95488n = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L).setInterpolator(new DecelerateInterpolator(1.2f));
        this.f95488n.addUpdateListener(new e1(this));
        this.f95488n.addListener(new f1(this));
    }

    public void a(boolean z16) {
        MMGestureGallery mMGestureGallery = this.f95476b;
        if (mMGestureGallery == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavDragLogic", "goBack() gallery == null", null);
            return;
        }
        this.f95480f = 0;
        this.f95481g = 0;
        this.f95482h = mMGestureGallery.getWidth() / 2;
        this.f95483i = this.f95476b.getHeight() / 2;
        if (!z16 && this.f95479e != null) {
            FavUIPhotoInfoEvent favUIPhotoInfoEvent = new FavUIPhotoInfoEvent();
            favUIPhotoInfoEvent.f51589g.f214726a = this.f95479e.R5();
            favUIPhotoInfoEvent.e();
            dl.aa aaVar = favUIPhotoInfoEvent.f51590h;
            this.f95480f = aaVar.f212294c;
            this.f95481g = aaVar.f212295d;
            this.f95482h = aaVar.f212292a;
            this.f95483i = aaVar.f212293b;
        }
        if (this.f95482h == 0 && this.f95483i == 0) {
            this.f95482h = this.f95476b.getWidth() / 2;
            this.f95483i = this.f95476b.getHeight() / 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavDragLogic", "thumbLeft %d, thumbTop %d, thumbWidth %d, thumbHeight %d", Integer.valueOf(this.f95482h), Integer.valueOf(this.f95483i), Integer.valueOf(this.f95480f), Integer.valueOf(this.f95481g));
        this.f95488n.start();
    }
}
