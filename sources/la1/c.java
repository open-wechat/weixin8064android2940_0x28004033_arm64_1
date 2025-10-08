package la1;

import android.os.Build;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.sdk.platformtools.z;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import vn.w0;
import wq4.jd;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f296981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0);
        this.f296981d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        jd jdVar = new jd();
        AppBrandInitConfigLU appBrandInitConfigLUA0 = this.f296981d.f296999d.a0();
        jdVar.f402284e = appBrandInitConfigLUA0 != null ? appBrandInitConfigLUA0.f28811x0 : 0;
        jdVar.f402286g = z.f182623h;
        String strK = w0.k();
        Charset UTF_8 = StandardCharsets.UTF_8;
        o.f(UTF_8, "UTF_8");
        byte[] bytes = strK.getBytes(UTF_8);
        o.f(bytes, "getBytes(...)");
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(bytes);
        gVarB.f(Math.min(gVarB.f181696a.length, 16));
        jdVar.f402285f = gVarB;
        String str = "android-" + Build.VERSION.SDK_INT;
        Charset UTF_82 = StandardCharsets.UTF_8;
        o.f(UTF_82, "UTF_8");
        byte[] bytes2 = str.getBytes(UTF_82);
        o.f(bytes2, "getBytes(...)");
        com.tencent.mm.protobuf.g gVarB2 = com.tencent.mm.protobuf.g.b(bytes2);
        gVarB2.f(Math.min(gVarB2.f181696a.length, 132));
        jdVar.f402287h = gVarB2;
        jdVar.f402283d = com.tencent.mm.protobuf.g.b(new byte[0]);
        jdVar.f402288i = 0;
        return jdVar;
    }
}
