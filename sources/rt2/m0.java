package rt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.s2;
import com.tencent.mm.view.recyclerview.ObservableGridLayoutManager;

/* loaded from: classes10.dex */
public final class m0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f349482f;

    /* renamed from: g, reason: collision with root package name */
    public st2.u f349483g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f349484h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f349485i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349482f = "MicroMsg.AlbumScrollPerformanceUIC";
        this.f349484h = oh5.h.a(new l0(activity));
        this.f349485i = oh5.h.a(new i0(this));
    }

    @Override // rt2.c
    public void K3(s2 oldMode, s2 newMode) {
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
        super.K3(oldMode, newMode);
        if (oldMode == newMode || newMode != s2.NORMAL) {
            return;
        }
        m2.j(this.f349482f, "onSelectModeChanged: to Normal", null);
        c2 adapter = I3().getAdapter();
        qt2.a aVar = adapter instanceof qt2.a ? (qt2.a) adapter : null;
        if (aVar != null) {
            aVar.f339716y = true;
        }
        L3();
        M3(0L);
    }

    public final void L3() {
        ft2.p0.g().c();
        ft2.p0.g().b();
        st2.u uVar = this.f349483g;
        if (uVar != null) {
            uVar.f358938h = true;
            m2.j(uVar.f358937g, "stop: ", null);
        }
        I3().removeCallbacks(this.f349483g);
        this.f349483g = null;
    }

    public final void M3(long j16) {
        c2 adapter = I3().getAdapter();
        qt2.a aVar = adapter instanceof qt2.a ? (qt2.a) adapter : null;
        if (aVar == null || !aVar.f339716y) {
            return;
        }
        aVar.f339716y = false;
        L3();
        this.f349483g = new st2.u(J3(), I3(), ((Number) ((oh5.n) this.f349485i).getValue()).intValue());
        I3().postDelayed(this.f349483g, j16);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0Var.M3(this, 2);
        }
        I3().f(new k0(this));
        I3().setRecycledViewPool(new c75.a(((Number) ((oh5.n) this.f349485i).getValue()).intValue()));
        GridLayoutManager gridLayoutManagerJ3 = J3();
        ObservableGridLayoutManager observableGridLayoutManager = gridLayoutManagerJ3 instanceof ObservableGridLayoutManager ? (ObservableGridLayoutManager) gridLayoutManagerJ3 : null;
        if (observableGridLayoutManager != null) {
            observableGridLayoutManager.D = new j0(this);
        }
    }
}
