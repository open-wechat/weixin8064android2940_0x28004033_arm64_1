package d35;

import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public class j extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207884d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207885e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207884d = oh5.h.a(new i(this));
        this.f207885e = oh5.h.a(new g(this));
    }

    public final EditText J3() {
        return (EditText) ((oh5.n) this.f207885e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new h(this));
    }
}
