package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.cn;
import com.tencent.mm.plugin.finder.live.widget.gn;
import com.tencent.mm.plugin.finder.live.widget.ln;
import com.tencent.mm.plugin.finder.live.widget.mn;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class d2 extends j2 implements View.OnClickListener {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f109846w = 0;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.q7 f109847h;

    /* renamed from: i, reason: collision with root package name */
    public ja2.h0 f109848i;

    /* renamed from: m, reason: collision with root package name */
    public View f109849m;

    /* renamed from: n, reason: collision with root package name */
    public View f109850n;

    /* renamed from: o, reason: collision with root package name */
    public View f109851o;

    /* renamed from: p, reason: collision with root package name */
    public gn f109852p;

    /* renamed from: q, reason: collision with root package name */
    public cn f109853q;

    /* renamed from: r, reason: collision with root package name */
    public mn f109854r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f109855s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f109856t;

    /* renamed from: u, reason: collision with root package name */
    public String f109857u;

    /* renamed from: v, reason: collision with root package name */
    public a2 f109858v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(tb2.e liveData, Context context, com.tencent.mm.plugin.finder.live.plugin.q7 plugin) {
        super(liveData, context);
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f109847h = plugin;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void a(int i16) throws JSONException {
        boolean z16 = this.f110041f == i16;
        this.f110040e = z16;
        if (z16) {
            q();
        } else {
            p();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void b() {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void c(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void d(int i16) {
        m();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void e() throws Resources.NotFoundException {
        byte[] bArrCopyOf;
        byte[] bArrCopyOf2;
        if (!this.f109855s) {
            o(((zd2.v0) getLiveData().a(zd2.v0.class)).I4);
        }
        this.f110042g = true;
        StringBuilder sb6 = new StringBuilder("onBind anchorLinkMicUserList:");
        tb2.e liveData = getLiveData();
        sb6.append(liveData != null ? ((zd2.d4) liveData.a(zd2.d4.class)).f443698o : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveApplyLinkAnchorView", sb6.toString(), null);
        if (this.f110040e) {
            q();
        }
        if (!this.f109856t) {
            cn cnVar = this.f109853q;
            if (cnVar != null) {
                cnVar.a();
            }
            gn gnVar = this.f109852p;
            if (gnVar != null) {
                gnVar.j();
            }
            mn mnVar = this.f109854r;
            if (mnVar != null) {
                mnVar.a();
                qb2.dd ddVarK = qb2.nc.f334681a.k(mnVar.f112513d);
                if (ddVarK != null) {
                    ((qb2.e4) ddVarK).B(null, mnVar.f112523q, new ln(mnVar));
                    return;
                }
                return;
            }
            return;
        }
        ja2.h0 h0Var = this.f109848i;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorWidget", "onBind() called", null);
            h0Var.f278845m.clear();
            h0Var.f278852t = 0;
            h0Var.f278853u = false;
            h0Var.f278854v = true;
            h0Var.f278855w = true;
            ld2.v vVar = (ld2.v) ((oh5.n) h0Var.f278850r).getValue();
            byte[] bArr = h0Var.f278851s;
            synchronized (vVar) {
                if (bArr != null) {
                    try {
                        bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
                    } catch (Throwable th6) {
                        throw th6;
                    }
                } else {
                    bArrCopyOf = null;
                }
                vVar.f297812a = bArrCopyOf;
            }
            ld2.v vVar2 = (ld2.v) ((oh5.n) h0Var.f278850r).getValue();
            synchronized (vVar2) {
                int i16 = vVar2.f297813b;
                boolean z16 = i16 > 0 && vVar2.f297815d >= i16;
                long j16 = vVar2.f297814c;
                if (z16 || ((j16 > 0L ? 1 : (j16 == 0L ? 0 : -1)) > 0 && ((new Date().getTime() - vVar2.f297816e.getTime()) > (j16 * ((long) 1000)) ? 1 : ((new Date().getTime() - vVar2.f297816e.getTime()) == (j16 * ((long) 1000)) ? 0 : -1)) >= 0)) {
                    vVar2.f297812a = null;
                    vVar2.f297815d = 0;
                    vVar2.f297816e = new Date();
                }
                vVar2.f297815d++;
                byte[] bArr2 = vVar2.f297812a;
                if (bArr2 != null) {
                    bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
                    kotlin.jvm.internal.o.f(bArrCopyOf2, "copyOf(...)");
                } else {
                    bArrCopyOf2 = null;
                }
            }
            h0Var.f278851s = bArrCopyOf2;
            h0Var.k();
            LinkedList linkedList = new LinkedList();
            Iterator it = h0Var.f278843h.iterator();
            while (it.hasNext()) {
                String str = ((xd2.p) it.next()).E;
                if (!(str == null || str.length() == 0)) {
                    linkedList.add(str);
                }
            }
            qb2.nc ncVar = qb2.nc.f334681a;
            tb2.e eVar = h0Var.f278839d;
            qb2.dd ddVarK2 = ncVar.k(eVar);
            if (ddVarK2 != null) {
                long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                long j18 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
                String str2 = ((zd2.x0) eVar.a(zd2.x0.class)).f444321u;
                byte[] bArr3 = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
                ja2.f0 f0Var = new ja2.f0(h0Var);
                qb2.e4 e4Var = (qb2.e4) ddVarK2;
                com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "batchGetMicContact liveId:" + j17 + ", objectId:" + j18 + ", nonceId:" + str2 + ", scene:1", null);
                ma5.g gVarJ = new rb2.c0(j17, j18, str2, bArr3, 1, null, linkedList, null, f0Var).j();
                if (e4Var.J() != null && (e4Var.J() instanceof MMActivity)) {
                    Context contextJ = e4Var.J();
                    kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    gVarJ.m((MMActivity) contextJ);
                }
            }
            h0Var.l();
            int size = h0Var.f278843h.size();
            ha2.c cVar = h0Var.F;
            if (size > 0) {
                cVar.c(false);
            } else {
                cVar.c(true);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void f() throws JSONException {
        this.f110042g = false;
        p();
        n(null, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void g(boolean z16, int i16) {
    }

    public final String getAiAssistantId() {
        return this.f109857u;
    }

    public final a2 getOnAnchorApplyListListener() {
        return this.f109858v;
    }

    public final com.tencent.mm.plugin.finder.live.plugin.q7 getPlugin() {
        return this.f109847h;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void h(long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void j() {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void k(boolean z16, xd2.p pVar) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void l(tb2.e eVar) {
        ah0.v.V(new c2(this, eVar));
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void m() {
        View view;
        if (!this.f109855s || this.f109856t || (view = this.f109851o) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "showBattlePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "showBattlePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void n(String str, byte[] bArr) {
        if (!this.f109855s) {
            o(((zd2.v0) getLiveData().a(zd2.v0.class)).I4);
        }
        this.f109857u = str;
        if (this.f109856t) {
            ja2.h0 h0Var = this.f109848i;
            if (h0Var != null) {
                h0Var.f278856x = str;
                h0Var.f278857y = bArr;
                return;
            }
            return;
        }
        mn mnVar = this.f109854r;
        if (mnVar != null) {
            mnVar.f112522p = str;
            mnVar.f112523q = bArr;
        }
    }

    public final void o(boolean z16) {
        if (this.f109855s) {
            return;
        }
        this.f109855s = true;
        this.f109856t = z16;
        com.tencent.mm.plugin.finder.live.plugin.q7 q7Var = this.f109847h;
        if (z16) {
            View.inflate(getContext(), R.layout.f45004e53, this);
            tb2.e liveData = getLiveData();
            View viewFindViewById = findViewById(R.id.t0a);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f109848i = new ja2.h0(liveData, (ViewGroup) viewFindViewById, q7Var);
        } else {
            View.inflate(getContext(), R.layout.alz, this);
            this.f109849m = findViewById(R.id.ekz);
            this.f109850n = findViewById(R.id.ekx);
            this.f109851o = findViewById(R.id.ekh);
            View view = this.f109849m;
            if (view != null) {
                view.setOnClickListener(this);
            }
            View view2 = this.f109850n;
            if (view2 != null) {
                view2.setOnClickListener(this);
            }
            View view3 = this.f109850n;
            if (view3 != null) {
                s65.a1.h(view3, new b2());
            }
            tb2.e liveData2 = getLiveData();
            View viewFindViewById2 = findViewById(R.id.ek7);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            this.f109853q = new cn(liveData2, (ViewGroup) viewFindViewById2);
            tb2.e liveData3 = getLiveData();
            View viewFindViewById3 = findViewById(R.id.ek6);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            this.f109852p = new gn(liveData3, (ViewGroup) viewFindViewById3, q7Var);
            tb2.e liveData4 = getLiveData();
            View viewFindViewById4 = findViewById(R.id.f41104el4);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            this.f109854r = new mn(liveData4, (ViewGroup) viewFindViewById4);
        }
        if (this.f109856t) {
            ja2.h0 h0Var = this.f109848i;
            if (h0Var == null) {
                return;
            }
            h0Var.f278838J = this.f109858v;
            return;
        }
        gn gnVar = this.f109852p;
        if (gnVar != null) {
            gnVar.f111913p = this.f109858v;
        }
        cn cnVar = this.f109853q;
        if (cnVar != null) {
            cnVar.f111463q = this.f109858v;
        }
        mn mnVar = this.f109854r;
        if (mnVar == null) {
            return;
        }
        mnVar.f112526t = this.f109858v;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        a2 a2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ekz) {
            a2 a2Var2 = this.f109858v;
            if (a2Var2 != null) {
                ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var2).e();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ekx && (a2Var = this.f109858v) != null) {
            ((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkAnchorView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void p() throws JSONException {
        boolean z16 = this.f109856t;
        qa2.s sVar = qa2.s.f334078a;
        if (!z16) {
            mn mnVar = this.f109854r;
            if (mnVar != null) {
                HashSet hashSet = mnVar.f112524r;
                Iterator it = ph5.n0.L(ph5.n0.Q0(hashSet), 5).iterator();
                while (it.hasNext()) {
                    sVar.c(yc2.m2.I, mnVar.f112522p, null, (String[]) ((List) it.next()).toArray(new String[0]));
                }
                hashSet.clear();
                return;
            }
            return;
        }
        ja2.h0 h0Var = this.f109848i;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorWidget", "onClose() called", null);
            ha2.c cVar = h0Var.F;
            cVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorAutoPlayManager", "release manager", null);
            cVar.f260236b.U0(cVar.f260244j);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorAutoPlayManager", "stopAllPreviewView", null);
            cVar.e(cVar.f260238d, true);
            cVar.e(cVar.f260240f, true);
            cVar.f260243i = false;
            new Handler(Looper.getMainLooper()).removeCallbacksAndMessages(null);
            com.tencent.mm.app.k2 k2Var = h0Var.K;
            if (k2Var != null) {
                k2Var.dead();
            }
            HashSet hashSet2 = h0Var.f278858z;
            Iterator it5 = ph5.n0.L(ph5.n0.Q0(hashSet2), 5).iterator();
            while (it5.hasNext()) {
                sVar.c(yc2.m2.S, h0Var.f278856x, null, (String[]) ((List) it5.next()).toArray(new String[0]));
            }
            hashSet2.clear();
            HashSet hashSet3 = h0Var.A;
            Iterator it6 = ph5.n0.L(ph5.n0.Q0(hashSet3), 5).iterator();
            while (it6.hasNext()) {
                sVar.c(yc2.m2.T, h0Var.f278856x, null, (String[]) ((List) it6.next()).toArray(new String[0]));
            }
            hashSet3.clear();
            HashSet hashSet4 = h0Var.B;
            Iterator it7 = ph5.n0.L(ph5.n0.Q0(hashSet4), 5).iterator();
            while (it7.hasNext()) {
                sVar.c(yc2.m2.V, h0Var.f278856x, null, (String[]) ((List) it7.next()).toArray(new String[0]));
            }
            hashSet4.clear();
            h0Var.C = true;
        }
    }

    public final void q() {
        if (!this.f109856t) {
            mn mnVar = this.f109854r;
            if (mnVar != null) {
                mnVar.f112524r.clear();
                return;
            }
            return;
        }
        ja2.h0 h0Var = this.f109848i;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorWidget", "onOpen() called", null);
            h0Var.F.b();
            com.tencent.mm.app.k2 k2Var = h0Var.K;
            if (k2Var != null) {
                k2Var.alive();
            }
        }
    }

    public final void setAiAssistantId(String str) {
        this.f109857u = str;
    }

    public final void setOnAnchorApplyListListener(a2 a2Var) {
        this.f109858v = a2Var;
    }

    public final void setUseNewLayout(boolean z16) {
        this.f109856t = z16;
    }
}
