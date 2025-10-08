package uc4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import cc4.c1;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import java.util.ArrayList;
import java.util.Collections;
import ph5.n0;

/* loaded from: classes10.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VLogThumbView f372143d;

    /* renamed from: e */
    public final /* synthetic */ long f372144e;

    /* renamed from: f */
    public final /* synthetic */ long f372145f;

    /* renamed from: g */
    public final /* synthetic */ boolean f372146g;

    public v(VLogThumbView vLogThumbView, long j16, long j17, boolean z16) {
        this.f372143d = vLogThumbView;
        this.f372144e = j16;
        this.f372145f = j17;
        this.f372146g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VLogThumbView vLogThumbView = this.f372143d;
        int width = vLogThumbView.getWidth();
        int height = (vLogThumbView.getRecyclerView().getHeight() - vLogThumbView.getRecyclerView().getPaddingTop()) - vLogThumbView.getRecyclerView().getPaddingBottom();
        if (width <= 0 || height <= 0) {
            vLogThumbView.getRecyclerView().post(vLogThumbView.f166086r);
            return;
        }
        float f16 = (height * 1.0f) / vLogThumbView.f166074J;
        float f17 = width / (vLogThumbView.K * f16);
        long j16 = this.f372144e;
        float f18 = ((float) j16) / 1000.0f < f17 ? j16 / f17 : 1000.0f;
        vLogThumbView.f166079h = 0;
        for (cc4.a aVar : vLogThumbView.C) {
            if (aVar.f22833g.isEmpty() && (aVar instanceof c1)) {
                aVar.f22832f = ((aVar.f22831e - aVar.f22830d) / f18) / ((c1) aVar).f22853n.f165556l.f296193h;
                aVar.f();
            }
            vLogThumbView.f166079h += (int) (aVar.f22832f * aVar.f22827a * f16);
        }
        vLogThumbView.f166085q = (vLogThumbView.f166079h * 1.0f) / (vLogThumbView.f166081m - vLogThumbView.f166080i);
        c1 c1Var = vLogThumbView.f166087s;
        int i16 = width / 2;
        ViewGroup.LayoutParams layoutParams = vLogThumbView.getRecyclerView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        c1Var.f22829c = i16 - ((FrameLayout.LayoutParams) layoutParams).getMarginStart();
        vLogThumbView.f166088t.f22829c = i16;
        if (!kotlin.jvm.internal.o.b(n0.Y(vLogThumbView.C, 0), vLogThumbView.f166087s)) {
            vLogThumbView.C.add(0, vLogThumbView.f166087s);
            vLogThumbView.C.add(vLogThumbView.f166088t);
        }
        vLogThumbView.f166078g.x(vLogThumbView.C);
        vLogThumbView.f166078g.notifyDataSetChanged();
        vLogThumbView.getRecyclerView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        vLogThumbView.B = true;
        if (this.f372145f != -1) {
            int i17 = (int) ((r5 - vLogThumbView.f166080i) * vLogThumbView.f166085q);
            vLogThumbView.f166084p = i17;
            LinearLayoutManager linearLayoutManager = vLogThumbView.f166077f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(-i17));
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$updateTracks$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$updateTracks$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        if (this.f372146g) {
            int i18 = vLogThumbView.f166083o;
            vLogThumbView.f166084p = i18;
            LinearLayoutManager linearLayoutManager2 = vLogThumbView.f166077f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(-i18));
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(linearLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$updateTracks$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager2.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$updateTracks$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
