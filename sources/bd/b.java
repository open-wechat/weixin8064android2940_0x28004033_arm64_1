package bd;

import android.content.Context;
import com.tencent.magicbrush.b0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import ki5.v;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class b extends g {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14185f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, t jsRuntime, boolean z16) {
        super(context, jsRuntime);
        o.g(context, "context");
        o.g(jsRuntime, "jsRuntime");
        this.f14185f = z16;
    }

    @Override // bd.g
    public void c(com.tencent.magicbrush.a builder) {
        o.g(builder, "builder");
        super.c(builder);
        v[] vVarArr = b0.G;
        builder.f30047n.b(builder, vVarArr[7], Boolean.FALSE);
        builder.f30045l.b(builder, vVarArr[5], Boolean.valueOf(this.f14185f));
    }
}
