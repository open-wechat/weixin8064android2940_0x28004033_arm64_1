package sr0;

import android.content.Context;

/* loaded from: classes12.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f358227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f358228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(y0 y0Var, Context context) {
        super(0);
        this.f358227d = y0Var;
        this.f358228e = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new n0(this.f358227d, this.f358228e);
    }
}
