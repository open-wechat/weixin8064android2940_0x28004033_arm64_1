package g10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import nt0.kc;

/* loaded from: classes7.dex */
public final class z extends ob3.a {

    /* renamed from: d */
    public final oh5.g f234975d;

    /* renamed from: e */
    public long f234976e;

    /* renamed from: f */
    public long f234977f;

    /* renamed from: g */
    public int f234978g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f234975d = oh5.h.a(new y(this));
        this.f234978g = 3;
    }

    public final long I3() {
        return ((Number) ((oh5.n) this.f234975d).getValue()).longValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        this.f234978g = 2;
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.g();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.r(getActivity(), new w(this));
        }
        this.f234976e = kc.c() - I3();
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.Wc(getActivity());
        ((kq1.a) ((kq1.a) aVar.Ld(getActivity(), qq1.c.ForwardingListUI)).ae(getActivity(), 12, 32337)).da(getActivity(), new x(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f234977f = kc.c() - I3();
    }
}
