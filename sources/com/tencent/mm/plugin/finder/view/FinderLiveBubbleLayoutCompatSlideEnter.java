package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveFeedCancelTipShowEvent;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter;", "Lcom/tencent/mm/plugin/finder/view/FinderFeedBubbleTipsLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveBubbleLayoutCompatSlideEnter extends FinderFeedBubbleTipsLayout {
    public static final /* synthetic */ int Q = 0;
    public v42.g A;
    public GestureDetector B;
    public Scroller C;
    public final FrameLayout D;
    public float E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f123397J;
    public com.tencent.mm.plugin.finder.feed.j8 K;
    public boolean L;
    public boolean M;
    public int N;
    public final Runnable P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveBubbleLayoutCompatSlideEnter(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.D = new FrameLayout(getContext());
        this.P = new qb(this);
        this.B = new GestureDetector(new rb(this));
        this.C = new Scroller(getContext(), new DecelerateInterpolator());
    }

    public static final void d(FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter) {
        View videoView;
        finderLiveBubbleLayoutCompatSlideEnter.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "reset", null);
        FrameLayout frameLayout = finderLiveBubbleLayoutCompatSlideEnter.D;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (frameLayout != null) {
            frameLayout.setX(finderLiveBubbleLayoutCompatSlideEnter.getWidth());
        }
        finderLiveBubbleLayoutCompatSlideEnter.I = 0;
        finderLiveBubbleLayoutCompatSlideEnter.f123397J = 0;
        if (frameLayout != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "invisible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(frameLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(frameLayout, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(frameLayout, "com/tencent/mm/kt/CommonKt", "invisible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        finderLiveBubbleLayoutCompatSlideEnter.L = false;
        FinderVideoLayout mediaView = ((FinderMediaLayout) finderLiveBubbleLayoutCompatSlideEnter.findViewById(R.id.fs6)).getVideoBanner().getMediaView();
        xm2.o9 videoView2 = mediaView.getVideoView();
        if (videoView2 == null || (videoView = videoView2.getVideoView()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoLayout", "addVideoViewAndClearSnapShot", null);
        ah0.v.A(videoView);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(mediaView, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(iIntValue2));
        Collections.reverse(arrayList4);
        ie0.a.d(mediaView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout", "addVideoViewAndClearSnapShot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mediaView.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(mediaView, "com/tencent/mm/plugin/finder/video/FinderVideoLayout", "addVideoViewAndClearSnapShot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(mediaView, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (mediaView.getChildCount() > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            mediaView.addView(videoView, 1, layoutParams);
        }
        ImageView imageView = mediaView.f122931f;
        if (imageView != null) {
            ah0.v.A(imageView);
        }
        videoView.setTag(R.id.szl, Boolean.FALSE);
    }

    @Override // com.tencent.mm.plugin.finder.view.SimpleTouchableLayout, com.tencent.mm.plugin.finder.view.u
    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return (this.N == 4 && i16 > 0) || super.canScrollHorizontally(i16, parent, f16, f17);
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.C;
        if (scroller == null || !scroller.computeScrollOffset()) {
            return;
        }
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            frameLayout.setX(scroller.getCurrX());
        }
        postInvalidate();
        e(this.I);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout, com.tencent.mm.plugin.finder.view.SimpleTouchableLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        boolean z16 = true;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            new FinderLiveFeedCancelTipShowEvent().e();
            this.M = true;
        } else {
            if ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 3)) {
                z16 = false;
            }
            if (z16) {
                this.M = false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i16) {
        if (i16 != this.f123397J) {
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "initTempContainer", null);
                FrameLayout frameLayout = this.D;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                if (frameLayout != null) {
                    frameLayout.setX(getWidth());
                }
                if (frameLayout != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    int iIntValue = ((Integer) arrayList.get(0)).intValue();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf(iIntValue));
                    Collections.reverse(arrayList2);
                    ie0.a.d(frameLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "initTempContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    frameLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(frameLayout, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "initTempContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ie0.a.f(frameLayout, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewW = ((FinderMediaLayout) findViewById(R.id.fs6)).getVideoBanner().getMediaView().W();
                if (viewW != null) {
                    ah0.v.A(viewW);
                }
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                if (viewW != null && frameLayout != null) {
                    frameLayout.addView(viewW, new FrameLayout.LayoutParams(-1, -1));
                }
            }
            this.f123397J = i16;
        }
    }

    public final void f(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "processPageSelected position=" + i16, null);
        postDelayed(new tb(this, i16), 500L);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addView(this.D, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.tencent.mm.plugin.finder.view.SimpleTouchableLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5.getAction() == 0) {
            this.E = ev5.getX();
            FrameLayout frameLayout = this.D;
            if (frameLayout != null) {
                frameLayout.setX(getWidth());
            }
            if (frameLayout != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(frameLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                frameLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(frameLayout, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(frameLayout, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Scroller scroller = this.C;
            if (scroller != null) {
                scroller.abortAnimation();
            }
        }
        int action = ev5.getAction();
        if (action == 0) {
            this.G = (int) ev5.getX();
            this.H = (int) ev5.getY();
            GestureDetector gestureDetector = this.B;
            if (gestureDetector != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ev5);
                Collections.reverse(arrayList3);
                ie0.a.d(gestureDetector, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList3.get(0)), "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            }
        } else if (action == 2) {
            int x16 = (int) ev5.getX();
            int y16 = (int) ev5.getY();
            int i16 = x16 - this.G;
            int i17 = y16 - this.H;
            if (this.N != 4) {
                return super.onInterceptTouchEvent(ev5);
            }
            if (this.I == 0) {
                double d16 = i16;
                if (Math.abs(d16) > Math.abs(i17) && Math.abs(d16) > 3.0d && i16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent true", null);
                    requestDisallowInterceptTouchEvent(true);
                    this.L = true;
                    return true;
                }
            } else {
                double d17 = i16;
                if (Math.abs(d17) > Math.abs(i17) && Math.abs(d17) >= 0.0d) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "onInterceptTouchEvent true", null);
                    requestDisallowInterceptTouchEvent(true);
                    this.L = true;
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            frameLayout.layout(getWidth(), i17, getWidth() * 2, i19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
    @Override // com.tencent.mm.plugin.finder.view.SimpleTouchableLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderLiveBubbleLayoutCompatSlideEnter.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
