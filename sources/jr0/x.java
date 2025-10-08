package jr0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.camstudio.MJAIGCBridgeService;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f283008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z7 z7Var) {
        super(0);
        this.f283008d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new MJAIGCBridgeService(new Handler(Looper.getMainLooper()), (kr0.e) ((oh5.n) this.f283008d.D).getValue());
    }
}
