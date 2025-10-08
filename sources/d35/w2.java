package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public class w2 extends rb3.b {

    /* renamed from: d */
    public final oh5.g f207996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207996d = oh5.h.a(new v2(this));
        oh5.h.a(new m2(activity));
    }

    public final hl.i1 J3() {
        return (hl.i1) ((oh5.n) this.f207996d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new u2(this));
    }
}
