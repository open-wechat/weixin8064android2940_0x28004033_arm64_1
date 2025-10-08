package pa0;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingAddListenShowEducationView;
import gf5.fz;
import gf5.jw;
import urgen.ur_0025.UR_821B;
import vj.c8;
import vj.k9;
import vj.v9;

/* loaded from: classes2.dex */
public final class k1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ fz f325993a;

    /* renamed from: b */
    public final /* synthetic */ q1 f325994b;

    /* renamed from: c */
    public final /* synthetic */ Activity f325995c;

    /* renamed from: d */
    public final /* synthetic */ Fragment f325996d;

    /* renamed from: e */
    public final /* synthetic */ k74.b f325997e;

    /* renamed from: f */
    public final /* synthetic */ int f325998f;

    /* renamed from: g */
    public final /* synthetic */ int f325999g;

    /* renamed from: h */
    public final /* synthetic */ c8 f326000h;

    public k1(fz fzVar, q1 q1Var, Activity activity, Fragment fragment, k74.b bVar, int i16, int i17, c8 c8Var) {
        this.f325993a = fzVar;
        this.f325994b = q1Var;
        this.f325995c = activity;
        this.f325996d = fragment;
        this.f325997e = bVar;
        this.f325998f = i16;
        this.f325999g = i17;
        this.f326000h = c8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jw jwVar;
        v9 v9Var;
        byte[] bArr;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("addToPlayList callback listenType: ");
        fz fzVar = this.f325993a;
        sb6.append(fzVar.f240146e);
        sb6.append(", errType: ");
        sb6.append(fVar.f66520a);
        sb6.append(", errCode: ");
        sb6.append(fVar.f66521b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", sb6.toString(), null);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c8 c8Var = this.f326000h;
        if (i16 == 0 && fVar.f66521b == 0) {
            q1 q1Var = this.f325994b;
            q1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", "onAddToPlayListSuccess", null);
            ((m4) ((k9) bv4.n0.c(k9.class))).getClass();
            ah0.v.V(new l4("1022"));
            boolean z16 = false;
            if (!q1Var.ga()) {
                y84.a aVar = y84.a.f432916a;
                boolean zA = aVar.a("ting_add_listen_edu_shown", false);
                Activity activity = this.f325995c;
                if (!zA || v55.c1.f378898a.g(new RepairerConfigTingAddListenShowEducationView()) == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", "showEducationView", null);
                    aVar.g("ting_add_listen_edu_shown", true);
                    ah0.v.V(new m1(activity, fzVar));
                } else {
                    ah0.v.V(new p1(this.f325996d, activity));
                }
            }
            k74.b bVar = this.f325997e;
            bVar.getClass();
            try {
                com.tencent.mm.protobuf.f fVar2 = bVar.f66557f.f66621b.f66604a;
                v9Var = fVar2 instanceof v9 ? (v9) fVar2 : null;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingAddToPlayListCGI", th6, "getResponse exception", new Object[0]);
            }
            if (v9Var == null || (bArr = v9Var.f383318d) == null) {
                jwVar = null;
            } else {
                jwVar = new jw();
                jwVar.parseFrom(bArr);
            }
            int i17 = this.f325998f;
            if (i17 > 0) {
                if (jwVar != null) {
                    if ((jwVar.f241422g[2] ? jwVar.f241419d : "") != null && (!wk5.n0.K(r11))) {
                        z16 = true;
                    }
                }
                if (z16) {
                    StringBuilder sb7 = new StringBuilder("addToPlayList listenid:");
                    sb7.append(jwVar.f241422g[2] ? jwVar.f241419d : "");
                    sb7.append(", currentTimeMs:");
                    sb7.append(i17);
                    sb7.append(", durationMs:");
                    int i18 = this.f325999g;
                    sb7.append(i18);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingAddToPlayListFeatureService", sb7.toString(), null);
                    String str = jwVar.f241422g[2] ? jwVar.f241419d : "";
                    kotlin.jvm.internal.o.f(str, "getListenId(...)");
                    UR_821B.UR_0BBD(str, i17, i18);
                }
            }
            if (c8Var == null) {
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDoOperateTingAudio", "AddToPlayListCallback result:success", null);
        } else {
            if (c8Var == null) {
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDoOperateTingAudio", "AddToPlayListCallback result:success", null);
        }
        return f0Var;
    }
}
