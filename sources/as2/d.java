package as2;

import android.os.PowerManager;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f8922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(0);
        this.f8922d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f8922d.b().getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return (PowerManager) systemService;
    }
}
