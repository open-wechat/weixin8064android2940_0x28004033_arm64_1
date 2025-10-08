package th1;

import com.tencent.mm.R;
import hl.r2;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f364533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(r2 r2Var) {
        super(1);
        this.f364533d = r2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        HashSet hashSet = state.f364427n;
        int size = hashSet.size();
        r2 r2Var = this.f364533d;
        if (size <= 0 || hashSet.size() != state.f364426m.size()) {
            r2Var.e().setText(R.string.f46644a75);
        } else {
            r2Var.e().setText(R.string.a76);
        }
        return oh5.f0.f319900a;
    }
}
