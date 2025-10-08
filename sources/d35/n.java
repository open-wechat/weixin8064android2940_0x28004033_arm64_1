package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class n extends rb3.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new m(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), l.f207908d);
    }
}
