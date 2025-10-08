package com.tencent.mm.plugin.vlog.ui.thumb;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import cc4.b1;
import cc4.c0;
import cc4.c1;
import cc4.d0;
import cc4.e0;
import cc4.f0;
import cc4.g0;
import cc4.h;
import cc4.h0;
import cc4.i;
import cc4.j0;
import cc4.l0;
import cc4.m0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.tav.coremedia.CMTimeRange;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l65.j;
import l65.w;
import r75.a0;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0015B!\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010'\u001a\u00020&\u00a2\u0006\u0004\b(\u0010)B\u001b\b\u0016\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u00a2\u0006\u0004\b(\u0010*J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b \u0010\u001e\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView;", "Landroid/widget/FrameLayout;", "", "", "enable", "Loh5/f0;", "setEnableLengthEdit", "Ll65/w;", "composition", "setTrack", "Lcom/tencent/mm/plugin/vlog/model/h1;", "", "timeMs", "setProgress", "Ljava/util/LinkedList;", "Lcc4/c1;", "D", "Ljava/util/LinkedList;", "getTrackList", "()Ljava/util/LinkedList;", "trackList", "Lcc4/c0;", ExifInterface.LONGITUDE_EAST, "Lcc4/c0;", "getCallback", "()Lcc4/c0;", "setCallback", "(Lcc4/c0;)V", "callback", "getSourceDuration", "()J", "sourceDuration", "getCutDuration", "cutDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MultiTrackCropView extends FrameLayout implements a0 {
    public final c1 A;
    public final c1 B;
    public Runnable C;

    /* renamed from: D, reason: from kotlin metadata */
    public final LinkedList trackList;

    /* renamed from: E, reason: from kotlin metadata */
    public c0 callback;
    public final long F;
    public final Runnable G;

    /* renamed from: d, reason: collision with root package name */
    public MultiTrackRecyclerView f165967d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayoutManager f165968e;

    /* renamed from: f, reason: collision with root package name */
    public final h f165969f;

    /* renamed from: g, reason: collision with root package name */
    public final int f165970g;

    /* renamed from: h, reason: collision with root package name */
    public final int f165971h;

    /* renamed from: i, reason: collision with root package name */
    public int f165972i;

    /* renamed from: m, reason: collision with root package name */
    public int f165973m;

    /* renamed from: n, reason: collision with root package name */
    public long f165974n;

    /* renamed from: o, reason: collision with root package name */
    public long f165975o;

    /* renamed from: p, reason: collision with root package name */
    public int f165976p;

    /* renamed from: q, reason: collision with root package name */
    public MotionEvent f165977q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f165978r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f165979s;

    /* renamed from: t, reason: collision with root package name */
    public long f165980t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f165981u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f165982v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f165983w;

    /* renamed from: x, reason: collision with root package name */
    public final int f165984x;

    /* renamed from: y, reason: collision with root package name */
    public final int f165985y;

    /* renamed from: z, reason: collision with root package name */
    public final int f165986z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTrackCropView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165969f = new h();
        this.f165970g = 112;
        this.f165971h = 63;
        this.f165972i = 1;
        this.f165981u = true;
        this.f165984x = a.B(context);
        this.f165985y = a.b(context, 40);
        this.f165986z = a.b(context, 64);
        b1 b1Var = c1.f22851o;
        this.A = b1Var.a(0);
        this.B = b1Var.a(0);
        this.trackList = new LinkedList();
        this.F = 16L;
        this.G = new g0(this);
    }

    public static final void a(MultiTrackCropView multiTrackCropView) {
        int i16 = multiTrackCropView.f165973m;
        LinkedList linkedList = multiTrackCropView.trackList;
        int i17 = 0;
        for (Object obj : linkedList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            c1 c1Var = (c1) obj;
            if (i17 != 0 && i17 != ph5.c0.h(linkedList) && multiTrackCropView.f165976p < (i16 = i16 + c1Var.f22837k)) {
                multiTrackCropView.post(new m0(multiTrackCropView, i17, c1Var));
                return;
            }
            i17 = i18;
        }
    }

    public final void b(h1 h1Var, long j16) {
        if (this.f165978r) {
            this.f165978r = false;
            this.f165979s = true;
            this.f165980t = j16;
            this.f165981u = true;
            int i16 = this.f165973m;
            long j17 = this.f165974n;
            int i17 = i16 + ((int) ((((j16 - j17) * this.f165972i) * 1.0f) / (this.f165975o - j17)));
            MultiTrackRecyclerView multiTrackRecyclerView = this.f165967d;
            if (multiTrackRecyclerView != null) {
                multiTrackRecyclerView.a1(i17 - this.f165976p, 0, null);
            } else {
                o.o("recyclerView");
                throw null;
            }
        }
    }

    public final void c(boolean z16) {
        MultiTrackRecyclerView multiTrackRecyclerView = this.f165967d;
        if (multiTrackRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        int height = multiTrackRecyclerView.getHeight();
        MultiTrackRecyclerView multiTrackRecyclerView2 = this.f165967d;
        if (multiTrackRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        int paddingTop = height - multiTrackRecyclerView2.getPaddingTop();
        if (this.f165967d == null) {
            o.o("recyclerView");
            throw null;
        }
        float paddingBottom = ((paddingTop - r3.getPaddingBottom()) * 1.0f) / this.f165970g;
        this.f165972i = 0;
        long j16 = 0;
        for (c1 c1Var : this.trackList) {
            if (z16) {
                c1Var.f22832f = (c1Var.d() / c1Var.f22853n.f165556l.f296193h) / 1000;
                c1Var.g();
            }
            c1Var.f22836j = j16;
            int iD = (int) ((((c1Var.f22832f * c1Var.f22827a) * paddingBottom) * (c1Var.f22831e - c1Var.f22830d)) / c1Var.d());
            c1Var.f22837k = iD;
            this.f165972i += iD;
            j16 += (long) ((c1Var.f22831e - c1Var.f22830d) / c1Var.f22853n.f165556l.f296193h);
        }
        this.f165974n = 0L;
        this.f165975o = j16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        if (motionEvent != null) {
            motionEvent.getRawX();
        }
        if (motionEvent != null) {
            motionEvent.getRawY();
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f165982v = false;
            this.f165981u = false;
            c0 c0Var = this.callback;
            if (c0Var != null) {
                c0Var.pause();
            }
            MultiTrackRecyclerView multiTrackRecyclerView = this.f165967d;
            if (multiTrackRecyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            multiTrackRecyclerView.e1();
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 1)) {
                MultiTrackRecyclerView multiTrackRecyclerView2 = this.f165967d;
                if (multiTrackRecyclerView2 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                if (multiTrackRecyclerView2.getScrollState() == 0) {
                    this.f165982v = false;
                    this.f165981u = true;
                } else {
                    this.f165982v = true;
                }
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                this.f165977q = MotionEvent.obtain(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final c0 getCallback() {
        return this.callback;
    }

    public final long getCutDuration() {
        long j16 = 0;
        for (c1 c1Var : this.trackList) {
            j16 += c1Var.f22831e - c1Var.f22830d;
        }
        return j16;
    }

    public final long getSourceDuration() {
        Iterator it = this.trackList.iterator();
        long jD = 0;
        while (it.hasNext()) {
            jD += ((c1) it.next()).d();
        }
        return jD;
    }

    public final LinkedList<c1> getTrackList() {
        return this.trackList;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.f43562oi2);
        o.f(viewFindViewById, "findViewById(...)");
        this.f165967d = (MultiTrackRecyclerView) viewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView.onFinishInflate.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
                MultiTrackCropView multiTrackCropView = MultiTrackCropView.this;
                int i17 = multiTrackCropView.f165976p;
                int i18 = i17 + i16;
                if (multiTrackCropView.f165983w) {
                    return super.scrollHorizontallyBy(i16, w2Var, e3Var);
                }
                int i19 = multiTrackCropView.f165973m;
                int i26 = multiTrackCropView.f165972i + i19;
                if (i18 < i19) {
                    i16 = i19 - i17;
                } else if (i18 > i26) {
                    i16 = i26 - i17;
                }
                return super.scrollHorizontallyBy(i16, w2Var, e3Var);
            }
        };
        this.f165968e = linearLayoutManager;
        MultiTrackRecyclerView multiTrackRecyclerView = this.f165967d;
        if (multiTrackRecyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView.setLayoutManager(linearLayoutManager);
        MultiTrackRecyclerView multiTrackRecyclerView2 = this.f165967d;
        if (multiTrackRecyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        h hVar = this.f165969f;
        multiTrackRecyclerView2.setAdapter(hVar);
        MultiTrackRecyclerView multiTrackRecyclerView3 = this.f165967d;
        if (multiTrackRecyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView3.setItemAnimator(null);
        MultiTrackRecyclerView multiTrackRecyclerView4 = this.f165967d;
        if (multiTrackRecyclerView4 == null) {
            o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView4.N(new i());
        MultiTrackRecyclerView multiTrackRecyclerView5 = this.f165967d;
        if (multiTrackRecyclerView5 == null) {
            o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView5.f(new d0(this));
        MultiTrackRecyclerView multiTrackRecyclerView6 = this.f165967d;
        if (multiTrackRecyclerView6 == null) {
            o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView6.P(new e0());
        hVar.f22868g = new f0(this);
    }

    public final void setCallback(c0 c0Var) {
        this.callback = c0Var;
    }

    public final void setEnableLengthEdit(boolean z16) {
    }

    public final void setProgress(long j16) {
        v.V(new h0(j16, this));
    }

    public final void setTrack(w composition) {
        o.g(composition, "composition");
        LinkedList linkedList = this.trackList;
        linkedList.clear();
        composition.k();
        CMTimeRange cMTimeRangeI = composition.i();
        long j16 = 1000;
        this.f165974n = cMTimeRangeI.getStartUs() / j16;
        this.f165975o = cMTimeRangeI.getEndUs() / j16;
        ArrayList arrayList = composition.f296265l;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            c1 c1Var = new c1((j) next, false, false);
            c1Var.f22835i = i16;
            c1Var.f22828b = this.f165970g;
            c1Var.f22827a = this.f165971h;
            arrayList2.add(c1Var);
            i16 = i17;
        }
        linkedList.addAll(arrayList2);
        this.f165978r = true;
        LinearLayoutManager linearLayoutManager = this.f165968e;
        if (linearLayoutManager == null) {
            o.o("layoutManager");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList3.add(0);
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(linearLayoutManager, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView", "setTrack", "(Lcom/tencent/mm/videocomposition/VideoComposition;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView", "setTrack", "(Lcom/tencent/mm/videocomposition/VideoComposition;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        this.f165976p = 0;
        j0 j0Var = new j0(this);
        this.C = j0Var;
        j0Var.run();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTrackCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void setTrack(h1 composition) {
        o.g(composition, "composition");
        LinkedList linkedList = this.trackList;
        linkedList.clear();
        composition.k();
        CMTimeRange cMTimeRangeI = composition.i();
        long j16 = 1000;
        this.f165974n = cMTimeRangeI.getStartUs() / j16;
        this.f165975o = cMTimeRangeI.getEndUs() / j16;
        List listM = composition.m();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listM, 10));
        Iterator it = ((ArrayList) listM).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            c1 c1Var = new c1((i1) next);
            c1Var.f22835i = i16;
            c1Var.f22828b = this.f165970g;
            c1Var.f22827a = this.f165971h;
            arrayList.add(c1Var);
            i16 = i17;
        }
        linkedList.addAll(arrayList);
        this.f165978r = true;
        LinearLayoutManager linearLayoutManager = this.f165968e;
        if (linearLayoutManager != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList2.add(0);
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(linearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView", "setTrack", "(Lcom/tencent/mm/plugin/vlog/model/VLogComposition;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView", "setTrack", "(Lcom/tencent/mm/plugin/vlog/model/VLogComposition;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            this.f165976p = 0;
            l0 l0Var = new l0(this);
            this.C = l0Var;
            l0Var.run();
            return;
        }
        o.o("layoutManager");
        throw null;
    }
}
