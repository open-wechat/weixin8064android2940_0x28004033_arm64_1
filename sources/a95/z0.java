package a95;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final /* synthetic */ class z0 extends kotlin.jvm.internal.m implements di5.l {
    public z0(Object obj) {
        super(1, obj, a1.class, "onEncodeQosParamUpdate", "onEncodeQosParamUpdate(Lcom/tencent/mm/voipmp/v2/render/raw/hw_codec/QoSParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d95.u p06 = (d95.u) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        a1 a1Var = (a1) this.receiver;
        a1Var.getClass();
        k kVar = (k) a1Var.f1812b;
        kVar.getClass();
        r rVar = kVar.f1877a;
        de4.t tVar = rVar.f1924c;
        if (tVar == de4.t.MP_ROOM_TYPE_MULTI_TALK || tVar == de4.t.MP_ROOM_TYPE_TRANS_MUTLTI) {
            m2.j("MicroMsg.VoIPMPRenderController", "current is in multitalk,not allow to switch preview", null);
        } else if ((p06.f209356j & 128) == 0) {
            m2.j("MicroMsg.VoIPMPRenderController", "0x80", null);
        } else {
            m2.j("MicroMsg.VoIPMPRenderController", "onEncodeParamsUpdate", null);
            b95.g0 g0Var = rVar.f1927f;
            if (g0Var != null) {
                kotlinx.coroutines.l.d(g0Var.f13579d, null, null, new b95.c0(g0Var, p06, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
