package ko1;

import android.view.MotionEvent;
import android.view.View;
import java.util.BitSet;

/* loaded from: classes10.dex */
public final class n3 implements e75.g {

    /* renamed from: a */
    public final /* synthetic */ d4 f292268a;

    /* renamed from: b */
    public final /* synthetic */ o3 f292269b;

    public n3(d4 d4Var, o3 o3Var) {
        this.f292268a = d4Var;
        this.f292269b = o3Var;
    }

    @Override // e75.g
    public void a(MotionEvent motionEvent, View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        d4 d4Var = this.f292268a;
        u3 u3Var = d4Var.f291941q;
        BitSet bitSet = d4Var.f291935h;
        o3 o3Var = this.f292269b;
        u3Var.f292482a = bitSet.get(o3Var.f292341d);
        d4Var.f291942r.f(true, o3Var.getAdapterPosition());
    }

    @Override // e75.g
    public boolean b(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17, View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        if (f16 == 0.0f) {
            return false;
        }
        a(null, v16);
        return false;
    }
}
