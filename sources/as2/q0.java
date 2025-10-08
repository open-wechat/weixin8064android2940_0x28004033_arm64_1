package as2;

import android.media.AudioManager;

/* loaded from: classes7.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(l1 l1Var) {
        super(0);
        this.f8981d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f8981d.b().getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }
}
