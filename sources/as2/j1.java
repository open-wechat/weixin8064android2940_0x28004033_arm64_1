package as2;

import android.os.Vibrator;

/* loaded from: classes7.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l1 l1Var) {
        super(0);
        this.f8949d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f8949d.b().getSystemService("vibrator");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) systemService;
    }
}
