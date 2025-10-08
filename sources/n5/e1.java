package n5;

import androidx.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class e1 extends d1 {

    /* renamed from: d */
    public final /* synthetic */ t0.b f308773d;

    /* renamed from: e */
    public final /* synthetic */ f1 f308774e;

    public e1(f1 f1Var, t0.b bVar) {
        this.f308774e = f1Var;
        this.f308773d = bVar;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        ((ArrayList) this.f308773d.getOrDefault(this.f308774e.f308779e, null)).remove(transition);
    }
}
