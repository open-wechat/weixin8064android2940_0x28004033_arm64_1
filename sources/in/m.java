package in;

import android.R;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f271172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f271172d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.mutate();
        int[] iArr = {R.attr.state_pressed};
        n nVar = this.f271172d;
        stateListDrawable.addState(iArr, (GradientDrawable) ((oh5.n) nVar.f271177d).getValue());
        stateListDrawable.addState(new int[]{-16842919}, (GradientDrawable) ((oh5.n) nVar.f271176c).getValue());
        return stateListDrawable;
    }
}
