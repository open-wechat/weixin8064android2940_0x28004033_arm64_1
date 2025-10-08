package ob3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public class a extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final LifecycleScope B3() {
        LifecycleScope lifecycleScopeB3;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (lifecycleScopeB3 = ((mb3.b) z.f207384a.a(baseMvvmActivityC3).a(mb3.b.class)).B3()) == null) {
            return null;
        }
        return lifecycleScopeB3;
    }

    public final BaseMvvmActivity C3() {
        AppCompatActivity activity = getActivity();
        if (activity instanceof BaseMvvmActivity) {
            return (BaseMvvmActivity) activity;
        }
        return null;
    }

    public final ft4.f D3() {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            return baseMvvmActivityC3.getStateCenter();
        }
        return null;
    }

    public final void E3() {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.hideVKB();
        }
    }

    public final void F3(di5.l observer) {
        o.g(observer, "observer");
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), observer);
        }
    }

    public final void G3(di5.l processor) {
        o.g(processor, "processor");
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), processor);
        }
    }
}
