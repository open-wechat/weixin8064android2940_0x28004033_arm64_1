package d35;

import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public class f extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207855d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207855d = oh5.h.a(new e(this));
        this.f207856e = oh5.h.a(new c(this));
    }

    public final EditText J3() {
        return (EditText) ((oh5.n) this.f207856e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new d(this));
    }
}
