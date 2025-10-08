package j35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import hl.i1;

/* loaded from: classes.dex */
public class c extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f276532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276532d = oh5.h.a(new b(this));
    }

    public final i1 J3() {
        return (i1) ((oh5.n) this.f276532d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new a(this));
    }
}
