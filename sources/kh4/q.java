package kh4;

import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f289545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar) {
        super(0);
        this.f289545d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        u3 u3VarN0 = this.f289545d.N0();
        HashMap map = com.tencent.mm.plugin.webview.webcompt.a.f177548a;
        kotlin.jvm.internal.o.g(u3VarN0, "<this>");
        return new lf0.g(v3.a(u3VarN0, "/meta.json"));
    }
}
