package j35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.contact.h5;

/* loaded from: classes.dex */
public final class t extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f276573d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f276574e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f276575f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f276576g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f276577h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f276578i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f276579m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f276580n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f276581o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276573d = h5.g(1, 2);
        this.f276574e = oh5.h.a(new i(this));
        this.f276575f = oh5.h.a(new p(activity));
        this.f276576g = oh5.h.a(new r(this));
        this.f276577h = oh5.h.a(new q(this));
        this.f276578i = oh5.h.a(new h(this));
        this.f276579m = oh5.h.a(new g(this));
        this.f276580n = oh5.h.a(new s(this));
        this.f276581o = oh5.h.a(new j(activity, this));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (r25.x) ((oh5.n) this.f276581o).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        G3(new k(this));
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new n(this));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), new o(this));
    }
}
