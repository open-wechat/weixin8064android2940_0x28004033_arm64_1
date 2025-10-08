package androidx.compose.ui.platform;

import android.content.Context;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f6511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f6512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context, z0 z0Var) {
        super(1);
        this.f6511d = context;
        this.f6512e = z0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        Context context = this.f6511d;
        Context applicationContext = context.getApplicationContext();
        z0 z0Var = this.f6512e;
        applicationContext.registerComponentCallbacks(z0Var);
        return new x0(context, z0Var);
    }
}
