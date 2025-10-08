package q92;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wk5.n0;
import wq4.th1;
import y92.r1;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class b0 extends a {

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f333878c;

    /* renamed from: d, reason: collision with root package name */
    public final View f333879d;

    /* renamed from: e, reason: collision with root package name */
    public final View f333880e;

    /* renamed from: f, reason: collision with root package name */
    public final View f333881f;

    /* renamed from: g, reason: collision with root package name */
    public final RatioLayout f333882g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f333883h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f333884i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f333885j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f333886k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f333887l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f333888m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f333889n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f333890o;

    /* renamed from: p, reason: collision with root package name */
    public final oa2.j f333891p;

    /* renamed from: q, reason: collision with root package name */
    public final LivePreviewView f333892q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f333893r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f333894s;

    /* renamed from: v, reason: collision with root package name */
    public boolean f333895v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ka2.w plugin, ViewGroup viewGroup) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f333878c = viewGroup;
        View viewFindViewById = plugin.f3734d.findViewById(R.id.qrp);
        this.f333879d = viewFindViewById;
        this.f333880e = viewFindViewById.findViewById(R.id.pod);
        this.f333881f = viewFindViewById.findViewById(R.id.qro);
        RatioLayout ratioLayout = (RatioLayout) viewFindViewById.findViewById(R.id.f_s);
        this.f333882g = ratioLayout;
        oh5.g gVarA = oh5.h.a(new r(this, plugin));
        this.f333883h = gVarA;
        this.f333884i = oh5.h.a(new n(this, plugin));
        this.f333885j = oh5.h.a(new o(this, plugin));
        this.f333886k = oh5.h.a(new p(this, plugin));
        this.f333887l = oh5.h.a(new q(this, plugin));
        this.f333888m = oh5.h.a(new z(this, plugin));
        this.f333889n = oh5.h.a(new a0(this, plugin));
        this.f333890o = oh5.h.a(new y(this, plugin));
        oa2.j jVar = new oa2.j();
        this.f333891p = jVar;
        this.f333894s = oh5.h.a(new s(plugin));
        aj0.c cVar = plugin.f287993p;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        this.f333892q = k0Var != null ? (LivePreviewView) k0Var.findViewById(R.id.icy) : null;
        ratioLayout.setAdapter((oa2.g) ((oh5.n) gVarA).getValue());
        ratioLayout.setLayoutManager(new com.tencent.mm.view.ratio.a());
        ratioLayout.setItemDecoration(jVar);
        ratioLayout.setErrorPixel(3);
    }

    public final oa2.b A() {
        oa2.b bVar;
        l92.c cVar = (l92.c) ((d4) this.f333874a.P0(d4.class)).B.getValue();
        switch (cVar != null ? cVar.f296819c : 0) {
            case 1:
                bVar = (oa2.c) ((oh5.n) this.f333885j).getValue();
                break;
            case 2:
                bVar = (oa2.f) ((oh5.n) this.f333887l).getValue();
                break;
            case 3:
                bVar = (oa2.e) ((oh5.n) this.f333886k).getValue();
                break;
            case 4:
                bVar = (oa2.l) ((oh5.n) this.f333888m).getValue();
                break;
            case 5:
                bVar = (oa2.m) ((oh5.n) this.f333889n).getValue();
                break;
            case 6:
                bVar = (oa2.k) ((oh5.n) this.f333890o).getValue();
                break;
            case 7:
                bVar = (oa2.d) ((oh5.n) this.f333884i).getValue();
                break;
            default:
                bVar = (oa2.g) ((oh5.n) this.f333883h).getValue();
                break;
        }
        bVar.f317507h = this.f333893r;
        this.f333882g.setAdapter(bVar);
        return bVar;
    }

    public final View B() {
        RatioLayout ratioLayout = this.f333882g;
        int childCount = ratioLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = ratioLayout.getChildAt(i16);
            if (childAt != null && (childAt instanceof db2.a)) {
                return ((db2.a) childAt).getClickView();
            }
        }
        return null;
    }

    @Override // q92.b
    public View a() {
        return this.f333879d;
    }

    @Override // q92.b
    public void b(boolean z16) {
        oa2.c cVar = (oa2.c) ((oh5.n) this.f333885j).getValue();
        if (cVar.f13006a != null) {
            int childCount = cVar.d().getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = cVar.d().getChildAt(i16);
                cb2.f fVar = childAt instanceof cb2.f ? (cb2.f) childAt : null;
                if (fVar != null) {
                    if (fVar.f21745x.f379821j.getVisibility() == 8 || kotlin.jvm.internal.o.b(fVar.f21746y, Boolean.valueOf(z16))) {
                        return;
                    }
                    ah0.v.V(new cb2.e(fVar, z16));
                    return;
                }
            }
        }
    }

    @Override // q92.a
    public ViewGroup c() {
        return this.f333882g;
    }

    @Override // q92.b
    public void f(l92.a micCoverData) {
        kotlin.jvm.internal.o.g(micCoverData, "micCoverData");
        ((r1) ((oh5.n) this.f333894s).getValue()).a(micCoverData);
    }

    public final void g(l92.c cVar) {
        Object next;
        l92.c cVar2 = cVar == null ? (l92.c) ((d4) this.f333874a.P0(d4.class)).B.getValue() : cVar;
        String str = this.f333875b;
        if (cVar2 == null) {
            m2.j(str, "updateMicCoverData micCoverDataChangeEvent is null, set view gone", null);
            z(8);
            return;
        }
        LinkedList linkedList = cVar2.f296817a;
        int size = linkedList.size();
        int i16 = size > 1 ? 0 : 8;
        m2.j(str, "updateMicCoverData size:" + size + " targetViewState:" + i16 + " micMode:" + cVar2.f296819c + " isAudioMode:" + this.f333893r + " isShareMode:" + this.f333895v, null);
        z(i16);
        ViewGroup viewGroup = this.f333878c;
        TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.fa_) : null;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.fag) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/NormalLiveCoverLogicCore", "resetMicHeaderLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/core/NormalLiveCoverLogicCore", "resetMicHeaderLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        oa2.b bVarA = A();
        Rect viewRect = cVar2.f296818b;
        kotlin.jvm.internal.o.g(viewRect, "viewRect");
        m2.j(bVarA.l(), "updateData data: " + linkedList, null);
        int size2 = linkedList.size();
        HashMap map = bVarA.f317504e;
        LinkedList linkedList2 = bVarA.f317505f;
        if (size2 <= 1) {
            linkedList2.clear();
            m2.j(bVarA.l(), "updateData clear cache", null);
            map.clear();
            bVarA.d().removeAllViews();
            return;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((l92.a) it.next()).b());
        }
        Iterator it5 = map.entrySet().iterator();
        m2.j("FinderLiveMicBaseRatioAdapter", "checkRemoveCacheView before: " + map.size(), null);
        while (it5.hasNext()) {
            Object key = ((Map.Entry) it5.next()).getKey();
            kotlin.jvm.internal.o.f(key, "<get-key>(...)");
            List listB0 = n0.b0((String) key, new String[]{"@"}, false, 0, 6, null);
            String str2 = listB0.isEmpty() ^ true ? (String) listB0.get(0) : "";
            String str3 = str2 != null ? str2 : "";
            Iterator it6 = arrayList2.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it6.next();
                    if (kotlin.jvm.internal.o.b((String) next, str3)) {
                        break;
                    }
                }
            }
            if (next == null) {
                it5.remove();
            }
        }
        m2.j("FinderLiveMicBaseRatioAdapter", "checkRemoveCacheView after: " + map.size(), null);
        bVarA.f317506g = viewRect;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        bVarA.f();
    }

    @Override // q92.b
    public void h() {
        q();
        g((l92.c) null);
    }

    @Override // q92.b
    public void i(String userId, boolean z16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        ah0.v.V(new t(this, userId, z16));
    }

    @Override // q92.b
    public View j() {
        View view = this.f333880e;
        if (view != null) {
            return view.findViewById(R.id.qxr);
        }
        return null;
    }

    @Override // q92.b
    public View k() {
        return this.f333881f;
    }

    @Override // q92.b
    public View l() {
        return this.f333880e;
    }

    @Override // q92.b
    public void n(boolean z16, boolean z17) {
        this.f333893r = z16;
        this.f333895v = z17;
    }

    @Override // q92.b
    public ImageView o() {
        View view = this.f333881f;
        if (view != null) {
            return (ImageView) view.findViewById(R.id.f42374qv3);
        }
        return null;
    }

    @Override // q92.b
    public void q() {
        ka2.w wVar = this.f333874a;
        ((d4) wVar.P0(d4.class)).B.observe(wVar, new v(this));
    }

    @Override // q92.b
    public View r() {
        View view = this.f333881f;
        if (view != null) {
            return (ViewGroup) view.findViewById(R.id.ewf);
        }
        return null;
    }

    @Override // q92.b
    public void s(th1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        ah0.v.V(new w(this, contact));
    }

    @Override // q92.b
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (m.f333949a[status.ordinal()] == 1) {
            this.f333893r = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            this.f333895v = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", false) : false;
        }
        oa2.b bVarA = A();
        if (oa2.a.f317500a[status.ordinal()] == 1) {
            bVarA.f317507h = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            if (bundle != null) {
                bundle.getBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", false);
            }
            if (!(bVarA.f13006a != null)) {
                m2.j("FinderLiveMicBaseRatioAdapter", "notifyAnchorModeSwitch layout isInitialized = false", null);
                return;
            }
            int childCount = bVarA.d().getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                if (bVarA.d().getChildAt(i16) instanceof cb2.f) {
                    View childAt = bVarA.d().getChildAt(i16);
                    kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.widget.focus.FinderLiveMicFocusAnchorCoverWidget");
                    ((cb2.f) childAt).V(bVarA.f317507h);
                }
            }
        }
    }

    @Override // q92.b
    public View v() {
        View view = this.f333881f;
        if (view != null) {
            return view.findViewById(R.id.qxs);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x063e  */
    @Override // q92.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(java.util.LinkedHashMap r23, l92.b r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q92.b0.w(java.util.LinkedHashMap, l92.b):void");
    }

    @Override // q92.b
    public void x(String userName) {
        LinkedList linkedList;
        Object obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        l92.b bVar = ((p2) this.f333874a.P0(p2.class)).f443988r;
        if (bVar == null || (linkedList = bVar.f296816i) == null) {
            return;
        }
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                xd2.p pVar = ((l92.a) next).f296806a;
                if (kotlin.jvm.internal.o.b(pVar != null ? pVar.f422721c : null, userName)) {
                    obj = next;
                    break;
                }
            }
        }
        l92.a aVar = (l92.a) obj;
        if (aVar != null) {
            ((r1) ((oh5.n) this.f333894s).getValue()).a(aVar);
        }
    }

    @Override // q92.a
    public String y() {
        return "NormalLiveCoverLogicCore";
    }

    @Override // q92.b
    public void g(String str) {
        ah0.v.V(new x(this, str));
    }
}
