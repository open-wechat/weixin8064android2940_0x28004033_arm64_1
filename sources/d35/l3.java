package d35;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class l3 extends rb3.b {

    /* renamed from: d */
    public View f207921d;

    /* renamed from: e */
    public final oh5.g f207922e;

    /* renamed from: f */
    public final oh5.g f207923f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207922e = oh5.h.a(new k3(this));
        this.f207923f = oh5.h.a(new j3(activity));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        G3(new h3(this));
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new i3(this));
    }
}
