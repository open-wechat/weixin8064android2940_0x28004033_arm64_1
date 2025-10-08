package kb2;

import android.os.Vibrator;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f288126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ViewGroup viewGroup) {
        super(0);
        this.f288126d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f288126d.getContext().getSystemService("vibrator");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) systemService;
    }
}
