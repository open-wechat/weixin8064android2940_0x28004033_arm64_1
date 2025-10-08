package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x2 extends es2.b implements s53.z {

    /* renamed from: e, reason: collision with root package name */
    public es2.y f129495e;

    /* renamed from: f, reason: collision with root package name */
    public es2.y f129496f;

    /* renamed from: g, reason: collision with root package name */
    public es2.v f129497g;

    /* renamed from: h, reason: collision with root package name */
    public ls2.h f129498h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f129499i = false;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f129500m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f129501n;

    /* renamed from: o, reason: collision with root package name */
    public final e4 f129502o;

    /* renamed from: p, reason: collision with root package name */
    public final fs2.m f129503p;

    public x2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129500m = new FTS5SearchServiceNotifyLogic$1(this, b0Var);
        this.f129501n = new IListener<ActivateEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchServiceNotifyLogic$2
            {
                this.__eventId = -1435144905;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((ActivateEvent) iEvent).f51310g.f212526a;
                x2 x2Var = this.f129246d;
                if (z16) {
                    x2Var.f129502o.d();
                    return false;
                }
                x2Var.f129502o.c(30000L, 30000L);
                return false;
            }
        };
        this.f129502o = new e4(rg0.j1.e().a(), (d4) new l2(this), false);
        this.f129503p = new m2(this);
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        if (vs4.c.f385908d) {
            return;
        }
        boolean zEquals = "notifymessage".equals(d0Var.f351944a);
        String str = d0Var.f351944a;
        if (zEquals || "gh_3dfda90e39d6".equals(str)) {
            String str2 = d0Var.f351945b;
            boolean zEquals2 = str2.equals("insert");
            int i16 = 0;
            ArrayList arrayList = d0Var.f351946c;
            if (zEquals2) {
                ArrayList arrayList2 = new ArrayList();
                while (i16 < arrayList.size()) {
                    arrayList2.add((i8) arrayList.get(i16));
                    i16++;
                }
                if (arrayList2.size() > 0) {
                    ((com.tencent.mm.plugin.fts.t) this.f129495e).b(65576, new q2(this, arrayList2, str));
                    return;
                }
                return;
            }
            if (str2.equals("delete")) {
                if (arrayList == null || arrayList.isEmpty()) {
                    if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().V8(str) == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", "clear all record", null);
                        ((com.tencent.mm.plugin.fts.t) this.f129495e).b(65576, new o2(this, null));
                        return;
                    }
                    return;
                }
                while (i16 < arrayList.size()) {
                    i8 i8Var = (i8) arrayList.get(i16);
                    ((com.tencent.mm.plugin.fts.t) this.f129495e).b(65576, new p2(this, i8Var.getMsgId()));
                    i16++;
                }
            }
        }
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        fs2.c s2Var;
        switch (tVar.f233110b) {
            case 10:
                s2Var = new s2(this, tVar, false);
                break;
            case 11:
                s2Var = new s2(this, tVar, true);
                break;
            case 12:
                s2Var = new u2(this, tVar);
                break;
            default:
                s2Var = new t2(this, tVar);
                break;
        }
        ((com.tencent.mm.plugin.fts.t) this.f129496f).b(-65536, s2Var);
        return s2Var;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchServiceNotifyLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchServiceNotifyLogic", "Create Success!", null);
        this.f129498h = (ls2.h) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(wb.CTRL_INDEX);
        this.f129495e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129496f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        this.f129497g = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ma();
        this.f129501n.alive();
        this.f129500m.alive();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this, null);
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
        this.f129501n.dead();
        this.f129500m.dead();
        this.f129498h = null;
        this.f129495e = null;
        this.f129496f = null;
        this.f129502o.d();
        return true;
    }
}
