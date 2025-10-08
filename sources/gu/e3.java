package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.mm.vfs.w6;

/* loaded from: classes12.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrandEcsPlugin f255900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        super(0);
        this.f255900d = flutterBrandEcsPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        String strI = w6.i(py2.a.c(), false);
        kotlin.jvm.internal.o.d(strI);
        com.tencent.mm.sdk.platformtools.m2.j(this.f255900d.f62086d, "imgCacheDirectory=".concat(strI), null);
        return strI;
    }
}
