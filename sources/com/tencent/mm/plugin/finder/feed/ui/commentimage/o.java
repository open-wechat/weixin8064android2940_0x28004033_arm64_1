package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes2.dex */
public final class o implements i42.c {

    /* renamed from: a */
    public Boolean f104115a;

    /* renamed from: b */
    public float f104116b;

    /* renamed from: c */
    public boolean f104117c;

    /* renamed from: d */
    public final ValueAnimator f104118d;

    /* renamed from: e */
    public final ValueAnimator f104119e;

    /* renamed from: f */
    public int f104120f;

    /* renamed from: g */
    public Runnable f104121g;

    /* renamed from: h */
    public boolean f104122h;

    public o() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.3f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addListener(new b(valueAnimatorOfFloat));
        this.f104118d = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3f, 1.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addListener(new a(valueAnimatorOfFloat2, valueAnimatorOfFloat2));
        this.f104119e = valueAnimatorOfFloat2;
        this.f104120f = -1;
    }

    @Override // i42.c
    public void a(RecyclerView recyclerView, int i16) {
        FinderCommentImageGalleryView finderCommentImageGalleryView;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int i17 = this.f104120f;
        if (i17 >= 0) {
            View childAt = recyclerView.getChildAt(i17 - (linearLayoutManager != null ? linearLayoutManager.w() : 0));
            View selectedView = (childAt == null || (finderCommentImageGalleryView = (FinderCommentImageGalleryView) childAt.findViewById(R.id.tam)) == null) ? null : finderCommentImageGalleryView.getSelectedView();
            MultiTouchImageView multiTouchImageView = selectedView instanceof MultiTouchImageView ? (MultiTouchImageView) selectedView : null;
            if (multiTouchImageView != null) {
                multiTouchImageView.d(0.0f, 0.0f);
            }
            if (i16 != 0 && this.f104120f == 0) {
                View childAt2 = recyclerView.getChildAt(0);
                if (childAt2 != null) {
                    childAt2.removeCallbacks(this.f104121g);
                }
                this.f104121g = null;
                kotlin.jvm.internal.o.d(childAt2);
                d(childAt2);
            }
        }
        this.f104120f = i16;
    }

    @Override // i42.c
    public void b(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            View childAt = recyclerView.getChildAt(0);
            ViewGroup viewGroup = childAt != null ? (ViewGroup) childAt.findViewById(R.id.sl7) : null;
            if (!kotlin.jvm.internal.o.a(viewGroup != null ? Float.valueOf(viewGroup.getAlpha()) : null, 1.0f)) {
                g gVar = new g(viewGroup);
                ValueAnimator valueAnimator = this.f104119e;
                valueAnimator.addUpdateListener(gVar);
                if (valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                valueAnimator.start();
            }
            this.f104115a = null;
            this.f104116b = 0.0f;
            this.f104117c = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0036  */
    @Override // i42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(androidx.recyclerview.widget.RecyclerView r10, int r11, float r12, int r13) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.o.c(androidx.recyclerview.widget.RecyclerView, int, float, int):void");
    }

    public final void d(View view) {
        View viewFindViewById;
        if (this.f104122h && (viewFindViewById = view.findViewById(R.id.typ)) != null) {
            if (viewFindViewById.getVisibility() == 0) {
                this.f104122h = false;
                viewFindViewById.post(new f(viewFindViewById, view.findViewById(R.id.sl7)));
            }
        }
    }
}
