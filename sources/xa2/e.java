package xa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveVisitorLinkConvertFactory;
import com.tencent.mm.plugin.finder.live.plugin.n7;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.d0;
import qa2.s;
import tw4.u7;
import xd2.p;
import zd2.d4;

/* loaded from: classes3.dex */
public abstract class e implements View.OnClickListener, da2.a {

    /* renamed from: d */
    public final Context f421840d;

    /* renamed from: e */
    public final tb2.e f421841e;

    /* renamed from: f */
    public final View f421842f;

    /* renamed from: g */
    public final n92.c f421843g;

    /* renamed from: h */
    public final n92.e f421844h;

    /* renamed from: i */
    public final n92.d f421845i;

    /* renamed from: m */
    public final String f421846m;

    /* renamed from: n */
    public final View f421847n;

    /* renamed from: o */
    public final TextView f421848o;

    /* renamed from: p */
    public final RecyclerView f421849p;

    /* renamed from: q */
    public final View f421850q;

    /* renamed from: r */
    public final ArrayList f421851r;

    /* renamed from: s */
    public final ArrayList f421852s;

    /* renamed from: t */
    public final oh5.g f421853t;

    /* renamed from: u */
    public final m92.j f421854u;

    public e(Context context, tb2.e liveData, View root, n92.c pluginAbility, n92.e micUserInterface, n92.d dVar) {
        o.g(context, "context");
        o.g(liveData, "liveData");
        o.g(root, "root");
        o.g(pluginAbility, "pluginAbility");
        o.g(micUserInterface, "micUserInterface");
        this.f421840d = context;
        this.f421841e = liveData;
        this.f421842f = root;
        this.f421843g = pluginAbility;
        this.f421844h = micUserInterface;
        this.f421845i = dVar;
        this.f421846m = l();
        View viewFindViewById = root.findViewById(R.id.fkj);
        this.f421847n = viewFindViewById;
        this.f421848o = (TextView) root.findViewById(R.id.quy);
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.qs7);
        this.f421849p = recyclerView;
        this.f421850q = root.findViewById(R.id.eku);
        ArrayList arrayList = new ArrayList();
        this.f421851r = arrayList;
        this.f421852s = new ArrayList();
        this.f421853t = oh5.h.a(new c(this));
        m92.j jVar = new m92.j(new FinderLiveVisitorLinkConvertFactory(liveData, new a(this)), arrayList);
        this.f421854u = jVar;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(jVar);
        viewFindViewById.setOnClickListener(this);
    }

    public x92.h j() {
        return new x92.h(this.f421840d, this.f421843g, new b(this));
    }

    public void k(String source) {
        ArrayList arrayList;
        o.g(source, "source");
        this.f421852s.clear();
        ArrayList arrayList2 = this.f421852s;
        List list = ((d4) this.f421841e.a(d4.class)).f443714w;
        o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!o.b(((p) obj).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new ga2.k((p) it.next()));
        }
        arrayList2.addAll(arrayList3);
        m2.j(this.f421846m, "fillApplyLinkUserList source: " + source + " applyRealSize: " + this.f421852s.size() + " audienceLinkMicUserList: " + ((d4) this.f421841e.a(d4.class)).f443714w, null);
        this.f421851r.clear();
        this.f421851r.addAll(this.f421852s);
    }

    public String l() {
        return "VisitorAcceptPanelWidget";
    }

    public void m() {
        this.f421843g.n();
    }

    public void n(int i16, p hungupUser) {
        o.g(hungupUser, "hungupUser");
        if (i16 == -1 || i16 >= this.f421854u.getItemCount()) {
            return;
        }
        hungupUser.y();
        ((d4) this.f421841e.a(d4.class)).z4(hungupUser);
        ((n7) this.f421844h).b(hungupUser);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0055 A[EDGE_INSN: B:173:0x0055->B:117:0x0055 BREAK  A[LOOP:0: B:102:0x002b->B:176:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[LOOP:0: B:102:0x002b->B:176:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ca A[EDGE_INSN: B:178:0x00ca->B:155:0x00ca BREAK  A[LOOP:1: B:140:0x00a0->B:181:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[LOOP:1: B:140:0x00a0->B:181:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(boolean r9, xd2.p r10) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xa2.e.o(boolean, xd2.p):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vh0.p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fkj) {
            v0 v0VarH = this.f421843g.h();
            boolean z16 = true;
            if ((v0VarH == null || (pVar = v0VarH.D) == null || !pVar.f381735i) ? false : true) {
                Context context = this.f421840d;
                u7.m(context, context.getResources().getString(R.string.mlm));
                z16 = false;
            }
            if (!z16) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                s.b(s.f334078a, yc2.m2.f434124y, null, null, 0, 0, 30, null);
                ((x92.h) ((n) this.f421853t).getValue()).C();
                m();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void p() throws Resources.NotFoundException {
        View view = this.f421850q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f421849p.setVisibility(0);
        this.f421848o.setText(this.f421840d.getResources().getString(R.string.lzc, Integer.valueOf(this.f421852s.size())));
    }

    public void q() throws Resources.NotFoundException {
        View view = this.f421850q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveBaseVisitorAcceptPanelWidget", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f421849p.setVisibility(8);
        this.f421848o.setText(this.f421840d.getResources().getString(R.string.m00));
    }

    public void r(String source) {
        o.g(source, "source");
        k(source);
        this.f421854u.notifyDataSetChanged();
        if (this.f421852s.size() > 0) {
            p();
        } else {
            q();
        }
    }
}
