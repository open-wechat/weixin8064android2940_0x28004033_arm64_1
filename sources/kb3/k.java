package kb3;

import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.k72;

/* loaded from: classes10.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cc4.a f288223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f288224e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f288225f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f288226g;

    public k(cc4.a aVar, o oVar, int i16, n nVar) {
        this.f288223d = aVar;
        this.f288224e = oVar;
        this.f288225f = i16;
        this.f288226g = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("clicked ");
        cc4.a aVar = this.f288223d;
        sb6.append(aVar);
        m2.j("MicroMsg.MvTracksAdapter", sb6.toString(), null);
        o oVar = this.f288224e;
        MvTracksEditView mvTracksEditView = ((q) oVar.f288236d).f288243a;
        List<cc4.a> tracks = mvTracksEditView.getTracks();
        int i16 = this.f288225f;
        long jD = tracks.get(i16).d();
        if (jD < 2000) {
            m2.s("MicroMsg.MvTracksEditView", "video's duration is too short: index=" + i16 + ", duration=" + jD, null);
        } else {
            cc4.a aVar2 = mvTracksEditView.getTracks().get(i16);
            m2.j("MicroMsg.MvTracksEditView", "startSelecting: " + i16 + ", start=" + aVar2.f22830d + ", end=" + aVar2.f22831e, null);
            int selectedIndex = mvTracksEditView.getSelectedIndex();
            o oVar2 = mvTracksEditView.f143193g;
            if (selectedIndex != -1) {
                int selectedIndex2 = mvTracksEditView.getSelectedIndex();
                oVar2.getClass();
                oVar2.notifyItemChanged(selectedIndex2 + 1);
            }
            mvTracksEditView.setSelectedIndex(i16);
            oVar2.getClass();
            oVar2.notifyItemChanged(i16 + 1);
            mvTracksEditView.f143206w.f288170r = false;
            mvTracksEditView.f143191e.setVisibility(4);
            mvTracksEditView.f143190d.C0();
            u uVar = mvTracksEditView.callback;
            if (uVar != null) {
                long j16 = aVar2.f22830d;
                long j17 = aVar2.f22831e;
                eb3.h hVar = (eb3.h) uVar;
                m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "onSelectStarted: " + i16 + ", startTime=" + j16 + ", endTime=" + j17, null);
                Integer numValueOf = Integer.valueOf(i16);
                eb3.n nVar = hVar.f220102h;
                nVar.f220125q.put(numValueOf, new Range(Long.valueOf(j16), Long.valueOf(j17)));
                MvTracksEditView mvTracksEditView2 = nVar.f220115d;
                if (mvTracksEditView2 == null) {
                    kotlin.jvm.internal.o.o("tracksEditView");
                    throw null;
                }
                long j18 = mvTracksEditView2.getTracks().get(i16).f22836j;
                d74.c cVar = hVar.f220101g.f142371n;
                if (cVar != null) {
                    ((MultiMediaEffectVideoLayout) cVar).e(j18, (j17 - j16) + j18);
                }
                com.tencent.mm.plugin.music.player.base.l lVarA = ca3.t.g().a();
                LinkedList linkedList = nVar.f220119h;
                if (linkedList == null) {
                    kotlin.jvm.internal.o.o("trackList");
                    throw null;
                }
                lVarA.c((int) ((k72) linkedList.get(i16)).getLong(0));
                m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "enterSelectMode", null);
                ViewGroup viewGroup = nVar.f220116e;
                if (viewGroup == null) {
                    kotlin.jvm.internal.o.o("selectButtonsContainer");
                    throw null;
                }
                viewGroup.setVisibility(0);
                Button button = nVar.f220117f;
                if (button == null) {
                    kotlin.jvm.internal.o.o("completeButton");
                    throw null;
                }
                button.setVisibility(8);
            }
        }
        oVar.f288238f = new j(this.f288226g, aVar, oVar);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/widget/MvTracksAdapter$TrackViewHolder$bind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
