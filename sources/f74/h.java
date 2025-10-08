package f74;

import android.content.Context;
import android.os.Bundle;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.bc0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.vc0;
import gf5.xc0;
import gf5.yc0;
import java.util.List;
import org.json.JSONObject;
import urgen.ur_0025.UR_1F2B;
import urgen.ur_0025.UR_8227;
import urgen.ur_2BA9.UR_882D;
import urgen.ur_2BA9.UR_C8FE;
import vj.e9;
import vj.i9;
import vj.ka;
import vj.q8;
import vj.r9;
import vj.u8;

/* loaded from: classes9.dex */
public final class h implements vj.n6 {

    /* renamed from: a */
    public final oh5.g f226710a = oh5.h.a(g.f226692d);

    @Override // vj.n6
    public e9 A() {
        return ((k8) B()).sa();
    }

    public final i9 B() {
        return (i9) ((oh5.n) this.f226710a).getValue();
    }

    @Override // vj.n6
    public int a() {
        return ((k8) B()).ma();
    }

    @Override // vj.n6
    public float b() {
        ((k8) B()).getClass();
        return ((b94.k2) o74.r.f317237d.j0()).b();
    }

    @Override // vj.n6
    public ka c() {
        return ((k8) B()).Ba();
    }

    @Override // vj.n6
    public void d(float f16) {
        ((k8) B()).Rb(f16);
    }

    @Override // vj.n6
    public boolean e(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return ((k8) B()).hb(id6);
    }

    @Override // vj.n6
    public String f(int i16) {
        return ((k8) B()).Fa(i16);
    }

    @Override // vj.n6
    public do5.v g() {
        if (!((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ba()) {
            b94.v1 v1Var = b94.w1.f13530d;
            return (do5.v) UR_8227.UR_9E77();
        }
        b94.u1 u1VarA = b94.w1.f13530d.a();
        if (u1VarA != null) {
            do5.g gVarG0 = ((b94.w1) u1VarA).g0(bc0.TingMusic);
            if (gVarG0 != null) {
                return (do5.v) UR_882D.UR_375A(((do5.i) gVarG0).getCppPointer());
            }
        }
        return null;
    }

    @Override // vj.n6
    public int getDuration() {
        return ((k8) B()).fa();
    }

    @Override // vj.n6
    public r9 getType() {
        return r9.f383293d;
    }

    @Override // vj.n6
    public do5.j h() {
        int i16 = b94.t4.f13512d;
        return (b94.r4) UR_1F2B.UR_1332();
    }

    @Override // vj.n6
    public kb0 i() {
        return ((k8) B()).Hb();
    }

    @Override // vj.n6
    public boolean isAvailable() {
        return ((k8) B()).Pa();
    }

    @Override // vj.n6
    public int j() {
        return ((k8) B()).da();
    }

    @Override // vj.n6
    public void k(String taskId, kb0 item, x74.e ext) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ext, "ext");
        ((k8) B()).ob(taskId, item, ext);
    }

    @Override // vj.n6
    public void l(String listenId, x74.e ext) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(ext, "ext");
        ((k8) B()).vb(listenId, ext);
    }

    @Override // vj.n6
    public boolean m(r9 r9Var, String str, fz fzVar, String str2) {
        return true;
    }

    @Override // vj.n6
    public void n(boolean z16) {
        ((j4) ((u8) bv4.n0.c(u8.class))).ga(z16);
    }

    @Override // vj.n6
    public boolean next() {
        ((k8) B()).getClass();
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 == null) {
            return false;
        }
        UR_C8FE.UR_D25D(((do5.n) baseObjectDefH0).getCppPointer());
        return true;
    }

    @Override // vj.n6
    public void o(Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 enterScene, vj.a aVar, Boolean bool, di5.a aVar2) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        ((u7) ((k8) B()).Ka()).A(context, z16, kb0Var, eVar, jxVar, bundle, enterScene, aVar2);
    }

    @Override // vj.n6
    public void p(boolean z16) {
        ((j4) ((u8) bv4.n0.c(u8.class))).fa(z16);
    }

    @Override // vj.n6
    public boolean pause() {
        ((k8) B()).lb();
        return true;
    }

    @Override // vj.n6
    public boolean q(String str) {
        return ((k8) B()).Ta(str);
    }

    @Override // vj.n6
    public void r(boolean z16) {
        ((k8) B()).getClass();
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 != null) {
            UR_C8FE.UR_51AB(((do5.n) baseObjectDefH0).getCppPointer(), z16, true);
        }
    }

    @Override // vj.n6
    public boolean resume() {
        return ((k8) B()).Mb();
    }

    @Override // vj.n6
    public void s(jx categoryItem) {
        b94.z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        kotlin.jvm.internal.o.g(categoryItem, "categoryItem");
        ((k8) B()).getClass();
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        yc0 yc0VarG0 = (baseObjectDefH0 == null || (z1VarV1 = ((b94.k2) baseObjectDefH0).v1()) == null || (baseObjectDefG0 = ((b94.a2) z1VarV1).g0()) == null) ? null : ((do5.c) baseObjectDefG0).g0();
        if (yc0VarG0 == null || !kotlin.jvm.internal.o.b(yc0VarG0.b().b().c(), categoryItem.c()) || categoryItem.c().length() <= 0 || baseObjectDefH0 == null) {
            return;
        }
        UR_C8FE.UR_1B62(((do5.n) baseObjectDefH0).getCppPointer());
    }

    @Override // vj.n6
    public boolean seekTo(long j16) {
        return ((k8) B()).Qb(j16);
    }

    @Override // vj.n6
    public boolean stop() {
        return ((k8) B()).Zb();
    }

    @Override // vj.n6
    public void t(int i16) {
        ((k8) B()).getClass();
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 != null) {
            UR_C8FE.UR_E81E(((do5.n) baseObjectDefH0).getCppPointer(), i16, true);
        }
    }

    @Override // vj.n6
    public boolean u() {
        return ((k8) B()).Sa();
    }

    @Override // vj.n6
    public void v(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e ext) {
        kotlin.jvm.internal.o.g(ext, "ext");
        ((k8) B()).sb(kb0Var, list, jxVar, nb0Var, ext);
    }

    @Override // vj.n6
    public JSONObject w(kb0 playingItem, float f16) {
        kotlin.jvm.internal.o.g(playingItem, "playingItem");
        return ((k8) B()).Ca(playingItem, f16);
    }

    @Override // vj.n6
    public Context x() {
        return ((k8) B()).Ma();
    }

    @Override // vj.n6
    public xc0 y() {
        return ((k8) B()).Jb();
    }

    @Override // vj.n6
    public boolean z() {
        ((k8) B()).getClass();
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 == null) {
            return false;
        }
        ((do5.n) baseObjectDefH0).G0();
        return true;
    }
}
