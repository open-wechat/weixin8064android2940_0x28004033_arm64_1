package i74;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.TingAudioPushLogStruct;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.e1;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingAudioPushConfigLogic f268108d;

    /* renamed from: e */
    public final /* synthetic */ e1 f268109e;

    /* renamed from: f */
    public final /* synthetic */ c0 f268110f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TingAudioPushConfigLogic tingAudioPushConfigLogic, e1 e1Var, c0 c0Var) {
        super(0);
        this.f268108d = tingAudioPushConfigLogic;
        this.f268109e = e1Var;
        this.f268110f = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = TingAudioPushConfigLogic.N;
        TingAudioPushConfigLogic tingAudioPushConfigLogic = this.f268108d;
        tingAudioPushConfigLogic.getClass();
        StringBuilder sb6 = new StringBuilder("onClickPlay, contentType = ");
        e1 e1Var = this.f268109e;
        sb6.append(e1Var.f239469i);
        m2.j(tingAudioPushConfigLogic.f164643a, sb6.toString(), null);
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        Map mapJ = tingAudioPushConfigLogic.j(e1Var);
        ((HashMap) mapJ).put("view_id", "tyt_push_bubble_play");
        ((kq1.a) vVar).Qb("view_clk", null, mapJ, 5, false);
        int i17 = e1Var.f239469i;
        if (i17 == 1) {
            TingAudioPushLogStruct tingAudioPushLogStruct = new TingAudioPushLogStruct();
            tingAudioPushLogStruct.f58380d = tingAudioPushConfigLogic.f164655m;
            tingAudioPushLogStruct.k();
            tingAudioPushConfigLogic.g(e1Var, true);
        } else if (i17 == 2) {
            TingAudioPushLogStruct tingAudioPushLogStruct2 = new TingAudioPushLogStruct();
            tingAudioPushLogStruct2.f58380d = tingAudioPushConfigLogic.f164656n;
            tingAudioPushLogStruct2.k();
            tingAudioPushConfigLogic.h(e1Var, true);
        }
        this.f268110f.a(true);
        return f0.f319900a;
    }
}
