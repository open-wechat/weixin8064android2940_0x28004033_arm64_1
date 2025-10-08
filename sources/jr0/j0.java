package jr0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.camstudio.MJCDNBridgeService;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(z7 z7Var) {
        super(0);
        this.f282644d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new MJCDNBridgeService(new Handler(Looper.getMainLooper()), (kr0.i) ((oh5.n) this.f282644d.B).getValue());
    }
}
