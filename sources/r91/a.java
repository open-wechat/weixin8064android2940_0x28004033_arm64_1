package r91;

import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.jsapi.file.f2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wk5.i0;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f343545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f343546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2) {
        super(0);
        this.f343545d = str;
        this.f343546e = str2;
    }

    @Override // di5.a
    public Object invoke() {
        String strG = f2.g(this.f343545d, "magicbrushframedata");
        o.d(strG);
        boolean zL = i0.l(strG, "/", false);
        String str = this.f343546e;
        if (zL) {
            return strG + k1.i(str);
        }
        return strG + k1.b(str, true);
    }
}
