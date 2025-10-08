package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class a5 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207813d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f207814e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207813d = oh5.h.a(new z4(this));
    }

    public final hl.i1 I3() {
        return (hl.i1) ((oh5.n) this.f207813d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new y4(this));
    }
}
