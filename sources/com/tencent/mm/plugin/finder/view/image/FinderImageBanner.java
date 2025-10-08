package com.tencent.mm.plugin.finder.view.image;

import ah0.v;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import ap.i;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ee;
import com.tencent.mm.plugin.finder.convert.wd;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.fq;
import com.tencent.mm.plugin.finder.view.indictor.FinderPageIndicatorView;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.u;
import di5.a;
import dz0.w6;
import fk2.c4;
import fo2.b;
import fo2.d;
import fo2.l;
import fo2.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.g;
import on2.h;
import org.chromium.base.BaseSwitches;
import pp2.k4;
import s65.a1;
import s65.k3;
import s65.o1;
import sf2.c1;
import to2.g2;
import to2.i2;
import us4.m;
import wq4.q04;
import xm2.o9;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\b\u0010L\u001a\u0004\u0018\u00010K\u00a2\u0006\u0004\bM\u0010NB#\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\b\u0010L\u001a\u0004\u0018\u00010K\u0012\u0006\u0010P\u001a\u00020O\u00a2\u0006\u0004\bM\u0010QJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00106\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010:\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R+\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u00030;j\b\u0012\u0004\u0012\u00020\u0003`<8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020C0B8\u0006\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\u00a8\u0006R"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/image/FinderImageBanner;", "Lcom/tencent/mm/plugin/finder/view/FinderBaseMediaBanner;", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "Ls65/k3;", "", "getLoopInternalMs", "", TPReportKeys.Common.COMMON_NETWORK_SPEED, "Loh5/f0;", "setLoopSpeed", "Lcom/tencent/mm/plugin/finder/view/fq;", "r", "Lcom/tencent/mm/plugin/finder/view/fq;", "getMediaType", "()Lcom/tencent/mm/plugin/finder/view/fq;", "setMediaType", "(Lcom/tencent/mm/plugin/finder/view/fq;)V", "mediaType", "Ls65/o1;", "s", "Ls65/o1;", "getIndicator", "()Ls65/o1;", "setIndicator", "(Ls65/o1;)V", "indicator", "Landroidx/recyclerview/widget/RecyclerView;", "t", "Landroidx/recyclerview/widget/RecyclerView;", "getParentRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setParentRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "parentRecyclerView", "Lon2/h;", "u", "Lon2/h;", "getImageAdapter", "()Lon2/h;", "imageAdapter", BaseSwitches.V, "F", "getCurLoopSpeed", "()F", "setCurLoopSpeed", "(F)V", "curLoopSpeed", "Lkotlin/Function0;", "w", "Ldi5/a;", "getOnStartLoop", "()Ldi5/a;", "setOnStartLoop", "(Ldi5/a;)V", "onStartLoop", "x", "getOnStopLoop", "setOnStopLoop", "onStopLoop", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "D", "Loh5/g;", "getPageChangeCallbackList", "()Ljava/util/ArrayList;", "pageChangeCallbackList", "Ljava/util/LinkedList;", "Lfk2/c4;", ExifInterface.LONGITUDE_EAST, "Ljava/util/LinkedList;", "getViewInfos", "()Ljava/util/LinkedList;", "viewInfos", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderImageBanner extends FinderBaseMediaBanner<RecyclerHorizontalViewPager> implements k3 {
    public static final /* synthetic */ int G = 0;
    public q2 A;
    public FinderLivePhotoLayout B;
    public long C;

    /* renamed from: D, reason: from kotlin metadata */
    public final g pageChangeCallbackList;

    /* renamed from: E, reason: from kotlin metadata */
    public final LinkedList viewInfos;
    public int F;

    /* renamed from: q, reason: collision with root package name */
    public long f124372q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public fq mediaType;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public o1 indicator;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public RecyclerView parentRecyclerView;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final h imageAdapter;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public float curLoopSpeed;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public a onStartLoop;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public a onStopLoop;

    /* renamed from: y, reason: collision with root package name */
    public boolean f124380y;

    /* renamed from: z, reason: collision with root package name */
    public final x0 f124381z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderImageBanner(Context context) {
        x0 x0VarA;
        super(context);
        o.g(context, "context");
        this.f124372q = getLoopInternalMs();
        this.mediaType = fq.f124216e;
        h hVar = new h();
        this.imageAdapter = hVar;
        this.curLoopSpeed = 1.0f;
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity != null) {
            x0VarA = m.b(appCompatActivity);
        } else {
            o0 o0Var = p1.f293214a;
            x0VarA = y0.a(b0.f293133a.plus(r3.a(null, 1, null)));
        }
        this.f124381z = x0VarA;
        d dVar = new d(this);
        this.pageChangeCallbackList = oh5.h.a(fo2.g.f232338d);
        this.viewInfos = new LinkedList();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = new RecyclerHorizontalViewPager(context3);
        recyclerHorizontalViewPager.setPageChangeListener(this);
        recyclerHorizontalViewPager.setOverScrollMode(0);
        recyclerHorizontalViewPager.setNestedScrollingEnabled(false);
        recyclerHorizontalViewPager.setImportantForAccessibility(2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerHorizontalViewPager.getContext());
        recyclerHorizontalViewPager.setLayoutManager(linearLayoutManager);
        linearLayoutManager.f7557u = 3;
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        recyclerHorizontalViewPager.setAdapter(hVar);
        setMediaView(recyclerHorizontalViewPager);
        hVar.registerAdapterDataObserver(dVar);
        addView(getMediaView(), 0, new FrameLayout.LayoutParams(-1, -1));
        this.F = -1;
    }

    public static final void c(FinderImageBanner finderImageBanner) {
        h hVar = finderImageBanner.imageAdapter;
        if (hVar.getItemCount() > 1) {
            int focusPosition = finderImageBanner.getFocusPosition() + 1;
            m2.j("MicroMsg.MediaBanner", "scrollToNextPage targetPosition:" + focusPosition, null);
            if (focusPosition >= hVar.getItemCount()) {
                if (focusPosition == hVar.getItemCount()) {
                    finderImageBanner.i(0, true);
                    finderImageBanner.j();
                    return;
                }
                return;
            }
            RecyclerHorizontalViewPager mediaView = finderImageBanner.getMediaView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(focusPosition));
            Collections.reverse(arrayList);
            ie0.a.d(mediaView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/image/FinderImageBanner", "smoothScrollTo", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
            mediaView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(mediaView, "com/tencent/mm/plugin/finder/view/image/FinderImageBanner", "smoothScrollTo", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
            finderImageBanner.j();
        }
    }

    private final long getLoopInternalMs() {
        bv4.m mVarC = n0.c(i.class);
        o.f(mVarC, "getService(...)");
        return ((Boolean) a20.f118939a.s0().p()).booleanValue() ? 3000L : 2500L;
    }

    private final ArrayList<k3> getPageChangeCallbackList() {
        return (ArrayList) this.pageChangeCallbackList.getValue();
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        BaseFinderFeed finderFeed = getFinderFeed();
        if (finderFeed != null && i16 < finderFeed.getFeedObject().getMediaList().size()) {
            m2.j("Finder.ImageBanner", "onPageChange position:" + i16 + " isIdle:" + z16 + " isAuto:" + z17, null);
            setFocusPosition(i16);
            boolean z18 = SystemClock.elapsedRealtime() - this.C > this.f124372q;
            this.C = 0L;
            finderFeed.R0(i16);
            if (!z18) {
                q2 q2Var = this.A;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                this.A = null;
            }
            o1 o1Var = this.indicator;
            if (o1Var != null) {
                o1Var.setCurrentIndex(i16);
            }
            if (g()) {
                FinderLivePhotoLayout finderLivePhotoLayout = this.B;
                if (finderLivePhotoLayout != null) {
                    ia0.h0(finderLivePhotoLayout.f124386h, finderLivePhotoLayout, true, false, 4, null);
                    a1.f(new l(finderLivePhotoLayout));
                }
                e(i16);
            } else {
                o1 o1Var2 = this.indicator;
                FinderPageIndicatorView finderPageIndicatorView = o1Var2 instanceof FinderPageIndicatorView ? (FinderPageIndicatorView) o1Var2 : null;
                if (finderPageIndicatorView != null) {
                    long j16 = this.f124372q;
                    ValueAnimator valueAnimator = finderPageIndicatorView.f124405n;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(j16);
                    valueAnimatorOfFloat.addUpdateListener(new go2.g(finderPageIndicatorView));
                    valueAnimatorOfFloat.start();
                    finderPageIndicatorView.f124405n = valueAnimatorOfFloat;
                }
            }
            h(this.F, i16, z18);
            Iterator<T> it = getPageChangeCallbackList().iterator();
            while (it.hasNext()) {
                ((k3) it.next()).a(i16, z16, z18);
            }
            this.F = i16;
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public View b() {
        h3 h3VarO0 = getMediaView().o0(getFocusPosition());
        if (h3VarO0 != null) {
            return h3VarO0.itemView;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner, com.tencent.mm.plugin.finder.view.u
    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        c2 adapter;
        o.g(parent, "parent");
        RecyclerView.LayoutManager layoutManager = getMediaView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (adapter = getMediaView().getAdapter()) == null || !linearLayoutManager.getF92972n()) {
            return false;
        }
        int iW = linearLayoutManager.w();
        if (iW == adapter.getItemCount() - 1) {
            Context context = getContext();
            FinderHomeSlideProfileUI finderHomeSlideProfileUI = context instanceof FinderHomeSlideProfileUI ? (FinderHomeSlideProfileUI) context : null;
            if (finderHomeSlideProfileUI != null && finderHomeSlideProfileUI.X6()) {
                return false;
            }
        }
        if (iW < 0 || iW >= adapter.getItemCount()) {
            return linearLayoutManager.getItemCount() <= 1 ? ((Number) a20.f118939a.e0().p()).intValue() != 1 : (i16 <= 0 || linearLayoutManager.x() != linearLayoutManager.getItemCount() - 1) ? (i16 < 0 && iW == 0 && linearLayoutManager.t() == 0 && ((Number) a20.f118939a.e0().p()).intValue() == 1) ? false : true : ((Number) a20.f118939a.e0().p()).intValue() != 1;
        }
        return true;
    }

    public final void d(k3 callback) {
        o.g(callback, "callback");
        getPageChangeCallbackList().add(callback);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        if (ev5.getAction() == 2) {
            this.C = SystemClock.elapsedRealtime();
        }
        return super.dispatchTouchEvent(ev5);
    }

    public final void e(int i16) {
        BaseFinderFeed finderFeed;
        View view;
        if (g() && this.f124380y && (finderFeed = getFinderFeed()) != null) {
            q2 q2Var = this.A;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.A = null;
            q04 q04Var = finderFeed.getFeedObject().getMediaList().get(i16);
            o.f(q04Var, "get(...)");
            q04 q04Var2 = q04Var;
            h3 h3VarO0 = getMediaView().o0(i16);
            FinderLivePhotoLayout finderLivePhotoLayout = (h3VarO0 == null || (view = h3VarO0.itemView) == null) ? null : (FinderLivePhotoLayout) view.findViewById(R.id.svu);
            if (finderLivePhotoLayout == null) {
                return;
            }
            if (!o.b(finderLivePhotoLayout, this.B)) {
                FinderLivePhotoLayout finderLivePhotoLayout2 = this.B;
                if (finderLivePhotoLayout2 != null) {
                    finderLivePhotoLayout2.setOnPlayCompleteListener(null);
                }
                FinderLivePhotoLayout finderLivePhotoLayout3 = this.B;
                if (finderLivePhotoLayout3 != null) {
                    finderLivePhotoLayout3.setOnProgressMsListener(null);
                }
                FinderLivePhotoLayout finderLivePhotoLayout4 = this.B;
                if (finderLivePhotoLayout4 != null) {
                    ia0.h0(finderLivePhotoLayout4.f124386h, finderLivePhotoLayout4, true, false, 4, null);
                    a1.f(new l(finderLivePhotoLayout4));
                }
                this.B = null;
            }
            finderLivePhotoLayout.setOnPlayCompleteListener(new b(this));
            finderLivePhotoLayout.setOnProgressMsListener(new fo2.c(this));
            this.B = finderLivePhotoLayout;
            o9 o9Var = finderLivePhotoLayout.videoView;
            if (!(o9Var != null ? o9Var.isPlaying() : false)) {
                finderLivePhotoLayout.L(q04Var2, FeedData.Companion.a(finderFeed));
                o9 videoView = finderLivePhotoLayout.getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                if (finderThumbPlayerProxy != null) {
                    finderThumbPlayerProxy.setPlaySpeed(this.curLoopSpeed);
                    return;
                }
                return;
            }
            o9 o9Var2 = finderLivePhotoLayout.videoView;
            if (o9Var2 != null) {
                o9Var2.setMute(true);
            }
            o9 o9Var3 = finderLivePhotoLayout.videoView;
            if (o9Var3 != null) {
                o9Var3.setVideoViewFocused(true);
            }
            o9 o9Var4 = finderLivePhotoLayout.videoView;
            if (o9Var4 != null) {
                k4.o(o9Var4, null, 1, null);
            }
        }
    }

    public final void f() {
        getPageChangeCallbackList().clear();
    }

    public final boolean g() {
        h hVar = this.imageAdapter;
        List list = hVar.f376499d;
        o.f(list, "getItems(...)");
        return ((q04) ph5.n0.Y(list, getFocusPosition())) != null && hVar.getItemViewType(getFocusPosition()) == 10003;
    }

    public final float getCurLoopSpeed() {
        return this.curLoopSpeed;
    }

    public final h getImageAdapter() {
        return this.imageAdapter;
    }

    public final o1 getIndicator() {
        return this.indicator;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public fq getMediaType() {
        return this.mediaType;
    }

    public final a getOnStartLoop() {
        return this.onStartLoop;
    }

    public final a getOnStopLoop() {
        return this.onStopLoop;
    }

    public final RecyclerView getParentRecyclerView() {
        RecyclerView recyclerView = this.parentRecyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        o.o("parentRecyclerView");
        throw null;
    }

    public final LinkedList<c4> getViewInfos() {
        return this.viewInfos;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.image.FinderImageBanner.h(int, int, boolean):void");
    }

    public final void i(int i16, boolean z16) {
        RecyclerHorizontalViewPager mediaView = getMediaView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(mediaView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/image/FinderImageBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        mediaView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(mediaView, "com/tencent/mm/plugin/finder/view/image/FinderImageBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            r8 = this;
            kotlinx.coroutines.q2 r0 = r8.A
            if (r0 == 0) goto Lc
            boolean r0 = r0.a()
            r1 = 1
            if (r0 != r1) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L10
            return
        L10:
            kotlinx.coroutines.x0 r2 = r8.f124381z
            r3 = 0
            r4 = 0
            fo2.i r5 = new fo2.i
            r0 = 0
            r5.<init>(r8, r0)
            r6 = 3
            r7 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r2, r3, r4, r5, r6, r7)
            r8.A = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.image.FinderImageBanner.j():void");
    }

    public final void k() {
        m2.j("Finder.ImageBanner", "[startLoopPlay] isAutoPlay:" + this.f124380y, null);
        if (this.f124380y) {
            return;
        }
        this.f124380y = true;
        if (g()) {
            e(getFocusPosition());
        } else {
            j();
        }
        a aVar = this.onStartLoop;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void l() {
        m2.j("Finder.ImageBanner", "[stopLoopPlay] isAutoPlay:" + this.f124380y, null);
        if (this.f124380y) {
            this.f124380y = false;
            q2 q2Var = this.A;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.A = null;
            FinderLivePhotoLayout finderLivePhotoLayout = this.B;
            if (finderLivePhotoLayout != null) {
                ia0.h0(finderLivePhotoLayout.f124386h, finderLivePhotoLayout, false, false, 4, null);
            }
            a aVar = this.onStopLoop;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f124380y) {
            j();
        }
        ArrayList<k3> pageChangeCallbackList = getPageChangeCallbackList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pageChangeCallbackList) {
            if (obj instanceof n) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wd wdVar = (wd) ((n) it.next());
            ee eeVar = wdVar.f99177d;
            if (eeVar.U != -1) {
                s0 s0Var = wdVar.f99178e;
                c1 c1Var = wdVar.f99179f;
                FinderMediaLayout mediaLayout = wdVar.f99180g;
                o.f(mediaLayout, "$mediaLayout");
                eeVar.J1(s0Var, c1Var, mediaLayout, eeVar.W, eeVar.U, eeVar.V);
            }
            eeVar.X = SystemClock.elapsedRealtime();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q2 q2Var = this.A;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.A = null;
        FinderLivePhotoLayout finderLivePhotoLayout = this.B;
        if (finderLivePhotoLayout != null) {
            finderLivePhotoLayout.setOnPlayCompleteListener(null);
        }
        FinderLivePhotoLayout finderLivePhotoLayout2 = this.B;
        if (finderLivePhotoLayout2 != null) {
            finderLivePhotoLayout2.setOnProgressMsListener(null);
        }
        FinderLivePhotoLayout finderLivePhotoLayout3 = this.B;
        if (finderLivePhotoLayout3 != null) {
            ia0.h0(finderLivePhotoLayout3.f124386h, finderLivePhotoLayout3, true, false, 4, null);
            a1.f(new l(finderLivePhotoLayout3));
        }
        this.B = null;
        ArrayList<k3> pageChangeCallbackList = getPageChangeCallbackList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pageChangeCallbackList) {
            if (obj instanceof n) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wd wdVar = (wd) ((n) it.next());
            FinderMediaLayout mediaLayout = wdVar.f99180g;
            o.f(mediaLayout, "$mediaLayout");
            wdVar.f99177d.K1(wdVar.f99178e, wdVar.f99179f, mediaLayout);
        }
        BaseFinderFeed finderFeed = getFinderFeed();
        if (finderFeed != null) {
            i2 i2Var = (i2) u.f207372a.e(w6.class).a(i2.class);
            long id6 = finderFeed.getFeedObject().getFeedObject().getId();
            float f16 = this.curLoopSpeed;
            i2Var.getClass();
            m2.j("Finder.VideoStateCacheVM", "storeImageFeedCache: feedId=" + v.t(id6) + " speedRatio:" + f16, null);
            i2Var.f366262i.put(Long.valueOf(id6), new g2(id6, f16));
        }
        this.viewInfos.clear();
    }

    public final void setCurLoopSpeed(float f16) {
        this.curLoopSpeed = f16;
    }

    public final void setIndicator(o1 o1Var) {
        this.indicator = o1Var;
    }

    public void setLoopSpeed(float f16) {
        m2.j("Finder.ImageBanner", "setLoopSpeed speed:" + f16, null);
        if (f16 <= 0.0f) {
            return;
        }
        this.curLoopSpeed = f16;
        this.f124372q = (long) (getLoopInternalMs() / f16);
        FinderLivePhotoLayout finderLivePhotoLayout = this.B;
        k4 videoView = finderLivePhotoLayout != null ? finderLivePhotoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setPlaySpeed(this.curLoopSpeed);
        }
        c4 c4Var = (c4) ph5.n0.i0(this.viewInfos);
        if (c4Var == null) {
            return;
        }
        c4Var.f230233g = 1;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public void setMediaType(fq fqVar) {
        o.g(fqVar, "<set-?>");
        this.mediaType = fqVar;
    }

    public final void setOnStartLoop(a aVar) {
        this.onStartLoop = aVar;
    }

    public final void setOnStopLoop(a aVar) {
        this.onStopLoop = aVar;
    }

    public final void setParentRecyclerView(RecyclerView recyclerView) {
        o.g(recyclerView, "<set-?>");
        this.parentRecyclerView = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderImageBanner(Context context, AttributeSet attributeSet) {
        x0 x0VarA;
        super(context, attributeSet);
        o.g(context, "context");
        this.f124372q = getLoopInternalMs();
        this.mediaType = fq.f124216e;
        h hVar = new h();
        this.imageAdapter = hVar;
        this.curLoopSpeed = 1.0f;
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity != null) {
            x0VarA = m.b(appCompatActivity);
        } else {
            o0 o0Var = p1.f293214a;
            x0VarA = y0.a(b0.f293133a.plus(r3.a(null, 1, null)));
        }
        this.f124381z = x0VarA;
        d dVar = new d(this);
        this.pageChangeCallbackList = oh5.h.a(fo2.g.f232338d);
        this.viewInfos = new LinkedList();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = new RecyclerHorizontalViewPager(context3);
        recyclerHorizontalViewPager.setPageChangeListener(this);
        recyclerHorizontalViewPager.setOverScrollMode(0);
        recyclerHorizontalViewPager.setNestedScrollingEnabled(false);
        recyclerHorizontalViewPager.setImportantForAccessibility(2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerHorizontalViewPager.getContext());
        recyclerHorizontalViewPager.setLayoutManager(linearLayoutManager);
        linearLayoutManager.f7557u = 3;
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        recyclerHorizontalViewPager.setAdapter(hVar);
        setMediaView(recyclerHorizontalViewPager);
        hVar.registerAdapterDataObserver(dVar);
        addView(getMediaView(), 0, new FrameLayout.LayoutParams(-1, -1));
        this.F = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderImageBanner(Context context, AttributeSet attributeSet, int i16) {
        x0 x0VarA;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f124372q = getLoopInternalMs();
        this.mediaType = fq.f124216e;
        h hVar = new h();
        this.imageAdapter = hVar;
        this.curLoopSpeed = 1.0f;
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity != null) {
            x0VarA = m.b(appCompatActivity);
        } else {
            o0 o0Var = p1.f293214a;
            x0VarA = y0.a(b0.f293133a.plus(r3.a(null, 1, null)));
        }
        this.f124381z = x0VarA;
        d dVar = new d(this);
        this.pageChangeCallbackList = oh5.h.a(fo2.g.f232338d);
        this.viewInfos = new LinkedList();
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = new RecyclerHorizontalViewPager(context3);
        recyclerHorizontalViewPager.setPageChangeListener(this);
        recyclerHorizontalViewPager.setOverScrollMode(0);
        recyclerHorizontalViewPager.setNestedScrollingEnabled(false);
        recyclerHorizontalViewPager.setImportantForAccessibility(2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerHorizontalViewPager.getContext());
        recyclerHorizontalViewPager.setLayoutManager(linearLayoutManager);
        linearLayoutManager.f7557u = 3;
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        recyclerHorizontalViewPager.setAdapter(hVar);
        setMediaView(recyclerHorizontalViewPager);
        hVar.registerAdapterDataObserver(dVar);
        addView(getMediaView(), 0, new FrameLayout.LayoutParams(-1, -1));
        this.F = -1;
    }
}
