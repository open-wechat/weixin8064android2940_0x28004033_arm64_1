package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import wq4.al2;
import wq4.kg1;

/* loaded from: classes3.dex */
public final class dc extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106357p;

    /* renamed from: q, reason: collision with root package name */
    public final MMActivity f106358q;

    /* renamed from: r, reason: collision with root package name */
    public c65.c f106359r;

    /* renamed from: s, reason: collision with root package name */
    public String f106360s;

    /* renamed from: t, reason: collision with root package name */
    public final zd2.e0 f106361t;

    /* renamed from: u, reason: collision with root package name */
    public long f106362u;

    /* renamed from: v, reason: collision with root package name */
    public ConcurrentHashMap f106363v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.lifecycle.k0 f106364w;

    /* JADX WARN: Illegal instructions before constructor call */
    public dc(ViewGroup root, aj0.c statusMonitor, MMActivity activity, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 8) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(activity, "activity");
        super(root, statusMonitor, al2Var);
        this.f106357p = statusMonitor;
        this.f106358q = activity;
        this.f106359r = new c65.c();
        this.f106360s = "";
        this.f106361t = (zd2.e0) P0(zd2.e0.class);
        this.f106363v = new ConcurrentHashMap();
        this.f106364w = new yb(this);
        if (activity.getIntent().getLongExtra("KEY_ENTER_LIVE_PARAM_BOX_GROUP_TO_LIVEID", 0L) == ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "hit targetId, consume fromGroupId", null);
            String stringExtra = activity.getIntent().getStringExtra("KEY_ENTER_LIVE_PARAM_BOX_GROUP_ID");
            this.f106360s = stringExtra != null ? stringExtra : "";
            activity.getIntent().removeExtra("KEY_ENTER_LIVE_PARAM_BOX_GROUP_ID");
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            com.tencent.mm.plugin.finder.assist.p0 p0Var = com.tencent.mm.plugin.finder.assist.p0.f96971a;
            kotlin.jvm.internal.o.g(S0(), "<this>");
            boolean z16 = ((Number) ((o32.g) ((oh5.n) x52.c2.f420119p).getValue()).p()).intValue() == 1;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxCommon", "local enable:" + z16, null);
            if (z16) {
                boolean zA = p0Var.a(S0());
                if (zA) {
                    long j16 = ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
                    this.f106362u = j16;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxPlugin", "startBox ".concat(ah0.v.t(j16)), null);
                    ld2.u.n(this, null, null, new zb(this, bundle, null), 3, null);
                }
                ld2.u.n(this, null, null, new bc(this, zA, null), 3, null);
                return;
            }
            return;
        }
        if (iOrdinal != 34) {
            return;
        }
        int i16 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_BOX_MSG_TYPE") : 0;
        String string2 = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_BOX_MSG_CONTENT") : null;
        String str = string2 == null ? "" : string2;
        HashMap map = new HashMap();
        int i17 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_TYPE", 0) : 0;
        if (i17 != 0) {
            map.put("recommend_comment_type", String.valueOf(i17));
            map.put("recommend_comment_update", bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_RECOMMEND_COMMENT_UPDATE", false) : false ? "1" : "0");
        }
        yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
        Integer numValueOf = Integer.valueOf(i16);
        kg1 kg1Var = (kg1) ((zd2.e0) P0(zd2.e0.class)).f443734m.getValue();
        String str2 = (kg1Var == null || (string = kg1Var.getString(1)) == null) ? "" : string;
        p0Var2.getClass();
        p0Var2.Ia(str, "", "", numValueOf, true, str2, map);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        this.f106359r.dead();
        this.f106363v = new ConcurrentHashMap();
        this.f106360s = "";
        super.O0();
        this.f106362u = 0L;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        this.f106359r = new c65.c();
        super.y0();
    }
}
