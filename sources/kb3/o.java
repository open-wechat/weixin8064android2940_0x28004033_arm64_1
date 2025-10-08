package kb3;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.widget.MvFrameListView;
import com.tencent.mm.plugin.mv.ui.widget.RangeSliderView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;

/* loaded from: classes10.dex */
public final class o extends c2 {

    /* renamed from: d */
    public final f f288236d;

    /* renamed from: e */
    public final h f288237e;

    /* renamed from: f */
    public di5.l f288238f;

    public o(f callback, h provider) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f288236d = callback;
        this.f288237e = provider;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f288237e.getTracks().size() + 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            return 1;
        }
        h hVar = this.f288237e;
        if (i16 == hVar.getTracks().size() + 1) {
            return 4;
        }
        return i16 == hVar.getTracks().size() + 2 ? 3 : 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = holder instanceof n;
        h hVar = this.f288237e;
        if (!z16) {
            if (!(holder instanceof g)) {
                if (holder instanceof i) {
                    i iVar = (i) holder;
                    View view = iVar.itemView;
                    ViewGroup viewGroup = iVar.f288215d;
                    view.setLayoutParams(new ViewGroup.LayoutParams(viewGroup.getWidth() / 2, (viewGroup.getHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom()));
                    return;
                }
                return;
            }
            g gVar = (g) holder;
            int fillingWidth = hVar.getDraggingIndex() == -1 ? hVar.getFillingWidth() : 0;
            m2.j("MicroMsg.MvTracksAdapter", "filling " + fillingWidth, null);
            View view2 = gVar.itemView;
            ViewGroup viewGroup2 = gVar.f288200d;
            view2.setLayoutParams(new ViewGroup.LayoutParams(fillingWidth, (viewGroup2.getHeight() - viewGroup2.getPaddingTop()) - viewGroup2.getPaddingBottom()));
            return;
        }
        n nVar = (n) holder;
        cc4.a trackInfo = (cc4.a) hVar.getTracks().get(i16 - 1);
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        int iH = nVar.h();
        View view3 = nVar.itemView;
        o oVar = nVar.f288235g;
        view3.setOnClickListener(new k(trackInfo, oVar, iH, nVar));
        ib3.i thumbLoader = oVar.f288237e.getThumbLoader();
        if (thumbLoader != null) {
            MvFrameListView mvFrameListView = nVar.f288232d;
            mvFrameListView.getClass();
            mvFrameListView.f143184e = trackInfo;
            mvFrameListView.f143185f = thumbLoader;
            int i17 = trackInfo.f22827a;
            Rect rect = mvFrameListView.f143187h;
            rect.right = i17;
            rect.bottom = trackInfo.f22828b;
            float fD = (i17 * trackInfo.f22832f) / trackInfo.d();
            mvFrameListView.setDrawStart((int) (trackInfo.f22830d * fD));
            mvFrameListView.setDrawEnd((int) (fD * trackInfo.f22831e));
            q2 q2Var = mvFrameListView.f143186g;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            h2 h2Var = h2.f293122d;
            o0 o0Var = p1.f293214a;
            mvFrameListView.f143186g = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new b(thumbLoader, trackInfo, mvFrameListView, null), 2, null);
        }
        int iH2 = nVar.h();
        h hVar2 = oVar.f288237e;
        boolean z17 = iH2 == hVar2.getTracks().size() - 1;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        if (!z17 || hVar2.getFillingWidth() > 0) {
            f0Var.f292775d += hVar2.getSpaceSize();
        }
        boolean z18 = iH == hVar2.getSelectedIndex();
        RangeSliderView rangeSliderView = nVar.f288233e;
        rangeSliderView.setActive(z18);
        rangeSliderView.setMaxEnd(((int) (trackInfo.d() * hVar2.getWidthPerMills())) - f0Var.f292775d);
        rangeSliderView.setMinWidth(((int) (2000 * hVar2.getWidthPerMills())) - f0Var.f292775d);
        rangeSliderView.setStart((int) (trackInfo.f22830d * hVar2.getWidthPerMills()));
        if (hVar2.getDraggingIndex() != -1) {
            rangeSliderView.setEnd(trackInfo.f22827a);
        } else {
            rangeSliderView.setEnd(((int) (trackInfo.f22831e * hVar2.getWidthPerMills())) - f0Var.f292775d);
        }
        rangeSliderView.setKeepSizeOnStartChanged(iH == 0);
        rangeSliderView.setCallback(new m(oVar, iH, f0Var, nVar));
        if (iH == hVar2.getDraggingIndex()) {
            View view4 = nVar.f288234f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder", "bind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder", "bind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = nVar.f288234f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder", "bind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder", "bind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m2.j("MicroMsg.MvTracksAdapter", "bind[" + nVar.h() + "]: time=" + trackInfo.f22836j + ", duration=" + (trackInfo.f22831e - trackInfo.f22830d) + ", width=" + (rangeSliderView.getEnd() - rangeSliderView.getStart()) + ", clipWidth=" + f0Var.f292775d, null);
        nVar.itemView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1 || i16 == 3) {
            return new i(parent);
        }
        if (i16 == 4) {
            return new g(parent);
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.c4y, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new n(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 holder) {
        ib3.i iVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof n) {
            MvFrameListView mvFrameListView = ((n) holder).f288232d;
            cc4.a aVar = mvFrameListView.f143184e;
            m2.j("MicroMsg.MvFrameListView", aVar + " stop", null);
            if (aVar != null && (iVar = mvFrameListView.f143185f) != null) {
                m2.j("MicroMsg.ThumbCachedLoader", "stop " + aVar, null);
                ib3.a aVarA = iVar.a(aVar);
                aVarA.f269185b.clear();
                aVarA.f269186c.clear();
                q2 q2Var = aVarA.f269189f;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                aVarA.f269189f = null;
                l65.k kVar = aVarA.f269184a;
                if (kVar != null) {
                    kVar.destroy();
                }
                aVarA.f269184a = null;
            }
            q2 q2Var2 = mvFrameListView.f143186g;
            if (q2Var2 != null) {
                o2.a(q2Var2, null, 1, null);
            }
            mvFrameListView.f143186g = null;
        }
    }
}
