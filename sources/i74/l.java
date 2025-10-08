package i74;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.TingAudioPushLogStruct;
import com.tencent.mm.plugin.appbrand.jsapi.pay.j0;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.repairer.config.ting.audiopush.RepairerConfigTingAudioPushPlayDirectly;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.a7;
import f74.k8;
import f74.u7;
import gf5.a20;
import gf5.e1;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.u2;
import gf5.vc0;
import iw1.e0;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;
import vj.h9;
import vj.i9;
import vj.la;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingAudioPushConfigLogic f268111d;

    /* renamed from: e */
    public final /* synthetic */ e1 f268112e;

    /* renamed from: f */
    public final /* synthetic */ c0 f268113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TingAudioPushConfigLogic tingAudioPushConfigLogic, e1 e1Var, c0 c0Var) {
        super(0);
        this.f268111d = tingAudioPushConfigLogic;
        this.f268112e = e1Var;
        this.f268113f = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = TingAudioPushConfigLogic.N;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268111d;
        tingAudioPushConfigLogic.getClass();
        StringBuilder sb6 = new StringBuilder("onClickView, contentType = ");
        e1 e1Var = this.f268112e;
        sb6.append(e1Var.f239469i);
        String string = sb6.toString();
        String str = tingAudioPushConfigLogic.f164643a;
        m2.j(str, string, null);
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        Map mapJ = tingAudioPushConfigLogic.j(e1Var);
        ((HashMap) mapJ).put("view_id", "tyt_push_bubble");
        ((kq1.a) vVar).Qb("view_clk", null, mapJ, 5, false);
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingAudioPushPlayDirectly()) == 1;
        int i17 = e1Var.f239469i;
        if (i17 == 1) {
            TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
            tingAudioPushLogStruct.f58380d = tingAudioPushConfigLogic.f164657o;
            tingAudioPushLogStruct.k();
            if (z16) {
                tingAudioPushConfigLogic.g(e1Var, false);
            }
            boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.c0.clicfg_ting_audio_push_view_jump_square, 0) == 1;
            m2.j(str, "onClickView, squareEnter = " + z17, null);
            boolean[] zArr = e1Var.f239471n;
            if (z17) {
                a20 a20Var = new a20();
                a20Var.f238113u = e1Var.v();
                boolean[] zArr2 = a20Var.N;
                zArr2[15] = true;
                a20Var.f238103h = zArr[3] ? e1Var.f239466f : com.tencent.mm.protobuf.g.f181695b;
                zArr2[5] = true;
                nb0 nb0Var = new nb0();
                nb0Var.f242724h = a20Var;
                boolean[] zArr3 = nb0Var.D;
                zArr3[5] = true;
                StringBuilder sb7 = new StringBuilder("onEnterSquareWithRecommendInfo, listSourceContext ");
                sb7.append((zArr3[5] ? nb0Var.f242724h : new a20()).b());
                sb7.append(", ");
                a20 a20Var2 = zArr3[5] ? nb0Var.f242724h : new a20();
                u2 u2Var = a20Var2.N[19] ? a20Var2.f238117y : new u2();
                sb7.append(u2Var.f244840g[2] ? u2Var.f244838e : "");
                m2.j(str, sb7.toString(), null);
                ((u7) ((k8) ((i9) n0.c(i9.class))).Ka()).B(vc0.TingScene_PushBubbleScene, false, nb0Var, "3008");
            } else {
                m2.j(str, "onEnterSquare, id:" + e1Var.b().c(), null);
                vc0 vc0Var = vc0.TingScene_PushBubbleScene;
                a20 a20Var3 = new a20();
                a20Var3.f238113u = e1Var.v();
                boolean[] zArr4 = a20Var3.N;
                zArr4[15] = true;
                a20Var3.f238103h = zArr[3] ? e1Var.f239466f : com.tencent.mm.protobuf.g.f181695b;
                zArr4[5] = true;
                nb0 nb0Var2 = new nb0();
                nb0Var2.f242724h = a20Var3;
                nb0Var2.D[5] = true;
                x74.e eVar = new x74.e(null, 0, 2101, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                eVar.f421307m = Boolean.TRUE;
                eVar.f421311q = true;
                h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
                Context applicationContext = a3.f181960a.getApplicationContext();
                kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
                jx jxVarB = e1Var.b();
                kotlin.jvm.internal.o.f(jxVarB, "getCategoryItem(...)");
                h9.c(h9VarKa, applicationContext, jxVarB, null, la.f383175d, vc0Var, eVar, null, null, "3008", nb0Var2, false, j0.CTRL_INDEX, null);
            }
        } else if (i17 == 2) {
            TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
            tingAudioPushLogStruct2.f58380d = tingAudioPushConfigLogic.f164658p;
            tingAudioPushLogStruct2.k();
            if (z16) {
                tingAudioPushConfigLogic.h(e1Var, false);
            }
            m2.j(str, "onEnterSquare, id:" + e1Var.c().getListenId(), null);
            kb0 kb0Var = new kb0();
            kb0Var.j(e1Var.c());
            kb0Var.g(e1Var.c().getListenId());
            x74.e eVar2 = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
            vc0 vc0Var2 = vc0.TingScene_UnDefined;
            eVar2.f421297c = 2101;
            h9 h9VarKa2 = ((k8) ((i9) n0.c(i9.class))).Ka();
            Object value = ((oh5.n) tingAudioPushConfigLogic.f164662t).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            u7 u7Var = (u7) h9VarKa2;
            kotlinx.coroutines.l.d(u7Var, null, null, new a7(u7Var, (Context) value, false, kb0Var, eVar2, null, null), 3, null);
        }
        this.f268113f.a(true);
        return f0.f319900a;
    }
}
