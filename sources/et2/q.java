package et2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.m implements di5.a {
    public q(Object obj) {
        super(0, obj, x.class, "onNegativeClickActivityTip", "onNegativeClickActivityTip()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = (x) this.receiver;
        StringBuilder sb6 = new StringBuilder("onNegativeClickActivityTip: ");
        tt2.b bVar = xVar.f223898u;
        sb6.append(bVar != null ? Integer.valueOf(bVar.hashCode()) : null);
        m2.j("MicroMsg.MJTemplateUI", sb6.toString(), null);
        m2.j("MicroMsg.MJTemplateUI", "hitActivityTipNegativeEvent: ", null);
        di5.l lVar = xVar.f223896s;
        if (lVar != null) {
            lVar.invoke(0L);
        }
        ((ps0.f) xVar.a()).a(fs0.m.f232997g);
        return f0.f319900a;
    }
}
