package s72;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f353107d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(o4 o4Var) {
        super(0);
        this.f353107d = o4Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var;
        v42.e eVar = (v42.e) this.f353107d.B3(v42.e.class);
        if (eVar == null || (s0Var = ((v32.l) eVar).f369882d.f369890i) == null) {
            return null;
        }
        return (ViewGroup) s0Var.n(R.id.ltb);
    }
}
