package ek2;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONObject;
import vi0.g0;
import wq4.jp1;
import xj2.k1;
import xj2.l2;
import zd2.d4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class t implements c0, qi0.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f221926d;

    /* renamed from: e, reason: collision with root package name */
    public final d0 f221927e;

    /* renamed from: f, reason: collision with root package name */
    public tb2.e f221928f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f221929g;

    /* renamed from: h, reason: collision with root package name */
    public final k f221930h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f221931i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f221932m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f221933n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f221934o;

    public t(Context context, d0 clickCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(clickCallback, "clickCallback");
        this.f221926d = context;
        this.f221927e = clickCallback;
        this.f221929g = oh5.h.a(new j(this));
        this.f221930h = new k(this);
        this.f221931i = oh5.h.a(new r(this));
        oh5.h.a(new q(this));
        this.f221932m = oh5.h.a(new m(this));
        this.f221933n = oh5.h.a(new o(this));
        this.f221934o = oh5.h.a(new s(this));
    }

    @Override // ek2.c0
    public void b(int i16) {
        m().setState(8);
    }

    public final qi0.n e() {
        return (qi0.n) ((oh5.n) this.f221929g).getValue();
    }

    @Override // qi0.a
    public qi0.b h() {
        return new i(this);
    }

    @Override // ek2.c0
    public void i(int i16) {
        m().setState(0);
    }

    @Override // ek2.c0
    public void j(int i16) {
        m().setState(4);
    }

    public final FinderLiveMiniView m() {
        return (FinderLiveMiniView) ((oh5.n) this.f221931i).getValue();
    }

    public void n() {
        List list;
        List list2;
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("refreshMiniWindow:");
        tb2.e eVar = this.f221928f;
        int size = 0;
        sb6.append((eVar == null || (jp1Var = ((x0) eVar.a(x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(",lastSourceType:");
        sb6.append(sd2.a0.A);
        sb6.append('!');
        m2.j("FinderLiveReplayMiniView", sb6.toString(), null);
        if (sd2.a0.A == 2) {
            tb2.e eVar2 = this.f221928f;
            if (eVar2 != null && (list2 = ((d4) eVar2.a(d4.class)).f443714w) != null) {
                size = list2.size();
            }
            if (size > 3) {
                StringBuilder sb7 = new StringBuilder("refreshMiniWindow error,AUDIENCE source type but audienceLinkMicUserList size:");
                tb2.e eVar3 = this.f221928f;
                sb7.append((eVar3 == null || (list = ((d4) eVar3.a(d4.class)).f443714w) == null) ? null : Integer.valueOf(list.size()));
                m2.e("FinderLiveReplayMiniView", sb7.toString(), null);
                return;
            }
        }
        FinderLiveMiniView finderLiveMiniViewM = m();
        tb2.e eVar4 = this.f221928f;
        if (finderLiveMiniViewM == null || eVar4 == null) {
            return;
        }
        FinderLiveMiniView.j(finderLiveMiniViewM, false, eVar4, sd2.a0.A, sd2.a0.C, sd2.a0.B, sd2.a0.D, null, 64, null);
    }

    public final void o() {
        e().h();
        k1.f424159r.a().s((l2) ((oh5.n) this.f221934o).getValue());
    }

    public final void p(tb2.e eVar) {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("set business:");
        sb6.append((eVar == null || (jp1Var = ((x0) eVar.a(x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        m2.j("FinderLiveReplayMiniView", sb6.toString(), null);
        this.f221928f = eVar;
    }

    public void q(int i16, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16) {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("updateMiniWindow:");
        tb2.e eVar = this.f221928f;
        sb6.append((eVar == null || (jp1Var = ((x0) eVar.a(x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(",sourceType:");
        sb6.append(i16);
        sb6.append('!');
        m2.j("FinderLiveReplayMiniView", sb6.toString(), null);
        sd2.a0.A = i16;
        sd2.a0.B = jSONObject2;
        sd2.a0.C = jSONObject;
        sd2.a0.D = jSONObject3;
        if (i16 == 3 && jSONObject2 == null) {
            return;
        }
        FinderLiveMiniView finderLiveMiniViewM = m();
        tb2.e eVar2 = this.f221928f;
        if (finderLiveMiniViewM == null || eVar2 == null) {
            return;
        }
        Point pointA = g0.f381988a.a(((v0) eVar2.a(v0.class)).f444162i2, ((v0) eVar2.a(v0.class)).f444167j2);
        qi0.c.f337183a.getClass();
        qi0.c.f337184b.a(pointA);
        FinderLiveMiniView.j(finderLiveMiniViewM, z16, eVar2, i16, jSONObject, jSONObject2, jSONObject3, null, 64, null);
    }
}
