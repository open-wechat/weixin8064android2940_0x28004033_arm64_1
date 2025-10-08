package ke;

import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.skyline.SkylineRuntime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288705d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f288705d = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f288705d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u1 u1Var = (u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z1 z1Var = this.f288705d;
        z1Var.getClass();
        z1Var.y(new k1(z1Var));
        x xVar = this.f288705d.f288750h;
        if (xVar != null) {
            if (xVar == null) {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
            xVar.c();
        }
        ViewGroup viewGroup = this.f288705d.f288748f;
        if (viewGroup != null) {
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mContentView");
                throw null;
            }
            viewGroup.removeAllViews();
        }
        z1 z1Var2 = this.f288705d;
        if (x3.e()) {
            SkylineRuntime skylineRuntime = z1Var2.f288747e;
            if (skylineRuntime != null) {
                if (skylineRuntime == null) {
                    kotlin.jvm.internal.o.o("mSkylineRuntime");
                    throw null;
                }
                skylineRuntime.destroyWindow(z1Var2.f288746d);
            }
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new t1(z1Var2));
        }
        return oh5.f0.f319900a;
    }
}
