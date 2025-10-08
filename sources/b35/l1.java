package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class l1 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f11777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11777d = oh5.h.a(j1.f11758d);
    }

    public final String I3() {
        return (String) ((oh5.n) this.f11777d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        m2.j("MicroMsg.SelectContactCreateGroupStrictDupReportUIC", "createGroupSessionId: " + I3(), null);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), k1.f11766d);
    }
}
