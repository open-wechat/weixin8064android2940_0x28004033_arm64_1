package q92;

import android.graphics.PointF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import org.json.JSONException;
import pp2.f5;
import wq4.th1;
import y00.n0;
import y92.f2;
import y92.k2;
import yc2.f4;
import zd2.p2;
import zd2.x0;

/* loaded from: classes3.dex */
public final class l0 extends a {

    /* renamed from: c, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f333930c;

    /* renamed from: d, reason: collision with root package name */
    public View f333931d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f333932e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f333933f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f333934g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f333935h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f333936i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f333937j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f333938k;

    /* renamed from: l, reason: collision with root package name */
    public int f333939l;

    /* renamed from: m, reason: collision with root package name */
    public int f333940m;

    /* renamed from: n, reason: collision with root package name */
    public int f333941n;

    /* renamed from: o, reason: collision with root package name */
    public int f333942o;

    /* renamed from: p, reason: collision with root package name */
    public int f333943p;

    /* renamed from: q, reason: collision with root package name */
    public int f333944q;

    /* renamed from: r, reason: collision with root package name */
    public int f333945r;

    /* renamed from: s, reason: collision with root package name */
    public View f333946s;

    /* renamed from: t, reason: collision with root package name */
    public View f333947t;

    /* renamed from: u, reason: collision with root package name */
    public View f333948u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ka2.w plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f333932e = oh5.h.a(new k0(plugin));
        this.f333933f = oh5.h.a(new j0(plugin));
        this.f333934g = oh5.h.a(new i0(plugin));
        this.f333935h = oh5.h.a(new h0(plugin));
        this.f333936i = oh5.h.a(new f0(plugin));
        this.f333937j = oh5.h.a(new e0(plugin));
        this.f333938k = oh5.h.a(new g0(this));
        this.f333942o = -1;
        this.f333943p = -1;
        this.f333944q = -1;
        this.f333945r = -1;
        ah0.v.V(new d0(this, plugin));
    }

    public final f A() {
        return (f) ((oh5.n) this.f333937j).getValue();
    }

    public final void B() {
        View viewFindViewById;
        ka2.w wVar = this.f333874a;
        aj0.c cVar = wVar.f287993p;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        View viewFindViewById2 = k0Var != null ? k0Var.findViewById(R.id.qs9) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        n0 n0Var = (n0) bv4.n0.c(n0.class);
        aj0.c cVar2 = wVar.f287993p;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = cVar2 instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar2 : null;
        if (k0Var2 != null && (viewFindViewById = k0Var2.findViewById(R.id.fh8)) != null) {
            if (((f82.j0) n0Var).q9()) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore", "initVoiceRoom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        z(0);
    }

    @Override // q92.b
    public View a() {
        return this.f333931d;
    }

    @Override // q92.b
    public void b(boolean z16) {
        LinearLayout contentLayout;
        int i16 = 0;
        if (!(this.f333940m == 2 && this.f333941n == 8)) {
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
            if (liveVoiceRoomLayoutView != null) {
                int childCount = liveVoiceRoomLayoutView.getChildCount();
                while (i16 < childCount) {
                    View childAt = liveVoiceRoomLayoutView.getChildAt(i16);
                    za2.c cVar = childAt instanceof za2.c ? (za2.c) childAt : null;
                    if (cVar != null) {
                        cVar.T(z16);
                        return;
                    }
                    i16++;
                }
                return;
            }
            return;
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f333930c;
        if (liveVoiceRoomLayoutView2 != null && (contentLayout = liveVoiceRoomLayoutView2.getContentLayout()) != null) {
            int childCount2 = contentLayout.getChildCount();
            int i17 = 0;
            while (true) {
                if (i17 >= childCount2) {
                    break;
                }
                View childAt2 = contentLayout.getChildAt(i17);
                za2.c cVar2 = childAt2 instanceof za2.c ? (za2.c) childAt2 : null;
                if (cVar2 != null) {
                    cVar2.T(z16);
                    break;
                }
                i17++;
            }
        }
        b92.n0 n0VarF = A().f();
        if (n0VarF != null) {
            int childCount3 = n0VarF.getChildCount();
            while (i16 < childCount3) {
                View childAt3 = n0VarF.getChildAt(i16);
                f92.d dVar = childAt3 instanceof f92.d ? (f92.d) childAt3 : null;
                if (dVar != null) {
                    dVar.T(z16);
                }
                i16++;
            }
        }
    }

    @Override // q92.a
    public ViewGroup c() {
        return this.f333930c;
    }

    @Override // q92.b
    public void f(l92.a micCoverData) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(micCoverData, "micCoverData");
        f2 f2Var = (f2) ((oh5.n) this.f333932e).getValue();
        f2Var.getClass();
        qa2.s sVar = qa2.s.f334078a;
        f4 f4Var = f4.f433865f;
        xd2.p pVar = micCoverData.f296806a;
        if (pVar == null || (str = pVar.f422721c) == null) {
            str = "";
        }
        qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        f2Var.f433015d = micCoverData;
        tb2.e eVar = f2Var.f433013b;
        f2Var.f433016e = ((p2) eVar.a(p2.class)).G3(micCoverData.f296807b.f296835e);
        if (((x0) eVar.a(x0.class)).N3()) {
            f2Var.a();
            return;
        }
        i1 i1Var = f2Var.f433017f;
        i1Var.q(f2Var.f433012a.getResources().getString(R.string.lzj, Integer.valueOf(micCoverData.f296807b.f296835e)), 17, 0);
        i1Var.u();
    }

    @Override // q92.b
    public void g(String str) {
    }

    @Override // q92.b
    public void h() {
        B();
        ((b92.k0) ((oh5.n) A().f333906c).getValue()).g();
    }

    @Override // q92.b
    public void i(String userId, boolean z16) {
        kotlin.jvm.internal.o.g(userId, "userId");
    }

    @Override // q92.b
    public View j() {
        return this.f333947t;
    }

    @Override // q92.b
    public View k() {
        return this.f333930c;
    }

    @Override // q92.b
    public View m() {
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
        if (liveVoiceRoomLayoutView != null) {
            return liveVoiceRoomLayoutView.getBottomLinkSpace();
        }
        return null;
    }

    @Override // q92.b
    public void n(boolean z16, boolean z17) {
    }

    @Override // q92.b
    public ImageView o() {
        ImageView imageView;
        View view = this.f333931d;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.f42374qv3)) == null) {
            return null;
        }
        imageView.setTranslationY(is4.a.b(imageView.getContext(), 402) - (nk.b(a3.f181960a).y / 2.0f));
        return imageView;
    }

    @Override // q92.a, q92.b
    public void p(int i16, String str) {
        PointF pointF;
        View viewFindViewById;
        PointF pointF2;
        View viewFindViewById2;
        LinearLayout contentLayout;
        View childAt;
        m2.j(this.f333875b, "notifyKtvSendFlower fromUserIndex: " + i16, null);
        if (this.f333930c != null) {
            ka2.w wVar = this.f333874a;
            int iB = is4.a.b(wVar.f3734d.getContext(), 32);
            ImageView imageView = new ImageView(wVar.f3734d.getContext());
            imageView.setLayoutParams(new ViewGroup.LayoutParams(iB, iB));
            ((gj0.b) new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f))).c(imageView);
            f fVarA = A();
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
            fVarA.getClass();
            if (liveVoiceRoomLayoutView != null && (contentLayout = liveVoiceRoomLayoutView.getContentLayout()) != null && (childAt = contentLayout.getChildAt(i16)) != null) {
                childAt.getLocationOnScreen(new int[2]);
                pointF = new PointF(r0[0] + (childAt.getWidth() / 2.0f), r0[1]);
            } else if (liveVoiceRoomLayoutView == null || (viewFindViewById = liveVoiceRoomLayoutView.findViewById(R.id.qrn)) == null) {
                pointF = null;
            } else {
                viewFindViewById.getLocationOnScreen(new int[2]);
                pointF = new PointF(liveVoiceRoomLayoutView.getWidth(), r9[1] + is4.a.f(liveVoiceRoomLayoutView.getContext(), R.dimen.f36533yt));
            }
            f fVarA2 = A();
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f333930c;
            fVarA2.getClass();
            if (liveVoiceRoomLayoutView2 == null || (viewFindViewById2 = liveVoiceRoomLayoutView2.findViewById(R.id.qrn)) == null) {
                pointF2 = null;
            } else {
                viewFindViewById2.getLocationOnScreen(new int[2]);
                pointF2 = new PointF(r2[0] + viewFindViewById2.getWidth(), (r2[1] + (viewFindViewById2.getHeight() / 2.0f)) - (iB / 2.0f));
            }
            if (pointF == null || pointF2 == null) {
                return;
            }
            oh5.g gVar = this.f333938k;
            if (i16 != -1) {
                i82.g gVar2 = (i82.g) ((oh5.n) gVar).getValue();
                PathInterpolator pathInterpolator = i82.g.f268289b;
                gVar2.d(imageView, pointF, pointF2, 1650L);
            } else {
                i82.g gVar3 = (i82.g) ((oh5.n) gVar).getValue();
                gVar3.getClass();
                gVar3.b(imageView, pointF, new i82.e(imageView, pointF, gVar3, pointF2));
            }
        }
    }

    @Override // q92.b
    public void q() {
    }

    @Override // q92.b
    public View r() {
        View viewFindViewById;
        View view = this.f333931d;
        if (view == null || (viewFindViewById = view.findViewById(R.id.ewf)) == null) {
            return null;
        }
        viewFindViewById.setTranslationY(is4.a.b(viewFindViewById.getContext(), 402) - (nk.b(a3.f181960a).y / 2.0f));
        return viewFindViewById;
    }

    @Override // q92.b
    public void s(th1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
    }

    @Override // q92.b
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // q92.a, q92.b
    public void t(String str, boolean z16) {
        PointF pointF;
        PointF pointF2;
        View viewFindViewById;
        View viewFindViewById2;
        m2.j(this.f333875b, "showKtvSelfSendFlower", null);
        if (this.f333930c != null) {
            ka2.w wVar = this.f333874a;
            int iB = is4.a.b(wVar.f3734d.getContext(), 32);
            ImageView imageView = new ImageView(wVar.f3734d.getContext());
            imageView.setLayoutParams(new ViewGroup.LayoutParams(iB, iB));
            ((gj0.b) new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f))).c(imageView);
            f fVarA = A();
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
            fVarA.getClass();
            if (liveVoiceRoomLayoutView == null || (viewFindViewById2 = liveVoiceRoomLayoutView.findViewById(R.id.f41889tb2)) == null) {
                pointF = null;
            } else {
                viewFindViewById2.getLocationOnScreen(new int[2]);
                pointF = new PointF(r6[0] + (viewFindViewById2.getWidth() / 2), r6[1] + (viewFindViewById2.getHeight() / 2));
            }
            f fVarA2 = A();
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f333930c;
            fVarA2.getClass();
            if (liveVoiceRoomLayoutView2 == null || (viewFindViewById = liveVoiceRoomLayoutView2.findViewById(R.id.qrn)) == null) {
                pointF2 = null;
            } else {
                viewFindViewById.getLocationOnScreen(new int[2]);
                pointF2 = new PointF((r2[0] + (viewFindViewById.getWidth() / 2.0f)) - (iB / 2.0f), r2[1] + (viewFindViewById.getHeight() / 2.0f));
            }
            long j16 = z16 ? 500L : 1650L;
            if (pointF == null || pointF2 == null) {
                return;
            }
            ((i82.g) ((oh5.n) this.f333938k).getValue()).d(imageView, pointF, pointF2, j16);
        }
    }

    @Override // q92.a, q92.b
    public ArrayList u() {
        LinearLayout contentLayout;
        ArrayList arrayListU = super.u();
        if (this.f333940m == 2 && this.f333941n == 8) {
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
            if (liveVoiceRoomLayoutView != null && (contentLayout = liveVoiceRoomLayoutView.getContentLayout()) != null) {
                int childCount = contentLayout.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = contentLayout.getChildAt(i16);
                    if (childAt instanceof gb2.m) {
                        arrayListU.add(childAt);
                    }
                }
            }
            b92.n0 n0VarF = A().f();
            if (n0VarF != null) {
                int childCount2 = n0VarF.getChildCount();
                for (int i17 = 0; i17 < childCount2; i17++) {
                    View childAt2 = n0VarF.getChildAt(i17);
                    if (childAt2 instanceof gb2.m) {
                        arrayListU.add(childAt2);
                    }
                }
            }
        }
        return arrayListU;
    }

    @Override // q92.b
    public View v() {
        View view = this.f333931d;
        if (view != null) {
            return view.findViewById(R.id.r1o);
        }
        return null;
    }

    @Override // q92.b
    public void w(LinkedHashMap linkedHashMap, l92.b bVar) {
        int i16;
        LinkedList linkedList;
        this.f333939l = bVar != null ? bVar.f296812e : 0;
        this.f333940m = bVar != null ? bVar.f296813f : 0;
        this.f333941n = bVar != null ? bVar.f296814g : 0;
        StringBuilder sb6 = new StringBuilder("onMicUserChanged liveMode: ");
        sb6.append(this.f333940m);
        sb6.append(" liveSubMode: ");
        sb6.append(this.f333941n);
        sb6.append(" voiceMode: ");
        sb6.append(this.f333939l);
        sb6.append(" size: ");
        sb6.append((bVar == null || (linkedList = bVar.f296816i) == null) ? null : Integer.valueOf(linkedList.size()));
        m2.j(this.f333875b, sb6.toString(), null);
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f333930c;
        if (bVar != null && liveVoiceRoomLayoutView != null && ((i16 = this.f333939l) != 0 || this.f333940m != 0)) {
            int i17 = this.f333940m;
            int i18 = this.f333941n;
            r92.e eVar = i17 == 2 && i18 == 8 ? (r92.e) ((oh5.n) this.f333936i).getValue() : (i16 == 2 || i18 == 2) ? (r92.e) ((oh5.n) this.f333934g).getValue() : (r92.e) ((oh5.n) this.f333933f).getValue();
            LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = this.f333930c;
            if (liveVoiceRoomLayoutView2 != null) {
                liveVoiceRoomLayoutView2.setAdapter(eVar);
            }
            eVar.h(bVar.f296816i, bVar.f296810c);
            z(0);
        }
        if (bVar != null && this.f333945r == bVar.f296812e) {
            if ((bVar != null && this.f333944q == bVar.f296811d) && this.f333942o == this.f333940m && this.f333943p == this.f333941n) {
                return;
            }
        }
        this.f333944q = bVar != null ? bVar.f296811d : 0;
        this.f333945r = bVar != null ? bVar.f296812e : 0;
        this.f333942o = this.f333940m;
        this.f333943p = this.f333941n;
        ka2.w wVar = this.f333874a;
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView3 = this.f333930c;
        com.tencent.mm.plugin.finder.live.plugin.i.a1(wVar, liveVoiceRoomLayoutView3 != null ? liveVoiceRoomLayoutView3.getBottomLinkSpace() : null, this.f333875b, false, 4, null);
    }

    @Override // q92.b
    public void x(String userName) throws JSONException {
        LinkedList linkedList;
        Object obj;
        String str;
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
            k2 k2Var = (k2) ((oh5.n) this.f333935h).getValue();
            k2Var.getClass();
            k2Var.f433088d = aVar;
            k2Var.f433089e = ((p2) k2Var.f433086b.a(p2.class)).G3(aVar.f296807b.f296835e);
            i1 i1Var = k2Var.f433090f;
            i1Var.q(k2Var.f433085a.getResources().getString(R.string.lzk, Integer.valueOf(aVar.f296807b.f296835e)), 17, 0);
            i1Var.u();
            qa2.s sVar = qa2.s.f334078a;
            f4 f4Var = f4.f433865f;
            xd2.p pVar2 = aVar.f296806a;
            if (pVar2 == null || (str = pVar2.f422721c) == null) {
                str = "";
            }
            qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        }
    }

    @Override // q92.a
    public String y() {
        return "VoiceRoomCoverLogicCore: " + hashCode();
    }
}
