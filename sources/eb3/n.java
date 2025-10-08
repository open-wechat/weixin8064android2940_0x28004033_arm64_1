package eb3;

import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wq4.k72;

/* loaded from: classes10.dex */
public final class n extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public MvTracksEditView f220115d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f220116e;

    /* renamed from: f, reason: collision with root package name */
    public Button f220117f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f220118g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f220119h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f220120i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f220121m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f220122n;

    /* renamed from: o, reason: collision with root package name */
    public int f220123o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f220124p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f220125q;

    /* renamed from: r, reason: collision with root package name */
    public final ib3.i f220126r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f220120i = y0.i(y0.b(), r3.a(null, 1, null));
        this.f220123o = -1;
        this.f220125q = new HashMap();
        this.f220126r = new ib3.i(new m(activity));
    }

    public static final void B3(n nVar) {
        nVar.getClass();
        m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "exitSelectMode", null);
        ViewGroup viewGroup = nVar.f220116e;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("selectButtonsContainer");
            throw null;
        }
        viewGroup.setVisibility(8);
        Button button = nVar.f220117f;
        if (button == null) {
            kotlin.jvm.internal.o.o("completeButton");
            throw null;
        }
        button.setVisibility(0);
        MvTracksEditView mvTracksEditView = nVar.f220115d;
        if (mvTracksEditView == null) {
            kotlin.jvm.internal.o.o("tracksEditView");
            throw null;
        }
        m2.j("MicroMsg.MvTracksEditView", "stopSelecting: " + mvTracksEditView.getSelectedIndex(), null);
        int selectedIndex = mvTracksEditView.getSelectedIndex();
        kb3.o oVar = mvTracksEditView.f143193g;
        if (selectedIndex >= 0) {
            int selectedIndex2 = mvTracksEditView.getSelectedIndex();
            oVar.getClass();
            oVar.notifyItemChanged(selectedIndex2 + 1);
            mvTracksEditView.setSelectedIndex(-1);
        }
        oVar.f288238f = null;
        mvTracksEditView.f143191e.setVisibility(0);
        mvTracksEditView.f143206w.f288170r = true;
        mvTracksEditView.f143190d.C0();
        AppCompatActivity activity = nVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(h6.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d74.c cVar = ((h6) c1VarA).f142371n;
        if (cVar != null) {
            u64.r rVar = ((MultiMediaEffectVideoLayout) cVar).f164571f;
            m2.j(rVar.f370352g, "clearPlayRange", null);
            rVar.f370367v = -1L;
            rVar.f370368w = -1L;
        }
        nVar.f220125q.clear();
    }

    public final void C3(long j16) {
        LinkedList linkedList = this.f220119h;
        if (linkedList == null) {
            kotlin.jvm.internal.o.o("trackList");
            throw null;
        }
        ji5.k kVarL = ji5.p.l(0, linkedList.size() - 1);
        LinkedList linkedList2 = this.f220119h;
        if (linkedList2 == null) {
            kotlin.jvm.internal.o.o("trackList");
            throw null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add((k72) linkedList2.get(((ph5.x0) it).b()));
        }
        Iterator it5 = arrayList.iterator();
        long integer = 0;
        while (it5.hasNext()) {
            ((k72) it5.next()).set(0, Long.valueOf(integer));
            integer += r7.getInteger(1);
        }
        LinkedList linkedList3 = this.f220119h;
        if (linkedList3 == null) {
            kotlin.jvm.internal.o.o("trackList");
            throw null;
        }
        k72 k72Var = (k72) linkedList3.getLast();
        k72Var.set(0, Long.valueOf(integer));
        k72Var.set(1, Integer.valueOf((int) j16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ib3.i iVar = this.f220126r;
        iVar.getClass();
        m2.j("MicroMsg.ThumbCachedLoader", "release", null);
        Collection<ib3.a> collectionValues = iVar.f269210b.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (ib3.a aVar : collectionValues) {
            zk5.x0.a(aVar.f269188e, null, 1, null);
            l65.k kVar = aVar.f269184a;
            if (kVar != null) {
                kVar.destroy();
            }
            aVar.f269184a = null;
        }
        y0.e(iVar.f269211c, null, 1, null);
        y0.e(this.f220120i, null, 1, null);
    }
}
