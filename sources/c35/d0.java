package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class d0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f19386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new c0(this));
        this.f19386d = oh5.h.a(new b0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setActionbarColor(getResources().getColor(R.color.BW_93));
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), a0.f19374d);
        }
        kz2.l.a(kz2.l.f294663a, ((Number) ((oh5.n) this.f19386d).getValue()).intValue(), 2, 0, 0, 0, 28, null);
    }
}
