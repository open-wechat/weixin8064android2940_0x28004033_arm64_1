package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class d0 extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359843d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f359844e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359843d = oh5.h.a(new c0(this));
        this.f359844e = oh5.h.a(new y(this));
        oh5.h.a(new b0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new a0(this));
    }
}
