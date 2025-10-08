package et2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.c2;

/* loaded from: classes4.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.m implements di5.l {
    public p(Object obj) {
        super(1, obj, x.class, "onPositiveClickActivityTip", "onPositiveClickActivityTip(Lcom/tencent/mm/protocal/protobuf/ActivityTemplateTip;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2 p06 = (c2) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        x xVar = (x) this.receiver;
        StringBuilder sb6 = new StringBuilder("onPositiveClickActivityTip: ");
        tt2.b bVar = xVar.f223898u;
        sb6.append(bVar != null ? Integer.valueOf(bVar.hashCode()) : null);
        m2.j("MicroMsg.MJTemplateUI", sb6.toString(), null);
        xVar.b(p06);
        if (!xVar.d()) {
            xVar.e(0, Boolean.TRUE);
        }
        ((ps0.f) xVar.a()).a(fs0.m.f232996f);
        return f0.f319900a;
    }
}
