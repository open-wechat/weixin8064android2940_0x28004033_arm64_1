package com.tencent.mm.plugin.vlog.ui.thumb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc4.a1;
import cc4.b1;
import cc4.c1;
import cc4.r;
import cc4.t0;
import cc4.u0;
import cc4.v0;
import cc4.w0;
import cc4.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.SliderSeekBar;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l65.j;
import l65.w;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import r75.a0;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001!B!\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010-\u001a\u00020\u0015\u00a2\u0006\u0004\b.\u0010/B\u001b\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b.\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003R(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\u00a8\u00061"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/thumb/TrackCropView;", "Landroid/widget/FrameLayout;", "", "", "getScrollTime", "", "enable", "Loh5/f0;", "setEnableLengthEdit", "Ll65/w;", "composition", "setTrack", "timeMs", "setProgress", "Lcom/tencent/mm/plugin/mmsight/segment/SliderSeekBar;", "<set-?>", "h", "Lcom/tencent/mm/plugin/mmsight/segment/SliderSeekBar;", "getSeekSlider", "()Lcom/tencent/mm/plugin/mmsight/segment/SliderSeekBar;", "seekSlider", "", "w", "I", "getDragCnt", "()I", "setDragCnt", "(I)V", "dragCnt", "x", "getCutCnt", "setCutCnt", "cutCnt", "Lcc4/t0;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcc4/t0;", "getCallback", "()Lcc4/t0;", "setCallback", "(Lcc4/t0;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TrackCropView extends FrameLayout implements a0 {

    /* renamed from: A */
    public t0 callback;

    /* renamed from: d */
    public final String f165997d;

    /* renamed from: e */
    public RecyclerView f165998e;

    /* renamed from: f */
    public final LinearLayoutManager f165999f;

    /* renamed from: g */
    public final r f166000g;

    /* renamed from: h, reason: from kotlin metadata */
    public SliderSeekBar seekSlider;

    /* renamed from: i */
    public final int f166002i;

    /* renamed from: m */
    public final int f166003m;

    /* renamed from: n */
    public long f166004n;

    /* renamed from: o */
    public long f166005o;

    /* renamed from: p */
    public long f166006p;

    /* renamed from: q */
    public long f166007q;

    /* renamed from: r */
    public float f166008r;

    /* renamed from: s */
    public int f166009s;

    /* renamed from: t */
    public int f166010t;

    /* renamed from: u */
    public final c1 f166011u;

    /* renamed from: v */
    public final c1 f166012v;

    /* renamed from: w, reason: from kotlin metadata */
    public int dragCnt;

    /* renamed from: x, reason: from kotlin metadata */
    public int cutCnt;

    /* renamed from: y */
    public Runnable f166015y;

    /* renamed from: z */
    public boolean f166016z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCropView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f165997d = "MicroMsg.TrackCropView";
        this.f165999f = new LinearLayoutManager(context, 0, false);
        this.f166000g = new r();
        this.f166002i = 112;
        this.f166003m = 63;
        this.f166007q = 1L;
        this.f166008r = 1.0f;
        b1 b1Var = c1.f22851o;
        this.f166011u = b1Var.a(0);
        this.f166012v = b1Var.a(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0047, code lost:
    
        if (r4 == null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x004b, code lost:
    
        if (r10.seekSlider != null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0050, code lost:
    
        if (r10.f166016z != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0053, code lost:
    
        r0 = r0;
        r1 = (long) (((r2.getLeftSliderBound() - r4.getLeft()) / r10.f166008r) + r0);
        r10.f166006p = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0067, code lost:
    
        if (r1 >= 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0069, code lost:
    
        r10.f166006p = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x006b, code lost:
    
        kotlin.jvm.internal.o.d(r10.seekSlider);
        r0 = (long) (((r1.getRightSliderBound() - r4.getLeft()) / r10.f166008r) + r0);
        r10.f166007q = r0;
        r2 = r10.f166004n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0085, code lost:
    
        if (r0 <= r2) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0087, code lost:
    
        r10.f166007q = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x008a, code lost:
    
        r10.f166006p = 0;
        r10.f166007q = r10.f166004n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0090, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView r10) {
        /*
            androidx.recyclerview.widget.RecyclerView r0 = r10.f165998e
            r1 = 0
            java.lang.String r2 = "recyclerView"
            if (r0 == 0) goto L91
            int r0 = r0.getChildCount()
            r3 = 0
            r4 = r1
        Ld:
            r5 = 0
            if (r3 >= r0) goto L46
            androidx.recyclerview.widget.RecyclerView r7 = r10.f165998e
            if (r7 == 0) goto L42
            android.view.View r7 = r7.getChildAt(r3)
            boolean r8 = r7 instanceof com.tencent.mm.plugin.vlog.ui.thumb.FrameListView
            if (r8 == 0) goto L3f
            androidx.recyclerview.widget.RecyclerView r4 = r10.f165998e
            if (r4 == 0) goto L3b
            int r4 = r4.t0(r7)
            if (r4 < 0) goto L39
            cc4.r r8 = r10.f166000g
            int r9 = r8.getItemCount()
            if (r4 >= r9) goto L39
            cc4.a r0 = r8.v(r4)
            long r0 = r0.c()
            r4 = r7
            goto L47
        L39:
            r4 = r7
            goto L3f
        L3b:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L3f:
            int r3 = r3 + 1
            goto Ld
        L42:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L46:
            r0 = r5
        L47:
            if (r4 == 0) goto L8a
            com.tencent.mm.plugin.mmsight.segment.SliderSeekBar r2 = r10.seekSlider
            if (r2 != 0) goto L4e
            goto L8a
        L4e:
            boolean r3 = r10.f166016z
            if (r3 != 0) goto L53
            goto L90
        L53:
            int r2 = r2.getLeftSliderBound()
            int r3 = r4.getLeft()
            int r2 = r2 - r3
            float r2 = (float) r2
            float r3 = r10.f166008r
            float r2 = r2 / r3
            float r0 = (float) r0
            float r2 = r2 + r0
            long r1 = (long) r2
            r10.f166006p = r1
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L6b
            r10.f166006p = r5
        L6b:
            com.tencent.mm.plugin.mmsight.segment.SliderSeekBar r1 = r10.seekSlider
            kotlin.jvm.internal.o.d(r1)
            int r1 = r1.getRightSliderBound()
            int r2 = r4.getLeft()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r2 = r10.f166008r
            float r1 = r1 / r2
            float r1 = r1 + r0
            long r0 = (long) r1
            r10.f166007q = r0
            long r2 = r10.f166004n
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L90
            r10.f166007q = r2
            goto L90
        L8a:
            r10.f166006p = r5
            long r0 = r10.f166004n
            r10.f166007q = r0
        L90:
            return
        L91:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView.a(com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView):void");
    }

    public static void b(TrackCropView trackCropView, h1 composition, long j16, long j17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            j16 = -1;
        }
        if ((i16 & 4) != 0) {
            j17 = -1;
        }
        trackCropView.getClass();
        o.g(composition, "composition");
        trackCropView.dragCnt = 0;
        trackCropView.cutCnt = 0;
        LinkedList linkedList = new LinkedList();
        trackCropView.f166004n = composition.k();
        CMTimeRange cMTimeRangeI = composition.i();
        long j18 = trackCropView.f166004n;
        if (j18 > 60000) {
            j18 = 60000;
        }
        trackCropView.f166005o = j18;
        trackCropView.f166006p = j16;
        trackCropView.f166007q = j17;
        if (j16 < 0 || j17 < 0) {
            long j19 = 1000;
            trackCropView.f166006p = cMTimeRangeI.getStartUs() / j19;
            trackCropView.f166007q = cMTimeRangeI.getEndUs() / j19;
        }
        List listM = composition.m();
        ArrayList arrayList = new ArrayList(d0.q(listM, 10));
        Iterator it = ((ArrayList) listM).iterator();
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            c1 c1Var = new c1((i1) next);
            c1Var.f22835i = i17;
            c1Var.f22828b = trackCropView.f166002i;
            c1Var.f22827a = trackCropView.f166003m;
            arrayList.add(c1Var);
            i17 = i18;
        }
        linkedList.addAll(arrayList);
        trackCropView.f166016z = false;
        a1 a1Var = new a1(trackCropView, linkedList, 3000L);
        trackCropView.f166015y = a1Var;
        a1Var.run();
    }

    private final long getScrollTime() {
        long jC;
        RecyclerView recyclerView = this.f165998e;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        int childCount = recyclerView.getChildCount();
        int i16 = 0;
        View view = null;
        while (true) {
            if (i16 >= childCount) {
                jC = 0;
                break;
            }
            RecyclerView recyclerView2 = this.f165998e;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            View childAt = recyclerView2.getChildAt(i16);
            if (childAt instanceof FrameListView) {
                RecyclerView recyclerView3 = this.f165998e;
                if (recyclerView3 == null) {
                    o.o("recyclerView");
                    throw null;
                }
                int iT0 = recyclerView3.t0(childAt);
                if (iT0 >= 0) {
                    r rVar = this.f166000g;
                    if (iT0 < rVar.getItemCount()) {
                        jC = rVar.v(iT0).c();
                        view = childAt;
                        break;
                    }
                }
                view = childAt;
            }
            i16++;
        }
        if (view == null) {
            return 0L;
        }
        return (long) (((-view.getLeft()) / this.f166008r) + jC);
    }

    public final t0 getCallback() {
        return this.callback;
    }

    public final int getCutCnt() {
        return this.cutCnt;
    }

    public final int getDragCnt() {
        return this.dragCnt;
    }

    public final SliderSeekBar getSeekSlider() {
        return this.seekSlider;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.oi2);
        o.f(viewFindViewById, "findViewById(...)");
        this.f165998e = (RecyclerView) viewFindViewById;
        SliderSeekBar sliderSeekBar = (SliderSeekBar) findViewById(R.id.oi1);
        this.seekSlider = sliderSeekBar;
        if (sliderSeekBar != null) {
            sliderSeekBar.setMaskColor(1999383596);
        }
        SliderSeekBar sliderSeekBar2 = this.seekSlider;
        if (sliderSeekBar2 != null) {
            sliderSeekBar2.setEnableHapticAtEdge(true);
        }
        RecyclerView recyclerView = this.f165998e;
        if (recyclerView == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(this.f165999f);
        RecyclerView recyclerView2 = this.f165998e;
        if (recyclerView2 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(this.f166000g);
        RecyclerView recyclerView3 = this.f165998e;
        if (recyclerView3 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView3.setItemAnimator(null);
        RecyclerView recyclerView4 = this.f165998e;
        if (recyclerView4 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView4.f(new u0(this));
        RecyclerView recyclerView5 = this.f165998e;
        if (recyclerView5 == null) {
            o.o("recyclerView");
            throw null;
        }
        recyclerView5.P(new v0(this));
        w0 w0Var = new w0(this);
        SliderSeekBar sliderSeekBar3 = this.seekSlider;
        if (sliderSeekBar3 != null) {
            sliderSeekBar3.setOnSliderTouchListener(w0Var);
        }
    }

    public final void setCallback(t0 t0Var) {
        this.callback = t0Var;
    }

    public final void setCutCnt(int i16) {
        this.cutCnt = i16;
    }

    public final void setDragCnt(int i16) {
        this.dragCnt = i16;
    }

    public final void setEnableLengthEdit(boolean z16) {
        if (z16) {
            SliderSeekBar sliderSeekBar = this.seekSlider;
            if (sliderSeekBar != null) {
                sliderSeekBar.f140138f = false;
                return;
            }
            return;
        }
        SliderSeekBar sliderSeekBar2 = this.seekSlider;
        if (sliderSeekBar2 != null) {
            sliderSeekBar2.f140138f = true;
        }
    }

    public final void setProgress(long j16) {
        float f16 = this.f166009s / this.f166008r;
        SliderSeekBar sliderSeekBar = this.seekSlider;
        if (sliderSeekBar != null) {
            sliderSeekBar.setCursorPos((j16 - getScrollTime()) / (this.f166005o + (f16 * 2)));
        }
    }

    public final void setTrack(w composition) {
        o.g(composition, "composition");
        this.dragCnt = 0;
        this.cutCnt = 0;
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = composition.f296265l;
        long j16 = ((j) n0.V(arrayList)).f296191f;
        long jK = (composition.k() - 0) + j16;
        long jK2 = (composition.k() - 0) + j16 + (((j) n0.g0(arrayList)).f296195j - ((j) n0.g0(arrayList)).f296192g);
        this.f166004n = jK2;
        if (jK2 > 60000) {
            jK2 = 60000;
        }
        this.f166005o = jK2;
        this.f166006p = j16;
        this.f166007q = jK;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                linkedList.addAll(arrayList2);
                if (linkedList.size() == 1) {
                    int i17 = ((c1) linkedList.get(0)).f22853n.f165546b;
                }
                this.f166016z = false;
                y0 y0Var = new y0(this, linkedList, 1000L);
                this.f166015y = y0Var;
                y0Var.run();
                return;
            }
            Object next = it.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            j jVar = (j) next;
            boolean z17 = i16 == 0;
            if (i16 != arrayList.size() - 1) {
                z16 = false;
            }
            c1 c1Var = new c1(jVar, z17, z16);
            c1Var.f22835i = i16;
            c1Var.f22828b = this.f166002i;
            c1Var.f22827a = this.f166003m;
            arrayList2.add(c1Var);
            i16 = i18;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
