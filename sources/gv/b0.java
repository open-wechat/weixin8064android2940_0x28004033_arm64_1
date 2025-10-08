package gv;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.event.OnBrandServiceEvent;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f256248d;

    /* renamed from: e */
    public final /* synthetic */ String f256249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, String str) {
        super(0);
        this.f256248d = f0Var;
        this.f256249e = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f256248d;
        f0Var.ga(10);
        lf0.g gVar = new lf0.g();
        gVar.h("eventName", "brandServiceAdInfo");
        gVar.h("frameSetName", this.f256249e);
        gVar.p(AppMeasurement.Param.TIMESTAMP, System.currentTimeMillis());
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        v0 v0Var = f0Var.f256284e;
        if (v0Var != null) {
            v0Var.d0(new OnBrandServiceEvent().f139165d, string);
        }
        return oh5.f0.f319900a;
    }
}
