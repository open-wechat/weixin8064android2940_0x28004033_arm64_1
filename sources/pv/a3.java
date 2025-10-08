package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import kotlin.Result;

/* loaded from: classes.dex */
public final class a3 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ FlutterBizPlugin f330830a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f330831b;

    public a3(FlutterBizPlugin flutterBizPlugin, di5.l lVar) {
        this.f330830a = flutterBizPlugin;
        this.f330831b = lVar;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        String str = this.f330830a.f62144d;
        kotlin.jvm.internal.o.d(bool);
        com.tencent.mm.sdk.platformtools.m2.j(str, "requestLocationAuth result: ".concat(bool.booleanValue() ? "granted" : "denied"), null);
        this.f330831b.invoke(Result.m310boximpl(Result.m311constructorimpl(bool)));
    }
}
