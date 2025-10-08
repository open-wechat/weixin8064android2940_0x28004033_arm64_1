package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.view.AnimationLayout;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@tw4.a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderImagePreviewUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/y6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderImagePreviewUI extends MMFinderUI {
    public static final /* synthetic */ int E = 0;
    public float A;
    public float B;
    public float C;
    public Bitmap D;

    /* renamed from: q, reason: collision with root package name */
    public final int f120907q = 1;

    /* renamed from: r, reason: collision with root package name */
    public final String f120908r = "MicroMsg.FinderImagePreviewUI";

    /* renamed from: s, reason: collision with root package name */
    public View f120909s;

    /* renamed from: t, reason: collision with root package name */
    public MMGestureGallery f120910t;

    /* renamed from: u, reason: collision with root package name */
    public View f120911u;

    /* renamed from: v, reason: collision with root package name */
    public AnimationLayout f120912v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f120913w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f120914x;

    /* renamed from: y, reason: collision with root package name */
    public Rect f120915y;

    /* renamed from: z, reason: collision with root package name */
    public float f120916z;

    public final void T6() {
        if (this.f120915y == null) {
            finish();
            return;
        }
        if (this.f120914x) {
            finish();
            return;
        }
        this.f120914x = true;
        com.tencent.mm.sdk.platformtools.m2.j(this.f120908r, "runExitAnimation", null);
        MMGestureGallery mMGestureGallery = this.f120910t;
        if (mMGestureGallery == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        View selectedView = mMGestureGallery.getSelectedView();
        kotlin.jvm.internal.o.e(selectedView, "null cannot be cast to non-null type com.tencent.mm.ui.base.MultiTouchImageView");
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) selectedView;
        AnimationLayout animationLayout = this.f120912v;
        if (animationLayout == null) {
            kotlin.jvm.internal.o.o("animationLayout");
            throw null;
        }
        View view = this.f120911u;
        if (view == null) {
            kotlin.jvm.internal.o.o("galleryBg");
            throw null;
        }
        View view2 = this.f120909s;
        if (view2 != null) {
            animationLayout.a(view, view2, new ViewAnimHelper$ViewInfo(this.f120915y), new d7(multiTouchImageView, this), new e7(multiTouchImageView, this));
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        getController().G().o();
        getController().W0(this, getResources().getColor(R.color.a9e));
        getController().F0(getResources().getColor(R.color.a9e));
        View viewFindViewById = findViewById(R.id.m7g);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120909s = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ghs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120910t = (MMGestureGallery) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ght);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f120911u = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f39792vf);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f120912v = (AnimationLayout) viewFindViewById4;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("key_file_list");
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("key_url_list");
        this.f120913w = getIntent().getBooleanExtra("key_preview_avatar", false);
        this.f120915y = (Rect) getIntent().getParcelableExtra("key_thumb_location");
        String str = this.f120908r;
        com.tencent.mm.sdk.platformtools.m2.j(str, "files %s, urls", stringArrayListExtra, stringArrayListExtra2);
        y6 y6Var = new y6(this);
        ArrayList arrayList = y6Var.f122268d;
        if (stringArrayListExtra != null) {
            arrayList.addAll(stringArrayListExtra);
            y6Var.f122269e = true;
        } else if (stringArrayListExtra2 != null) {
            arrayList.addAll(stringArrayListExtra2);
            y6Var.f122269e = false;
        }
        MMGestureGallery mMGestureGallery = this.f120910t;
        if (mMGestureGallery == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        mMGestureGallery.setSingleClickOverListener(new a7(this));
        if (this.f120913w) {
            MMGestureGallery mMGestureGallery2 = this.f120910t;
            if (mMGestureGallery2 == null) {
                kotlin.jvm.internal.o.o("gallery");
                throw null;
            }
            mMGestureGallery2.setLongClickOverListener(new b7(this, stringArrayListExtra2));
        }
        MMGestureGallery mMGestureGallery3 = this.f120910t;
        if (mMGestureGallery3 == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        mMGestureGallery3.setAdapter((SpinnerAdapter) y6Var);
        MMGestureGallery mMGestureGallery4 = this.f120910t;
        if (mMGestureGallery4 == null) {
            kotlin.jvm.internal.o.o("gallery");
            throw null;
        }
        mMGestureGallery4.setGalleryScaleListener(new z6(this));
        if (this.f120915y == null) {
            View view = this.f120911u;
            if (view == null) {
                kotlin.jvm.internal.o.o("galleryBg");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderImagePreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderImagePreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f120914x) {
            return;
        }
        this.f120914x = true;
        com.tencent.mm.sdk.platformtools.m2.j(str, "runEnterAnimation", null);
        AnimationLayout animationLayout = this.f120912v;
        if (animationLayout == null) {
            kotlin.jvm.internal.o.o("animationLayout");
            throw null;
        }
        View view2 = this.f120911u;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("galleryBg");
            throw null;
        }
        View view3 = this.f120909s;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        s65.b bVar = new s65.b(animationLayout, view3, new ViewAnimHelper$ViewInfo(this.f120915y), view2, new c7(this), null);
        if ((animationLayout.getMeasuredState() & (-16777216)) > 0) {
            bVar.run();
        } else {
            animationLayout.getViewTreeObserver().addOnPreDrawListener(new s65.c(animationLayout, bVar));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        T6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(5894);
        initView();
    }
}
