package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.topstory.ui.home.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import wq4.ox6;
import wq4.x96;

/* loaded from: classes9.dex */
public class j extends ti4.a {

    /* renamed from: e */
    public final HashMap f165228e;

    /* renamed from: f */
    public final HashMap f165229f;

    /* renamed from: g */
    public final HashMap f165230g;

    /* renamed from: h */
    public byte[] f165231h;

    /* renamed from: i */
    public final u0 f165232i;

    /* renamed from: m */
    public final u0 f165233m;

    /* renamed from: n */
    public final u0 f165234n;

    public j() {
        super(null);
        this.f165228e = new HashMap();
        this.f165229f = new HashMap();
        this.f165230g = new HashMap();
        this.f165232i = new d(this);
        this.f165233m = new e(this);
        this.f165234n = new f(this);
    }

    public final void b(x96 x96Var, String str, boolean z16) throws JSONException {
        HashMap map = this.f165230g;
        if (!((Boolean) map.get(Integer.valueOf(x96Var.f414141s))).booleanValue()) {
            HashMap map2 = this.f165229f;
            if (z16) {
                map2.remove(Integer.valueOf(x96Var.f414141s));
                return;
            }
            i iVar = new i(this, null);
            iVar.f165225c = x96Var;
            iVar.f165223a = kc.c();
            iVar.f165224b = str;
            map2.put(Integer.valueOf(x96Var.f414141s), iVar);
            return;
        }
        ti4.o oVar = this.f364784d;
        if (((com.tencent.mm.plugin.topstory.ui.home.a) oVar) != null) {
            com.tencent.mm.plugin.topstory.ui.home.j jVar = (com.tencent.mm.plugin.topstory.ui.home.j) ((com.tencent.mm.plugin.topstory.ui.home.a) oVar);
            Iterator it = ((ArrayList) jVar.H).iterator();
            while (it.hasNext()) {
                c1 c1Var = (c1) it.next();
                if (c1Var.f164962c != null) {
                    c1Var.f164963d = 0;
                    m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "invalid cache when onSearchDataReady", null);
                }
            }
            jVar.Y = true;
            jVar.f165011m.u(str);
        }
        map.remove(Integer.valueOf(x96Var.f414141s));
    }

    public String c(x96 x96Var) {
        int i16 = x96Var.f414141s;
        HashMap map = this.f165229f;
        i iVar = (i) map.get(Integer.valueOf(i16));
        if (iVar == null) {
            return null;
        }
        m2.j("MicroMsg.TopStory.TopStoryWebData", "loadDataFromCache,channelId = " + i16, null);
        String str = (iVar.f165225c.f414130e.equals(x96Var.f414130e) && iVar.f165225c.f414136n.equals(x96Var.f414136n) && kc.c() - iVar.f165223a <= 60000) ? iVar.f165224b : null;
        map.remove(Integer.valueOf(i16));
        if (x8.K0(str)) {
            m2.j("MicroMsg.TopStory.TopStoryWebData", "load data from cache fail", null);
        } else {
            m2.j("MicroMsg.TopStory.TopStoryWebData", "load data from cache success %d", Integer.valueOf(str.length()));
        }
        return str;
    }

    public void d(x96 x96Var, boolean z16, boolean z17, int i16) {
        boolean zR = o94.u.r();
        int i17 = x96Var.f414141s;
        if (h94.b0.n(i17) && zR) {
            return;
        }
        m2.j("MicroMsg.TopStory.TopStoryWebData", "loadDataFromServer, preTabChannelId = %s\uff0chomeContext channelId = %s, hashcode = %s, needCallback = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(hashCode()), Boolean.valueOf(z16));
        HashMap map = this.f165228e;
        k94.b bVar = (k94.b) map.get(Integer.valueOf(i17));
        HashMap map2 = this.f165230g;
        if (!z17 && bVar != null && x96Var.f414130e.equals(bVar.f287843f.f414130e)) {
            map2.put(Integer.valueOf(i17), Boolean.valueOf(z16));
            m2.j("MicroMsg.TopStory.TopStoryWebData", "Wait current net scene", null);
            h94.d0.f(x96Var, "WaitCurrentNetScene", kc.c());
        } else {
            k94.b bVar2 = new k94.b(x96Var, i16);
            j1.d().a(1943, this);
            j1.d().g(bVar2);
            map.put(Integer.valueOf(i17), bVar2);
            map2.put(Integer.valueOf(i17), Boolean.valueOf(z16));
            m2.j("MicroMsg.TopStory.TopStoryWebData", "Start new net scene", null);
        }
    }

    public void e() {
        ((t0) t0.f344539d).h(new h(this, null), "TopStory.LoadHtmlDataFromSdcardTask");
    }

    @Override // ti4.a, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (this.f165228e.values() == null || !this.f165228e.values().contains(n1Var)) {
            return;
        }
        k94.b bVar = (k94.b) n1Var;
        this.f165228e.remove(Integer.valueOf(bVar.f287843f.f414141s));
        if (this.f165228e.isEmpty()) {
            j1.d().s(1943, this);
            m2.j("MicroMsg.TopStory.TopStoryWebData", "cacheCgi.isEmpty() = " + this.f165228e.isEmpty(), null);
        }
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.TopStory.TopStoryWebData", "netscene topstory error", null);
            x96 x96Var = bVar.f287843f;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ret", -1);
            } catch (JSONException unused) {
            }
            b(x96Var, jSONObject.toString(), true);
            return;
        }
        ox6 ox6Var = (ox6) bVar.f287842e.f66621b.f66604a;
        String str2 = ox6Var.f406877f;
        x96 x96Var2 = bVar.f287843f;
        if (x96Var2 != null && h94.b0.l(x96Var2.f414141s)) {
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().J(ox6Var.f406880i);
            m2.j("MicroMsg.TopStory.TopStoryWebData", "try to clear haokan red dot", null);
        }
        x96 x96Var3 = bVar.f287843f;
        if (x96Var3 != null && h94.b0.m(x96Var3.f414141s)) {
            m2.j("MicroMsg.TopStory.TopStoryWebData", "clear home red dot", null);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().l();
            g94.p pVarAa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
            xa0.c0 c0Var = pVarAa.f236892e;
            if (c0Var != null) {
                ((com.tencent.mm.plugin.topstory.ui.home.l0) c0Var).d(pVarAa.x());
            }
        }
        x96 x96Var4 = bVar.f287843f;
        if (x96Var4 != null && h94.b0.n(x96Var4.f414141s)) {
            m2.j("MicroMsg.TopStory.TopStoryWebData", "clear home red dot", null);
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().m();
            g94.p pVarAa2 = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
            xa0.c0 c0Var2 = pVarAa2.f236892e;
            if (c0Var2 != null) {
                ((com.tencent.mm.plugin.topstory.ui.home.l0) c0Var2).e(pVarAa2.x());
            }
        }
        b(bVar.f287843f, str2, false);
        com.tencent.mm.protobuf.f fVar = bVar.f287842e.f66621b.f66604a;
        if (((ox6) fVar).f406879h == null || ((ox6) fVar).f406879h.f394534h != 1) {
            return;
        }
        ((t0) t0.f344539d).g(new g(this, ox6Var, str2));
    }
}
