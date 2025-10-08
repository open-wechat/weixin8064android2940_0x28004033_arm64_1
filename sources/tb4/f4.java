package tb4;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class f4 extends ki3.a implements a0, b0 {

    /* renamed from: f, reason: collision with root package name */
    public final View f363103f;

    /* renamed from: g, reason: collision with root package name */
    public final View f363104g;

    /* renamed from: h, reason: collision with root package name */
    public final VLogThumbView f363105h;

    /* renamed from: i, reason: collision with root package name */
    public final int f363106i;

    /* renamed from: m, reason: collision with root package name */
    public final int f363107m;

    /* renamed from: n, reason: collision with root package name */
    public long f363108n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(View layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363103f = layout;
        View viewFindViewById = layout.findViewById(R.id.p4d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f363104g = viewFindViewById;
        View viewFindViewById2 = layout.findViewById(R.id.p4k);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        VLogThumbView vLogThumbView = (VLogThumbView) viewFindViewById2;
        this.f363105h = vLogThumbView;
        this.f363106i = 112;
        this.f363107m = 63;
        vLogThumbView.setOnSelectCallback(new d4(status));
        this.f363108n = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // tb4.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r5) {
        /*
            r4 = this;
            long r0 = r4.f363108n
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L15
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            r0 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L22
        L15:
            com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView r0 = r4.f363105h
            java.util.Objects.toString(r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            r4.f363108n = r0
        L22:
            android.view.View r0 = r4.f363104g
            boolean r0 = r0.isShown()
            if (r0 != 0) goto L2b
            return
        L2b:
            tb4.e4 r0 = new tb4.e4
            r0.<init>(r4, r5)
            ah0.v.V(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tb4.f4.c(long):void");
    }

    @Override // tb4.b0
    public void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16) {
        long j17;
        cc4.c1 c1Var;
        if (this.f363104g.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogThumbViewPlugin", "thumbViewRoot not visible ignore update", null);
            return;
        }
        if (h1Var != null) {
            CMTimeRange cMTimeRangeI = h1Var.i();
            long j18 = 1000;
            long startUs = cMTimeRangeI.getStartUs() / j18;
            long endUs = cMTimeRangeI.getEndUs() / j18;
            long jG = h1Var.g();
            List listM = h1Var.m();
            ArrayList arrayList = new ArrayList();
            int i16 = 0;
            for (Object obj : listM) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) obj;
                l65.j jVar = i1Var.f165556l;
                long j19 = startUs;
                if (jVar.f296190e < j19 || jVar.f296189d > endUs) {
                    j17 = j18;
                    c1Var = null;
                } else {
                    c1Var = new cc4.c1(i1Var);
                    c1Var.f22835i = i16;
                    l65.j jVar2 = c1Var.f22853n.f165556l;
                    j17 = j18;
                    if (jVar2.f296189d < j19) {
                        c1Var.f22830d = jVar2.f296191f + ((long) ((j19 - r13) * jVar2.f296193h));
                    }
                    if (jVar2.f296190e > endUs) {
                        c1Var.f22831e = jVar2.f296192g - ((long) ((r4 - endUs) * jVar2.f296193h));
                    }
                    c1Var.f22828b = this.f363106i;
                    c1Var.f22827a = this.f363107m;
                }
                if (c1Var != null) {
                    arrayList.add(c1Var);
                }
                i16 = i17;
                startUs = j19;
                j18 = j17;
            }
            long j26 = j18;
            VLogThumbView vLogThumbView = this.f363105h;
            vLogThumbView.getClass();
            vLogThumbView.f166076e.setVisibility(0);
            LinkedList linkedList = vLogThumbView.C;
            linkedList.clear();
            linkedList.addAll(arrayList);
            vLogThumbView.f166079h = 0;
            vLogThumbView.E = jG;
            vLogThumbView.f166080i = cMTimeRangeI.getStartUs() / j26;
            long endUs2 = cMTimeRangeI.getEndUs() / j26;
            vLogThumbView.f166081m = endUs2;
            long j27 = endUs2 - vLogThumbView.f166080i;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogThumbView", "onUpdate, duration:" + (vLogThumbView.f166081m - vLogThumbView.f166080i) + ", visibility:" + vLogThumbView.isShown() + " seekTo:" + j16 + " seekToOrigin:" + z16, null);
            vLogThumbView.recyclerView.removeCallbacks(vLogThumbView.f166086r);
            vLogThumbView.f166086r = new uc4.v(vLogThumbView, j27, j16, z16);
            vLogThumbView.B = false;
            vLogThumbView.f166082n = false;
            vLogThumbView.f166083o = vLogThumbView.f166084p;
            vLogThumbView.f166084p = 0;
            LinearLayoutManager linearLayoutManager = vLogThumbView.f166077f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(linearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView", "updateTracks", "(JLcom/tencent/tav/coremedia/CMTimeRange;JZLjava/util/List;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView", "updateTracks", "(JLcom/tencent/tav/coremedia/CMTimeRange;JZLjava/util/List;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            Runnable runnable = vLogThumbView.f166086r;
            if (runnable != null) {
                ((uc4.v) runnable).run();
            }
        }
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
        VLogThumbView vLogThumbView = this.f363105h;
        vLogThumbView.f166093y = c0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogThumbView", "onStart: ", null);
        if (vLogThumbView.isShown()) {
            vLogThumbView.f166082n = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogThumbView", "onStart thumbViewRoot not visible ignore", null);
        }
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // ki3.r2
    public void release() {
        RecyclerView recyclerView = this.f363105h.recyclerView;
        ji5.k kVarL = ji5.p.l(0, recyclerView.getChildCount());
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        ph5.x0 it = kVarL.iterator();
        while (((ji5.j) it).f280347f) {
            arrayList.add(recyclerView.getChildAt(it.b()));
        }
        Iterator it5 = ((ArrayList) ph5.j0.G(arrayList, FrameListView.class)).iterator();
        while (it5.hasNext()) {
            FrameListView frameListView = (FrameListView) it5.next();
            l65.k kVar = frameListView.f165962x;
            if (kVar != null) {
                kVar.destroy();
            }
            frameListView.f165962x = null;
            frameListView.f165947f = null;
            com.tencent.mm.sdk.platformtools.m2.j(frameListView.f165945d, "clearThumb", null);
            frameListView.f165948g.clear();
            frameListView.f165949h = null;
            frameListView.postInvalidate();
        }
        l65.c cVar = l65.h.f296176h;
        l65.h.f296177i.evictAll();
    }

    @Override // ki3.r2
    public void reset() {
        this.f363105h.a(-1, 0L, 0L);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f363104g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/VLogThumbViewPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/VLogThumbViewPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = i16 == 0;
        VLogThumbView vLogThumbView = this.f363105h;
        vLogThumbView.D = z16;
        vLogThumbView.f166076e.setVisibility(i16);
    }

    public final void z(int i16, long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogThumbViewPlugin", "selectTrack:" + i16, null);
        this.f363105h.a(i16, j16, j17);
    }
}
