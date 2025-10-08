package u75;

/* loaded from: classes13.dex */
public final /* synthetic */ class b4 extends kotlin.jvm.internal.m implements di5.l {
    public b4(Object obj) {
        super(1, obj, c4.class, "onEncodeQosParamUpdate", "onEncodeQosParamUpdate(Lcom/tencent/mm/voipmp/hw_codec/QoSParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a85.v p06 = (a85.v) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        c4 c4Var = (c4) this.receiver;
        c4Var.getClass();
        t4 t4Var = (t4) c4Var.f370880b;
        t4Var.getClass();
        if (t2.f371190q) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "current is in multitalk,not allow to switch preview", null);
        } else if ((p06.f1639j & 128) != 0) {
            z75.s sVar = t4Var.f371199a.f371090J;
            sVar.getClass();
            kotlinx.coroutines.l.d(sVar.f442646e, null, null, new z75.n(sVar, p06, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
