package ja2;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.app.k2;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveMicAnchorConvertFactory;
import com.tencent.mm.plugin.finder.live.plugin.e7;
import com.tencent.mm.plugin.finder.live.plugin.i7;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.view.a2;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import qb2.dd;
import qb2.e4;
import qb2.nc;
import tw4.u7;
import wq4.th1;
import yc2.h1;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class h0 implements da2.a {
    public final HashSet A;
    public final HashSet B;
    public boolean C;
    public final Map D;
    public final RecyclerView E;
    public final ha2.c F;
    public final oh5.g G;
    public final oh5.g H;
    public final c0 I;

    /* renamed from: J, reason: collision with root package name */
    public a2 f278838J;
    public final k2 K;

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f278839d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f278840e;

    /* renamed from: f, reason: collision with root package name */
    public final q7 f278841f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f278842g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f278843h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f278844i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f278845m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f278846n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f278847o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f278848p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f278849q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f278850r;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f278851s;

    /* renamed from: t, reason: collision with root package name */
    public int f278852t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f278853u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f278854v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f278855w;

    /* renamed from: x, reason: collision with root package name */
    public String f278856x;

    /* renamed from: y, reason: collision with root package name */
    public byte[] f278857y;

    /* renamed from: z, reason: collision with root package name */
    public final HashSet f278858z;

    public h0(tb2.e liveData, ViewGroup root, q7 plugin) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f278839d = liveData;
        this.f278840e = root;
        this.f278841f = plugin;
        ArrayList arrayList = new ArrayList();
        this.f278842g = arrayList;
        this.f278843h = new ArrayList();
        this.f278844i = new ArrayList();
        this.f278845m = new ArrayList();
        this.f278846n = new ArrayList();
        this.f278847o = new ArrayList();
        this.f278848p = new ArrayList();
        this.f278850r = oh5.h.a(new g0(this));
        this.f278854v = true;
        this.f278858z = new HashSet();
        this.A = new HashSet();
        this.B = new HashSet();
        this.C = true;
        this.D = new LinkedHashMap();
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.t16);
        this.E = recyclerView;
        this.G = oh5.h.a(new y(this));
        this.H = oh5.h.a(new x(this));
        this.I = new c0(this);
        float dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36490c9);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        recyclerView.setAdapter(new p(new FinderLiveMicAnchorConvertFactory(liveData, this), arrayList));
        recyclerView.N(new q(dimensionPixelSize));
        recyclerView.O(new r(this));
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.f(recyclerView, "recyclerView");
        this.F = new ha2.c(context, recyclerView, arrayList);
        this.K = new u(this);
    }

    @Override // da2.a
    public void a() {
        this.f278849q = !this.f278849q;
        l();
    }

    @Override // da2.a
    public void b() throws JSONException {
        qa2.s.f334078a.a(h1.f433923f);
        q7 q7Var = this.f278841f;
        q7Var.f3734d.setBackground(null);
        q7Var.D1();
        ((ba2.v) ((oh5.n) this.G).getValue()).G(((p2) this.f278839d.a(p2.class)).f443986p, true);
    }

    @Override // da2.a
    public void c() throws JSONException {
        a2 a2Var = this.f278838J;
        if (a2Var != null) {
            ((i7) a2Var).e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    @Override // da2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r48, wq4.th1 r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja2.h0.d(int, wq4.th1):void");
    }

    @Override // da2.a
    public void e(int i16, xd2.p micUser) throws JSONException {
        List list;
        ArrayList arrayList;
        List list2;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(micUser, "micUser");
        if (micUser.f422730l == 7) {
            Context context = a3.f181960a;
            u7.makeText(context, context.getResources().getString(R.string.dm6), 0).show();
            return;
        }
        Object obj = null;
        if (!((p2) this.f278839d.a(p2.class)).A3(true, micUser)) {
            StringBuilder sb6 = new StringBuilder("acceptAnchor invalid position: ");
            sb6.append(i16);
            sb6.append(" nick: ");
            th1 th1Var = micUser.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
            return;
        }
        qa2.s.d(qa2.s.f334078a, yc2.m2.U, this.f278856x, micUser.f422721c, null, 8, null);
        tb2.e eVar = this.f278839d;
        if (eVar != null && (list2 = ((d4) eVar.a(d4.class)).f443698o) != null) {
            synchronized (list2) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, micUser.f422719a)) {
                        obj = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) obj;
            if (pVar != null) {
                pVar.f422730l = 6;
            }
        }
        tb2.e eVar2 = this.f278839d;
        if (eVar2 != null && (list = ((d4) eVar2.a(d4.class)).f443698o) != null) {
            synchronized (list) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    xd2.p pVar2 = (xd2.p) obj2;
                    if (!kotlin.jvm.internal.o.b(pVar2.f422719a, micUser.f422719a) && pVar2.f422726h && pVar2.f422730l == 0) {
                        arrayList.add(obj2);
                    }
                }
            }
            synchronized (arrayList) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((xd2.p) it5.next()).f422730l = 7;
                }
            }
        }
        l();
        a2 a2Var = this.f278838J;
        if (a2Var != null) {
            ((i7) a2Var).b(micUser);
        }
    }

    @Override // da2.a
    public void f() throws JSONException {
        qa2.s.b(qa2.s.f334078a, yc2.m2.C, null, null, 0, 0, 30, null);
        a2 a2Var = this.f278838J;
        if (a2Var != null) {
            ((i7) a2Var).a();
        }
    }

    @Override // da2.a
    public void g() throws JSONException {
        qa2.s.d(qa2.s.f334078a, yc2.m2.Y, this.f278856x, null, null, 12, null);
        long j16 = ((d4) this.f278839d.a(d4.class)).T.f405540i;
        oh5.g gVar = this.H;
        ((c) ((oh5.n) gVar).getValue()).f278823i = this.f278856x;
        c cVar = (c) ((oh5.n) gVar).getValue();
        int i16 = (int) j16;
        cVar.getClass();
        m2.j("FinderLiveAnchorMicSettingsPanelWidget", "Opening panel with setting: " + i16, null);
        cVar.f278826o = i16;
        cVar.w(i16);
        cVar.u();
        ((e7) this.f278841f.F).n();
    }

    @Override // da2.a
    public void h(int i16, th1 th1Var) {
        List list;
        Object username;
        FinderContact finderContact;
        tb2.e eVar = this.f278839d;
        if (eVar != null && (list = ((d4) eVar.a(d4.class)).f443699p) != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    username = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((xd2.p) next).f422721c;
                    if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                        username = finderContact.getUsername();
                    }
                    if (kotlin.jvm.internal.o.b(str, username)) {
                        username = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) username;
            if (pVar != null) {
                pVar.f422730l = 6;
            }
        }
        l();
        a2 a2Var = this.f278838J;
        if (a2Var != null) {
            ((i7) a2Var).d(th1Var);
        }
    }

    @Override // da2.a
    public void i() throws JSONException {
        a2 a2Var = this.f278838J;
        if (a2Var != null) {
            ((i7) a2Var).f();
        }
    }

    public final ArrayList j() {
        Object next;
        FinderContact finderContact;
        Object next2;
        FinderContact finderContact2;
        FinderContact finderContact3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.f278845m);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            xd2.p pVar = (xd2.p) next3;
            List list = ((d4) this.f278839d.a(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next4 = it5.next();
                    String str = ((xd2.p) next4).f422721c;
                    th1 th1Var = pVar.f422736r;
                    if (kotlin.jvm.internal.o.b(str, (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact3.getUsername())) {
                        obj = next4;
                        break;
                    }
                }
            }
            if (obj == null) {
                arrayList3.add(next3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            xd2.p pVar2 = (xd2.p) obj2;
            List list2 = ((d4) this.f278839d.a(d4.class)).f443708t;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserTempList>(...)");
            synchronized (list2) {
                Iterator it6 = list2.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it6.next();
                    String str2 = ((xd2.p) next2).f422721c;
                    th1 th1Var2 = pVar2.f422736r;
                    if (kotlin.jvm.internal.o.b(str2, (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername())) {
                        break;
                    }
                }
            }
            if (next2 == null) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            xd2.p pVar3 = (xd2.p) obj3;
            List list3 = ((d4) this.f278839d.a(d4.class)).f443698o;
            kotlin.jvm.internal.o.f(list3, "<get-linkMicUserList>(...)");
            synchronized (list3) {
                Iterator it7 = list3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    String str3 = ((xd2.p) next).f422721c;
                    th1 th1Var3 = pVar3.f422736r;
                    if (kotlin.jvm.internal.o.b(str3, (th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getUsername())) {
                        break;
                    }
                }
            }
            if (next == null) {
                arrayList5.add(obj3);
            }
        }
        arrayList.addAll(arrayList5);
        return arrayList;
    }

    public final void k() {
        if (!this.f278854v || this.f278853u) {
            m2.j("FinderLiveMicAnchorWidget", "loadRecommInfo() skipped - isRecommendMoreData=" + this.f278854v + ", isRecommendLoading=" + this.f278853u, null);
            return;
        }
        byte[] bArr = this.f278845m.size() == 0 ? this.f278857y : null;
        this.f278853u = true;
        dd ddVarK = nc.f334681a.k(this.f278839d);
        if (ddVarK != null) {
            ((e4) ddVarK).B(this.f278851s, bArr, new b0(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0507 A[EDGE_INSN: B:320:0x0507->B:243:0x0507 BREAK  A[LOOP:12: B:230:0x04db->B:322:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[LOOP:12: B:230:0x04db->B:322:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja2.h0.l():void");
    }
}
