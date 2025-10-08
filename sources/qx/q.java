package qx;

import gf5.k40;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f340811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f340811d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("reqType:");
        r rVar = this.f340811d;
        sb6.append(rVar.f340812a);
        StringBuilder sb7 = new StringBuilder(sb6.toString());
        for (k40 requestInfo : rVar.f340813b) {
            kotlin.jvm.internal.o.g(requestInfo, "requestInfo");
            StringBuilder sb8 = new StringBuilder();
            sb8.append(requestInfo.f241522d);
            sb8.append('_');
            sb8.append(requestInfo.f241529n[5] ? requestInfo.f241526h : "");
            sb7.append(sb8.toString() + '/');
        }
        return sb7.toString();
    }
}
