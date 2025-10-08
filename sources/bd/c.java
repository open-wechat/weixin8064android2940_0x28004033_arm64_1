package bd;

import android.content.Context;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.b0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class c extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, t jsRuntime) {
        super(context, jsRuntime);
        o.g(context, "context");
        o.g(jsRuntime, "jsRuntime");
    }

    @Override // bd.g
    public void b(AppBrandRuntime runtime) {
        o.g(runtime, "runtime");
        dd.g gVar = dd.g.f210128a;
        MagicBrush magicBrush = this.f14190c;
        o.d(magicBrush);
        gVar.a(magicBrush, runtime, false);
    }

    @Override // bd.g
    public void c(com.tencent.magicbrush.a builder) {
        o.g(builder, "builder");
        super.c(builder);
        builder.f30047n.b(builder, b0.G[7], Boolean.TRUE);
        builder.e(ng.b.ChoreographerInMainThread);
    }
}
