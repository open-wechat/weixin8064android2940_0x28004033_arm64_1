package n53;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import gf5.y30;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y30 f309021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f309022e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y30 y30Var, Activity activity) {
        super(0);
        this.f309021d = y30Var;
        this.f309022e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f309021d.f246298h) {
            Activity activity = this.f309022e;
            if (!((AppCompatActivity) activity).isFinishing()) {
                we2.u0.f391426a.c(activity);
            }
        }
        return oh5.f0.f319900a;
    }
}
