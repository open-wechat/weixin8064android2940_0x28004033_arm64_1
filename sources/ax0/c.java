package ax0;

import android.R;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f10205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f10205d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.mutate();
        int[] iArr = {R.attr.state_pressed};
        e eVar = this.f10205d;
        stateListDrawable.addState(iArr, (GradientDrawable) ((n) eVar.f10210c).getValue());
        stateListDrawable.addState(new int[]{-16842919}, (GradientDrawable) ((n) eVar.f10209b).getValue());
        return stateListDrawable;
    }
}
