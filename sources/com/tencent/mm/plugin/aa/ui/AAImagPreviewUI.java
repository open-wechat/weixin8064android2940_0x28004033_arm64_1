package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.view.AnimationLayout;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes13.dex */
public class AAImagPreviewUI extends MMActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f68249t = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMGestureGallery f68250e;

    /* renamed from: f, reason: collision with root package name */
    public int f68251f;

    /* renamed from: g, reason: collision with root package name */
    public int f68252g;

    /* renamed from: h, reason: collision with root package name */
    public String f68253h;

    /* renamed from: i, reason: collision with root package name */
    public String f68254i;

    /* renamed from: n, reason: collision with root package name */
    public AnimationLayout f68256n;

    /* renamed from: p, reason: collision with root package name */
    public ViewAnimHelper$ViewInfo f68258p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f68259q;

    /* renamed from: r, reason: collision with root package name */
    public View f68260r;

    /* renamed from: s, reason: collision with root package name */
    public int f68261s;

    /* renamed from: m, reason: collision with root package name */
    public Dialog f68255m = null;

    /* renamed from: o, reason: collision with root package name */
    public boolean f68257o = false;

    public final void K6() {
        if (this.f68257o) {
            return;
        }
        this.f68257o = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "runExitAnimation", null);
        this.f68256n.a(this.f68259q, this.f68260r, this.f68258p, new g(this), new h(this));
    }

    public final void L6(MultiTouchImageView multiTouchImageView, Bitmap bitmap) {
        int width = multiTouchImageView.getWidth();
        int height = multiTouchImageView.getHeight();
        Matrix matrix = new Matrix();
        matrix.reset();
        float width2 = bitmap.getWidth() / bitmap.getHeight();
        float f16 = 1.0f;
        if (bitmap.getHeight() / bitmap.getWidth() >= 2.0f && bitmap.getHeight() >= 480) {
            float f17 = width;
            float width3 = f17 / bitmap.getWidth();
            if (bitmap.getWidth() / f17 > 1.0d) {
                matrix.postScale(width3, width3);
                bitmap.getHeight();
                matrix.postTranslate((f17 - (bitmap.getWidth() * width3)) / 2.0f, 0.0f);
            } else {
                matrix.postScale(1.0f, 1.0f);
                matrix.postTranslate((width - bitmap.getWidth()) / 2, 0.0f);
            }
        } else if (width2 < 2.0f || bitmap.getWidth() < 480) {
            float f18 = width;
            float width4 = f18 / bitmap.getWidth();
            float f19 = height;
            float height2 = f19 / bitmap.getHeight();
            if (width4 >= height2) {
                width4 = height2;
            }
            float width5 = bitmap.getWidth() / f18;
            float height3 = bitmap.getHeight() / f19;
            if (width5 <= height3) {
                width5 = height3;
            }
            if (width5 > 1.0d) {
                matrix.postScale(width4, width4);
                f16 = width4;
            }
            matrix.postTranslate((f18 - (bitmap.getWidth() * f16)) / 2.0f, (f19 - (bitmap.getHeight() * f16)) / 2.0f);
        } else {
            float height4 = bitmap.getHeight() / 480.0f;
            float height5 = 480.0f / bitmap.getHeight();
            if (height4 > 1.0d) {
                matrix.postScale(height4, height5);
                matrix.postTranslate(0.0f, (height - 480) / 2);
            } else {
                matrix.postScale(1.0f, 1.0f);
                matrix.postTranslate(0.0f, (height - bitmap.getHeight()) / 2);
            }
        }
        multiTouchImageView.setImageMatrix(matrix);
        int width6 = bitmap.getWidth();
        int height6 = bitmap.getHeight();
        multiTouchImageView.f186055o = width6;
        multiTouchImageView.f186056p = height6;
        multiTouchImageView.setMaxZoomDoubleTab(true);
        multiTouchImageView.setImageBitmap(bitmap);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        K6();
        overridePendingTransition(R.anim.f34749eq, R.anim.f34750er);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f43962a3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        hideTitleView();
        fullScreenNoTitleBar(true);
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.f68256n = (AnimationLayout) findViewById(R.id.f39792vf);
        this.f68260r = findViewById(R.id.m7j);
        ImageView imageView = (ImageView) findViewById(R.id.ght);
        this.f68259q = imageView;
        if (this.f68258p == null) {
            this.f68258p = s65.m6.b(imageView, getContext().getWindow().getDecorView());
        }
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f68250e = mMGestureGallery;
        mMGestureGallery.setVerticalFadingEdgeEnabled(false);
        this.f68250e.setHorizontalFadingEdgeEnabled(false);
        this.f68250e.setSingleClickOverListener(new i(this));
        this.f68250e.setLongClickOverListener(new l(this));
        this.f68250e.setAdapter((SpinnerAdapter) new u(this, null));
        this.f68250e.setAccessibilityDelegate(new m(this));
        setBackBtn(new n(this));
        if (this.f68257o) {
            return;
        }
        this.f68257o = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "runEnterAnimation", null);
        AnimationLayout animationLayout = this.f68256n;
        ImageView imageView2 = this.f68259q;
        View view = this.f68260r;
        ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo = this.f68258p;
        f fVar = new f(this);
        animationLayout.getClass();
        s65.f fVar2 = new s65.f(animationLayout, view, viewAnimHelper$ViewInfo, imageView2, fVar, null);
        if ((animationLayout.getMeasuredState() & (-16777216)) > 0) {
            fVar2.run();
        } else {
            animationLayout.getViewTreeObserver().addOnPreDrawListener(new s65.g(animationLayout, fVar2));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        customfixStatusbar(true);
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34749eq, R.anim.f34750er);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.f68251f = getIntent().getIntExtra("use_scene", 1);
        this.f68252g = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        this.f68253h = getIntent().getStringExtra(ConstantsKinda.INTENT_LITEAPP_PATH);
        this.f68254i = getIntent().getStringExtra("url");
        this.f68258p = (ViewAnimHelper$ViewInfo) getIntent().getParcelableExtra("view_info");
        this.f68261s = getIntent().getIntExtra("aa_type", 2);
        initView();
        setResult(0);
    }
}
