package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import kotlin.Result;

/* loaded from: classes.dex */
public final class v3 implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ FlutterBrandEcsPlugin f256069a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f256070b;

    public v3(FlutterBrandEcsPlugin flutterBrandEcsPlugin, di5.l lVar) {
        this.f256069a = flutterBrandEcsPlugin;
        this.f256070b = lVar;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f256069a;
        String str = flutterBrandEcsPlugin.f62086d;
        kotlin.jvm.internal.o.d(bool);
        com.tencent.mm.sdk.platformtools.m2.j(str, "[BRS]requestLocationAuth requestLocationAuth result: ".concat(bool.booleanValue() ? "granted" : "denied"), null);
        if (!bool.booleanValue()) {
            flutterBrandEcsPlugin.getClass();
            flutterBrandEcsPlugin.f62101v.c(flutterBrandEcsPlugin, FlutterBrandEcsPlugin.f62085w[0], Boolean.TRUE);
        }
        this.f256070b.invoke(Result.m310boximpl(Result.m311constructorimpl(bool)));
    }
}
