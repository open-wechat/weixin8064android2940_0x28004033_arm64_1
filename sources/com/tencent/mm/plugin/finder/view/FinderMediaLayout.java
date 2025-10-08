package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.bf2;
import wq4.q04;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010_\u001a\u00020^\u0012\b\u0010a\u001a\u0004\u0018\u00010`\u00a2\u0006\u0004\bb\u0010cB#\b\u0016\u0012\u0006\u0010_\u001a\u00020^\u0012\b\u0010a\u001a\u0004\u0018\u00010`\u0012\u0006\u0010d\u001a\u00020\b\u00a2\u0006\u0004\bb\u0010eJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u001a\u0010\u000e\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000bR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010/R$\u00108\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010@\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GRB\u0010Q\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PRB\u0010U\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bR\u0010L\u001a\u0004\bS\u0010N\"\u0004\bT\u0010PR*\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010V8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\\u00a8\u0006f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderMediaLayout;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/view/p0;", "Lcom/tencent/mm/plugin/finder/view/o0;", "", "needConsiderDoubleClickDis", "Loh5/f0;", "setNeedConsiderDoubleClickDis", "", "longPressTimeout", "setLongPressTimeout", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "callback", "setFastClick", "Lcom/tencent/mm/plugin/finder/view/fq;", "d", "Lcom/tencent/mm/plugin/finder/view/fq;", "getMediaType", "()Lcom/tencent/mm/plugin/finder/view/fq;", "setMediaType", "(Lcom/tencent/mm/plugin/finder/view/fq;)V", "mediaType", "Lcom/tencent/mm/plugin/finder/view/image/FinderImageBanner;", "e", "Loh5/g;", "getImageBanner", "()Lcom/tencent/mm/plugin/finder/view/image/FinderImageBanner;", "imageBanner", "Lcom/tencent/mm/plugin/finder/view/FinderVideoBanner;", "f", "getVideoBanner", "()Lcom/tencent/mm/plugin/finder/view/FinderVideoBanner;", "videoBanner", "Lcom/tencent/mm/plugin/finder/view/FinderLiveCardMediaBanner;", "g", "getLiveCardBanner", "()Lcom/tencent/mm/plugin/finder/view/FinderLiveCardMediaBanner;", "liveCardBanner", "Lcom/tencent/mm/plugin/finder/view/FinderLiveRoomBanner;", "h", "getLiveRoomBanner", "()Lcom/tencent/mm/plugin/finder/view/FinderLiveRoomBanner;", "liveRoomBanner", "Lcom/tencent/mm/plugin/finder/view/r0;", "i", "getTouchDetector", "()Lcom/tencent/mm/plugin/finder/view/r0;", "touchDetector", "Ls65/i1;", "m", "Ls65/i1;", "getOnSingleClickListener", "()Ls65/i1;", "setOnSingleClickListener", "(Ls65/i1;)V", "onSingleClickListener", "Ls65/d1;", "n", "Ls65/d1;", "getOnDoubleClickListener", "()Ls65/d1;", "setOnDoubleClickListener", "(Ls65/d1;)V", "onDoubleClickListener", "Ls65/f1;", "o", "Ls65/f1;", "getOnLongClickListener", "()Ls65/f1;", "setOnLongClickListener", "(Ls65/f1;)V", "onLongClickListener", "Lkotlin/Function4;", "", "p", "Ldi5/r;", "getOnScrollListener", "()Ldi5/r;", "setOnScrollListener", "(Ldi5/r;)V", "onScrollListener", "q", "getOnFlingListener", "setOnFlingListener", "onFlingListener", "Lkotlin/Function0;", "r", "Ldi5/a;", "getOnTouchEventUpOrCancel", "()Ldi5/a;", "setOnTouchEventUpOrCancel", "(Ldi5/a;)V", "onTouchEventUpOrCancel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMediaLayout extends FrameLayout implements p0, o0 {

    /* renamed from: d, reason: from kotlin metadata */
    public fq mediaType;

    /* renamed from: e, reason: from kotlin metadata */
    public final oh5.g imageBanner;

    /* renamed from: f, reason: from kotlin metadata */
    public final oh5.g videoBanner;

    /* renamed from: g, reason: from kotlin metadata */
    public final oh5.g liveCardBanner;

    /* renamed from: h, reason: from kotlin metadata */
    public final oh5.g liveRoomBanner;

    /* renamed from: i, reason: from kotlin metadata */
    public final oh5.g touchDetector;

    /* renamed from: m, reason: from kotlin metadata */
    public s65.i1 onSingleClickListener;

    /* renamed from: n, reason: from kotlin metadata */
    public s65.d1 onDoubleClickListener;

    /* renamed from: o, reason: from kotlin metadata */
    public s65.f1 onLongClickListener;

    /* renamed from: p, reason: from kotlin metadata */
    public di5.r onScrollListener;

    /* renamed from: q, reason: from kotlin metadata */
    public di5.r onFlingListener;

    /* renamed from: r, reason: from kotlin metadata */
    public di5.a onTouchEventUpOrCancel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMediaLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        setId(R.id.fs6);
        this.mediaType = fq.f124215d;
        this.imageBanner = oh5.h.a(new cd(this));
        this.videoBanner = oh5.h.a(new hd(this));
        this.liveCardBanner = oh5.h.a(new dd(this));
        this.liveRoomBanner = oh5.h.a(new ed(this));
        this.touchDetector = oh5.h.a(new gd(this));
    }

    private final FinderLiveCardMediaBanner getLiveCardBanner() {
        return (FinderLiveCardMediaBanner) this.liveCardBanner.getValue();
    }

    private final r0 getTouchDetector() {
        return (r0) this.touchDetector.getValue();
    }

    public final void a(BaseFinderFeed feed, t extra) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(extra, "extra");
        FeedData feedDataA = FeedData.Companion.a(feed);
        feedDataA.setContact(feed.getContact());
        fq fqVar = this.mediaType;
        if (fqVar == fq.f124217f || fqVar == fq.f124218g) {
            getVideoBanner().setFinderFeed(feed);
            FinderVideoBanner videoBanner = getVideoBanner();
            bf2 bf2Var = new bf2();
            bf2Var.set(1, Long.valueOf(feed.getFeedObject().getRefObjectId()));
            bf2Var.set(0, Long.valueOf(feed.getFeedObject().getRefObjectFlag()));
            bf2Var.set(2, feed.getFeedObject().getRefObjectContact());
            videoBanner.setRefFeedInfo(bf2Var);
            FinderVideoLayout mediaView = getVideoBanner().getMediaView();
            xm2.k9 k9Var = extra.f125037e;
            kotlin.jvm.internal.o.d(k9Var);
            mediaView.setVideoCore(k9Var);
            getVideoBanner().getMediaView().setLongVideo(extra.f125033a);
            FinderVideoLayout.v(getVideoBanner().getMediaView(), 0, feedDataA, extra.f125036d, extra.f125035c, extra.f125034b, extra.f125038f, extra.f125039g, false, false, extra.f125040h, 384, null);
            return;
        }
        if (fqVar != fq.f124216e) {
            if (fqVar == fq.f124220i) {
                getLiveCardBanner().setFinderFeed(feed);
                FinderLiveCardMediaBanner liveCardBanner = getLiveCardBanner();
                bf2 bf2Var2 = new bf2();
                bf2Var2.set(1, Long.valueOf(feed.getFeedObject().getRefObjectId()));
                bf2Var2.set(0, Long.valueOf(feed.getFeedObject().getRefObjectFlag()));
                bf2Var2.set(2, feed.getFeedObject().getRefObjectContact());
                liveCardBanner.setRefFeedInfo(bf2Var2);
                FinderLiveCardMediaLayout mediaView2 = getLiveCardBanner().getMediaView();
                xm2.k9 k9Var2 = extra.f125037e;
                kotlin.jvm.internal.o.d(k9Var2);
                mediaView2.setVideoCore(k9Var2);
                getLiveCardBanner().getMediaView().k(feedDataA, extra.f125035c);
                return;
            }
            return;
        }
        FinderImageBanner imageBanner = getImageBanner();
        imageBanner.getClass();
        imageBanner.setFinderFeed(feed);
        androidx.recyclerview.widget.c2 adapter = imageBanner.getMediaView().getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.adapter.FinderImageBannerAdapter");
        on2.h hVar = (on2.h) adapter;
        LinkedList<q04> items = feed.getFeedObject().getMediaList();
        kotlin.jvm.internal.o.g(items, "items");
        hVar.f376499d = items;
        hVar.notifyDataSetChanged();
        s65.o1 o1Var = imageBanner.indicator;
        if (o1Var != null) {
            o1Var.setCurrentIndex(0);
        }
        imageBanner.l();
        bf2 bf2Var3 = new bf2();
        bf2Var3.set(1, Long.valueOf(feed.getFeedObject().getRefObjectId()));
        bf2Var3.set(0, Long.valueOf(feed.getFeedObject().getRefObjectFlag()));
        bf2Var3.set(2, feed.getFeedObject().getRefObjectContact());
        imageBanner.setRefFeedInfo(bf2Var3);
        to2.g2 g2Var = (to2.g2) ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).f366262i.remove(Long.valueOf(feed.getFeedObject().getFeedObject().getId()));
        if (g2Var != null) {
            imageBanner.setLoopSpeed(g2Var.f366235b);
        }
    }

    public final void b(fq mediaType, k0 extra) {
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        kotlin.jvm.internal.o.g(extra, "extra");
        this.mediaType = mediaType;
        if (mediaType != fq.f124216e) {
            if (mediaType == fq.f124217f || mediaType == fq.f124218g) {
                removeView(getVideoBanner());
                FinderVideoBanner videoBanner = getVideoBanner();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                addView(videoBanner, 0, layoutParams);
                return;
            }
            if (mediaType == fq.f124219h) {
                removeView(getLiveRoomBanner());
                FinderLiveRoomBanner liveRoomBanner = getLiveRoomBanner();
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.gravity = 17;
                addView(liveRoomBanner, 0, layoutParams2);
                return;
            }
            if (mediaType == fq.f124220i) {
                removeView(getLiveCardBanner());
                FinderLiveCardMediaBanner liveCardBanner = getLiveCardBanner();
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams3.gravity = 17;
                addView(liveCardBanner, 0, layoutParams3);
                return;
            }
            return;
        }
        removeView(getImageBanner());
        FinderImageBanner imageBanner = getImageBanner();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.gravity = 17;
        addView(imageBanner, 0, layoutParams4);
        FinderImageBanner imageBanner2 = getImageBanner();
        imageBanner2.getClass();
        imageBanner2.getMediaView().setRecycledViewPool(extra.f124465c);
        s65.o1 o1Var = extra.f124464b;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("indicator");
            throw null;
        }
        imageBanner2.indicator = o1Var;
        RecyclerView recyclerView = extra.f124463a;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        imageBanner2.setParentRecyclerView(recyclerView);
        s65.o1 o1Var2 = imageBanner2.indicator;
        if (o1Var2 != null) {
            o1Var2.setShowOnlyOneIndicator(true);
        }
        s65.o1 o1Var3 = imageBanner2.indicator;
        if (o1Var3 != null) {
            o1Var3.setOnSelectedPageListener(new fo2.e(imageBanner2));
        }
        imageBanner2.f();
        imageBanner2.setOnTouchListener(new fo2.f(imageBanner2, extra));
    }

    public final FinderBaseMediaBanner c() {
        View viewFindViewById = findViewById(R.id.fs3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (FinderBaseMediaBanner) viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "dispatchTouchEvent before action:"
            r0.<init>(r1)
            r1 = 0
            if (r8 == 0) goto L13
            int r2 = r8.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L14
        L13:
            r2 = r1
        L14:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "msg"
            kotlin.jvm.internal.o.g(r0, r2)
            boolean r0 = super.dispatchTouchEvent(r8)
            com.tencent.mm.plugin.finder.view.fq r3 = r7.mediaType
            com.tencent.mm.plugin.finder.view.fq r4 = com.tencent.mm.plugin.finder.view.fq.f124216e
            r5 = 0
            if (r3 == r4) goto L43
            com.tencent.mm.plugin.finder.storage.a20 r3 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r3 = com.tencent.mm.plugin.finder.storage.a20.Lc
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            o32.g r3 = (o32.g) r3
            java.lang.Object r3 = r3.p()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L6a
        L43:
            com.tencent.mm.plugin.finder.view.r0 r0 = r7.getTouchDetector()
            boolean r0 = r0.a(r8)
            int r3 = r8.getAction()
            r4 = 1
            if (r3 != r4) goto L54
            r3 = r4
            goto L55
        L54:
            r3 = r5
        L55:
            if (r3 != 0) goto L61
            int r3 = r8.getAction()
            r6 = 3
            if (r3 != r6) goto L5f
            r5 = r4
        L5f:
            if (r5 == 0) goto L68
        L61:
            di5.a r3 = r7.onTouchEventUpOrCancel
            if (r3 == 0) goto L68
            r3.invoke()
        L68:
            r5 = r0
            r0 = r4
        L6a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "dispatchTouchEvent after "
            r3.<init>(r4)
            r3.append(r0)
            r4 = 32
            r3.append(r4)
            r3.append(r5)
            java.lang.String r4 = " action:"
            r3.append(r4)
            if (r8 == 0) goto L8b
            int r8 = r8.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
        L8b:
            r3.append(r1)
            java.lang.String r8 = r3.toString()
            kotlin.jvm.internal.o.g(r8, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderMediaLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final FinderImageBanner getImageBanner() {
        return (FinderImageBanner) this.imageBanner.getValue();
    }

    public final FinderLiveRoomBanner getLiveRoomBanner() {
        return (FinderLiveRoomBanner) this.liveRoomBanner.getValue();
    }

    public final fq getMediaType() {
        return this.mediaType;
    }

    public final s65.d1 getOnDoubleClickListener() {
        return this.onDoubleClickListener;
    }

    public final di5.r getOnFlingListener() {
        return this.onFlingListener;
    }

    public final s65.f1 getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final di5.r getOnScrollListener() {
        return this.onScrollListener;
    }

    public final s65.i1 getOnSingleClickListener() {
        return this.onSingleClickListener;
    }

    public final di5.a getOnTouchEventUpOrCancel() {
        return this.onTouchEventUpOrCancel;
    }

    public final FinderVideoBanner getVideoBanner() {
        return (FinderVideoBanner) this.videoBanner.getValue();
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onDoubleTap(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        s65.d1 d1Var = this.onDoubleClickListener;
        if (d1Var == null) {
            return true;
        }
        d1Var.a(this, e16);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onDown(MotionEvent motionEvent) {
        SystemClock.elapsedRealtime();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onFling(MotionEvent e16, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e16, "e1");
        kotlin.jvm.internal.o.g(e26, "e2");
        di5.r rVar = this.onFlingListener;
        if (rVar != null) {
            return ((Boolean) rVar.E(e16, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public void onLongPress(MotionEvent e16) {
        View.OnLongClickListener onLongClickListener;
        kotlin.jvm.internal.o.g(e16, "e");
        s65.f1 f1Var = this.onLongClickListener;
        if (f1Var == null || (onLongClickListener = ((s65.k1) f1Var).f352542a) == null) {
            return;
        }
        onLongClickListener.onLongClick(this);
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onScroll(MotionEvent e16, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e16, "e1");
        kotlin.jvm.internal.o.g(e26, "e2");
        di5.r rVar = this.onScrollListener;
        if (rVar != null) {
            return ((Boolean) rVar.E(e16, e26, Float.valueOf(f16), Float.valueOf(f17))).booleanValue();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.tencent.mm.plugin.finder.view.o0
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        s65.i1 i1Var = this.onSingleClickListener;
        if (i1Var == null) {
            return true;
        }
        i1Var.a(this, motionEvent);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mediaType != fq.f124216e) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.Lc).getValue()).p()).booleanValue()) {
                boolean zA = getTouchDetector().a(motionEvent);
                if (!(motionEvent.getAction() == 1)) {
                    if (!(motionEvent.getAction() == 3)) {
                        return zA;
                    }
                }
                di5.a aVar = this.onTouchEventUpOrCancel;
                if (aVar == null) {
                    return zA;
                }
                aVar.invoke();
                return zA;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setFastClick(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        getTouchDetector().f124879j = new fd(callback);
    }

    public final void setLongPressTimeout(int i16) {
        getTouchDetector().f124876g = i16;
    }

    public final void setMediaType(fq fqVar) {
        kotlin.jvm.internal.o.g(fqVar, "<set-?>");
        this.mediaType = fqVar;
    }

    public final void setNeedConsiderDoubleClickDis(boolean z16) {
        getTouchDetector().f124891v = z16;
    }

    public final void setOnDoubleClickListener(s65.d1 d1Var) {
        this.onDoubleClickListener = d1Var;
    }

    public final void setOnFlingListener(di5.r rVar) {
        this.onFlingListener = rVar;
    }

    public final void setOnLongClickListener(s65.f1 f1Var) {
        this.onLongClickListener = f1Var;
    }

    public final void setOnScrollListener(di5.r rVar) {
        this.onScrollListener = rVar;
    }

    public final void setOnSingleClickListener(s65.i1 i1Var) {
        this.onSingleClickListener = i1Var;
    }

    public final void setOnTouchEventUpOrCancel(di5.a aVar) {
        this.onTouchEventUpOrCancel = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMediaLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        setId(R.id.fs6);
        this.mediaType = fq.f124215d;
        this.imageBanner = oh5.h.a(new cd(this));
        this.videoBanner = oh5.h.a(new hd(this));
        this.liveCardBanner = oh5.h.a(new dd(this));
        this.liveRoomBanner = oh5.h.a(new ed(this));
        this.touchDetector = oh5.h.a(new gd(this));
    }
}
