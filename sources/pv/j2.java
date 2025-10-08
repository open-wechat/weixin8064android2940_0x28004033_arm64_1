package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f330899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(FlutterBizPlugin flutterBizPlugin) {
        super(0);
        this.f330899d = flutterBizPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        String strI = w6.i(py2.a.d(), false);
        kotlin.jvm.internal.o.d(strI);
        com.tencent.mm.sdk.platformtools.m2.j(this.f330899d.f62144d, "imgPreviewCacheDirectory=".concat(strI), null);
        return strI;
    }
}
