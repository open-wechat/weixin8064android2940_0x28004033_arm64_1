package ub4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import rg0.j1;
import wq4.vp;
import wq4.xp;

/* loaded from: classes7.dex */
public final class b implements com.tencent.mm.modelbase.u0 {

    /* renamed from: v, reason: collision with root package name */
    public static long f371873v;

    /* renamed from: d, reason: collision with root package name */
    public di5.r f371874d;

    /* renamed from: e, reason: collision with root package name */
    public h1 f371875e;

    /* renamed from: f, reason: collision with root package name */
    public fo.c f371876f;

    /* renamed from: h, reason: collision with root package name */
    public ByteBuffer f371878h;

    /* renamed from: m, reason: collision with root package name */
    public int f371880m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f371881n;

    /* renamed from: p, reason: collision with root package name */
    public boolean f371883p;

    /* renamed from: q, reason: collision with root package name */
    public int f371884q;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f371888u;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f371877g = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public String f371879i = "";

    /* renamed from: o, reason: collision with root package name */
    public boolean f371882o = true;

    /* renamed from: r, reason: collision with root package name */
    public int f371885r = 2;

    /* renamed from: s, reason: collision with root package name */
    public int f371886s = 44100;

    /* renamed from: t, reason: collision with root package name */
    public int f371887t = 1;

    public b() {
        j1.n().f345592b.a(3835, this);
    }

    public final void a(int i16, com.tencent.mm.protobuf.g gVar, int i17, int i18) {
        int i19 = this.f371880m;
        h1 h1Var = this.f371875e;
        h1 h1Var2 = new h1(i16, gVar, i17, i18, i19, h1Var != null ? h1Var.f371930f : null);
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append("]do voiceTransLate vid:");
        com.tencent.mm.protobuf.g gVar2 = h1Var2.f371930f;
        sb6.append(gVar2 != null ? gVar2.h(rv.f32703b) : null);
        sb6.append(" seq:");
        sb6.append(i17);
        sb6.append(" size:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
        sb6.append(" offset:");
        sb6.append(i18);
        m2.j("MicroMsg.EditCaptionDataManager", sb6.toString(), null);
        String str = this.f371879i;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        h1Var2.f371934m = str;
        this.f371875e = h1Var2;
        j1.n().f345592b.g(this.f371875e);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.ui.plugin.caption.NetSceneGetVideoCaption");
        h1 h1Var = (h1) n1Var;
        if (!kotlin.jvm.internal.o.b(h1Var.f371934m, this.f371879i) || this.f371888u) {
            return;
        }
        m2.j("MicroMsg.EditCaptionDataManager", "[" + hashCode() + "]onSceneEnd errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        int i18 = h1Var.f371928d;
        if (i16 != 0 || i17 != 0) {
            if (h1Var.f371933i) {
                this.f371884q = -1;
                this.f371883p = false;
                di5.r rVar = this.f371874d;
                if (rVar != null) {
                    rVar.E(Integer.valueOf(i18), this.f371879i, -1, null);
                }
                this.f371882o = true;
                return;
            }
            return;
        }
        this.f371877g = h1Var.f371932h;
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append("]scene seq:");
        sb6.append(h1Var.f371929e);
        sb6.append(" isLastRequest:");
        sb6.append(h1Var.f371933i);
        sb6.append(" progress:");
        com.tencent.mm.protobuf.f fVar = h1Var.f371931g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CCVoiceTransResponse");
        sb6.append(((xp) fVar).f414535e);
        m2.j("MicroMsg.EditCaptionDataManager", sb6.toString(), null);
        Iterator it = this.f371877g.iterator();
        int i19 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i26 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            vp vpVar = (vp) next;
            m2.j("MicroMsg.EditCaptionDataManager", "[" + hashCode() + "]result" + i19 + ": start:" + vpVar.f412713e + " end:" + vpVar.f412714f + " text:" + vpVar.f412712d.h(rv.f32703b), null);
            if (h1Var.f371933i) {
                com.tencent.mm.protobuf.f fVar2 = h1Var.f371931g.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CCVoiceTransResponse");
                if (((xp) fVar2).f414535e >= 100) {
                    long j16 = f371873v + 1;
                    f371873v = j16;
                    vpVar.f412716h = j16;
                }
            }
            i19 = i26;
        }
        m2.j("MicroMsg.EditCaptionDataManager", "\n", null);
        if (h1Var.f371933i) {
            com.tencent.mm.protobuf.f fVar3 = h1Var.f371931g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CCVoiceTransResponse");
            if (((xp) fVar3).f414535e >= 100) {
                this.f371883p = false;
                di5.r rVar2 = this.f371874d;
                if (rVar2 != null) {
                    rVar2.E(Integer.valueOf(i18), this.f371879i, Integer.valueOf(this.f371877g.isEmpty() ^ true ? 0 : -2), this.f371877g);
                    return;
                }
                return;
            }
            di5.r rVar3 = this.f371874d;
            if (rVar3 != null) {
                rVar3.E(Integer.valueOf(i18), this.f371879i, 0, this.f371877g);
            }
            m2.j("MicroMsg.EditCaptionDataManager", "[" + hashCode() + "]repeat query voice data", null);
            h1 h1Var2 = this.f371875e;
            kotlin.jvm.internal.o.d(h1Var2);
            a(i18, null, h1Var2.f371929e, 0);
        }
    }
}
