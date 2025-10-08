package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class f3 extends rb3.b {

    /* renamed from: d */
    public final oh5.g f207860d;

    /* renamed from: e */
    public final oh5.g f207861e;

    /* renamed from: f */
    public int f207862f;

    /* renamed from: g */
    public String f207863g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207860d = oh5.h.a(new c3(activity));
        this.f207861e = oh5.h.a(new e3(this));
        this.f207863g = "";
    }

    public static final int J3(f3 f3Var) {
        return ((Number) ((oh5.n) f3Var.f207860d).getValue()).intValue();
    }

    public final hl.i1 K3() {
        return (hl.i1) ((oh5.n) this.f207861e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new d3(this));
    }
}
