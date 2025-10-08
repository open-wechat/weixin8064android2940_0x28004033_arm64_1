package fl0;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes10.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final w4 f231235d = new w4();

    public w4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        xg.f0 f0Var;
        Handler handler;
        wg.u uVarE = nh.d.e();
        return (uVarE == null || (f0Var = uVarE.f391888h) == null || (handler = f0Var.f423266f) == null) ? new Handler(Looper.getMainLooper()) : handler;
    }
}
