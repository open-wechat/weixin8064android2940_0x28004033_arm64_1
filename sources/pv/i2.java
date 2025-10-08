package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f330892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(FlutterBizPlugin flutterBizPlugin) {
        super(0);
        this.f330892d = flutterBizPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        String strI = w6.i(py2.a.c(), false);
        kotlin.jvm.internal.o.d(strI);
        com.tencent.mm.sdk.platformtools.m2.j(this.f330892d.f62144d, "imgCacheDirectory=".concat(strI), null);
        return strI;
    }
}
