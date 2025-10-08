package gv;

import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.mixedflow.event.MBJsEventOnAdServerInfo;
import com.tencent.mm.feature.brandservice.flutter.magicbrush.jsapi.mixedflow.event.MBJsEventOnRecFeedsAdServerInfo;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f256238d;

    /* renamed from: e */
    public final /* synthetic */ int f256239e;

    /* renamed from: f */
    public final /* synthetic */ String f256240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var, int i16, String str) {
        super(0);
        this.f256238d = f0Var;
        this.f256239e = i16;
        this.f256240f = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f256238d;
        f0Var.ga(1);
        String str = this.f256240f;
        int i16 = this.f256239e;
        if (i16 == 1) {
            v0 v0Var = f0Var.f256284e;
            if (v0Var != null) {
                v0Var.d0(new MBJsEventOnAdServerInfo().f139165d, str);
            }
        } else if (i16 == 2) {
            MBJsEventOnRecFeedsAdServerInfo mBJsEventOnRecFeedsAdServerInfo = new MBJsEventOnRecFeedsAdServerInfo();
            lf0.g gVar = new lf0.g();
            gVar.h("adInfo", str);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            mBJsEventOnRecFeedsAdServerInfo.f139166e = string;
            v0 v0Var2 = f0Var.f256284e;
            if (v0Var2 != null) {
                v0Var2.d0(mBJsEventOnRecFeedsAdServerInfo.f139165d, string);
            }
        }
        return oh5.f0.f319900a;
    }
}
