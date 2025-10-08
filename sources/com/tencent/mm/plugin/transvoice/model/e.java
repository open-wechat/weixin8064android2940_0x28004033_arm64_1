package com.tencent.mm.plugin.transvoice.model;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputSwipeUp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.z2;
import gw0.f0;
import gw0.u;
import gw0.z;
import java.util.List;
import rg0.j1;
import wq4.nh3;
import wq4.oh3;

/* loaded from: classes7.dex */
public class e implements u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final String f165387t = z2.f184811a + "voice_temp.silk";

    /* renamed from: d, reason: collision with root package name */
    public final int f165388d;

    /* renamed from: e, reason: collision with root package name */
    public u f165389e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f165390f;

    /* renamed from: g, reason: collision with root package name */
    public String f165391g;

    /* renamed from: h, reason: collision with root package name */
    public String f165392h;

    /* renamed from: i, reason: collision with root package name */
    public gw0.a f165393i;

    /* renamed from: m, reason: collision with root package name */
    public f0 f165394m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f165395n;

    /* renamed from: o, reason: collision with root package name */
    public final int f165396o;

    /* renamed from: p, reason: collision with root package name */
    public final String f165397p;

    /* renamed from: q, reason: collision with root package name */
    public final z f165398q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f165399r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f165400s;

    public e(z zVar, int i16, u uVar) {
        this.f165390f = false;
        this.f165393i = null;
        this.f165395n = false;
        this.f165396o = 0;
        this.f165397p = "";
        this.f165399r = false;
        this.f165400s = false;
        this.f165398q = zVar;
        this.f165388d = i16;
        this.f165389e = uVar;
    }

    public static void a(e eVar, String str, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2) {
        eVar.getClass();
        nh3 nh3Var = new nh3();
        nh3Var.f405656d = gVar;
        nh3Var.f405657e = gVar2;
        l lVar = new l();
        lVar.f66577d = 19056;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getvoicetextsimplifyres";
        lVar.f66574a = nh3Var;
        lVar.f66575b = new oh3();
        o oVarA = lVar.a();
        i iVar = new i();
        iVar.k(oVarA);
        iVar.j().s(new c(eVar, str));
    }

    public void b(boolean z16, boolean z17) {
        m2.j("MicroMsg.SceneVoiceInputAddr2", "continuable: %s, cancel fromUI = %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        c(z16, z17);
    }

    public final void c(boolean z16, boolean z17) {
        m2.j("MicroMsg.SceneVoiceInputAddr2", "reset continuable = %s, sendLastScene = %s.", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16) {
            this.f165400s = true;
            return;
        }
        this.f165400s = false;
        if (this.f165395n) {
            f0 f0Var = this.f165394m;
            if (f0Var != null) {
                f0Var.f256498l = true;
                m2.j("MicroMsg.SceneVoiceInputAddr2", "reset call stop, sendLastScene: %s.", Boolean.valueOf(z17));
                if (z17) {
                    this.f165394m.b();
                }
            }
        } else {
            gw0.a aVar = this.f165393i;
            if (aVar instanceof gw0.g) {
                aVar.S();
            }
            if (this.f165393i instanceof gw0.g) {
                m2.j("MicroMsg.SceneVoiceInputAddr2", "reset call stop, sendLastScene: %s.", Boolean.valueOf(z17));
                if (z17) {
                    ((gw0.g) this.f165393i).T();
                }
                j1.d().s(235, this);
            }
        }
        this.f165394m = null;
        this.f165393i = null;
    }

    public void d() {
        m2.j("MicroMsg.SceneVoiceInputAddr2", "start trans, time: %s.", Long.valueOf(System.currentTimeMillis()));
        boolean z16 = qy1.d.g().c(new RepairerConfigVoiceInputSwipeUp()) == 1;
        this.f165395n = z16;
        if (!z16) {
            this.f165393i = new gw0.g(f165387t, this.f165398q, String.valueOf(0), this.f165388d, 10, true);
            j1.d().a(235, this);
            if (((gw0.g) this.f165393i).V() && j1.d().h(this.f165393i, 0)) {
                return;
            }
            x3.h(new d(this, 13, 131, -1));
            return;
        }
        f0 f0Var = new f0(null, this.f165389e, f165387t, this.f165398q, 20, this.f165396o);
        this.f165394m = f0Var;
        f0Var.f256504r = System.currentTimeMillis();
        String str = this.f165397p;
        if (d3.E4(str) || d3.h4(str)) {
            this.f165394m.f256506t = str;
        }
        if (this.f165394m.d()) {
            this.f165394m.f();
        } else {
            x3.h(new d(this, 13, 131, -1));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        u uVar;
        gw0.a aVar = (gw0.a) n1Var;
        String[] strArrO = aVar.O();
        aVar.P();
        List listQ = aVar.Q();
        System.currentTimeMillis();
        n1Var.hashCode();
        gw0.a aVar2 = this.f165393i;
        if (aVar2 != null) {
            aVar2.hashCode();
        }
        if (this.f165393i == null || n1Var.hashCode() != this.f165393i.hashCode() || (uVar = this.f165389e) == null) {
            return;
        }
        if (i17 != 0 || i16 != 0) {
            if (str != null && str.equalsIgnoreCase("SecurityCheckError")) {
                this.f165389e.f(13, 132, -1, -1L);
            } else if (str == null || !str.equalsIgnoreCase("ReadFileLengthError")) {
                this.f165389e.f(11, i16, i17, ((gw0.a) n1Var).N());
            } else {
                this.f165389e.f(13, 133, -1, -1L);
            }
            b(false, false);
            return;
        }
        uVar.a(strArrO, listQ);
        gw0.a aVar3 = (gw0.a) n1Var;
        this.f165390f = aVar3.R();
        this.f165391g = aVar3.K();
        this.f165392h = aVar3.L();
        m2.j("MicroMsg.SceneVoiceInputAddr2", "onSceneEnd onShowSimplify: %s, buttonText: %s cancelButtonText:%s.", Boolean.valueOf(this.f165390f), this.f165391g, this.f165392h);
        boolean z16 = n1Var instanceof gw0.g;
        if (z16) {
            ((gw0.g) n1Var).U();
        }
        if (z16) {
            gw0.g gVar = (gw0.g) n1Var;
            if (gVar.U()) {
                this.f165389e.e(gVar.f256515f);
                b(this.f165399r, false);
            }
        }
    }

    public e(z zVar, int i16, int i17, String str, u uVar) {
        this.f165390f = false;
        this.f165393i = null;
        this.f165395n = false;
        this.f165396o = 0;
        this.f165397p = "";
        this.f165399r = false;
        this.f165400s = false;
        this.f165398q = zVar;
        this.f165388d = i16;
        this.f165396o = i17;
        this.f165397p = str;
        this.f165389e = uVar;
    }
}
