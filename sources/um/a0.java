package um;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.e2;
import hl.i1;

/* loaded from: classes.dex */
public final class a0 extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f374156d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f374157e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f374158f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f374159g;

    /* renamed from: h, reason: collision with root package name */
    public e2 f374160h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f374161i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f374162m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f374163n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374156d = oh5.h.a(new n(this));
        this.f374157e = oh5.h.a(new z(this));
        this.f374158f = oh5.h.a(new y(activity));
        this.f374159g = oh5.h.a(new q(activity));
        this.f374161i = oh5.h.a(new p(activity, this));
        this.f374162m = oh5.h.a(new x(activity, this));
        this.f374163n = oh5.h.a(new o(activity, this));
    }

    public static final String J3(a0 a0Var) {
        return (String) ((oh5.n) a0Var.f374156d).getValue();
    }

    public static final i1 K3(a0 a0Var) {
        return (i1) ((oh5.n) a0Var.f374157e).getValue();
    }

    @Override // rb3.a
    public qb3.f I3() {
        return ((qb3.n) ((q25.o) ((oh5.n) this.f374162m).getValue()).b((q25.i) ((oh5.n) this.f374161i).getValue())).b((q25.d) ((oh5.n) this.f374163n).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        p55.j bounceView;
        androidx.appcompat.app.b supportActionBar;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (supportActionBar = baseMvvmActivityC3.getSupportActionBar()) != null) {
            supportActionBar.o();
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null && (bounceView = baseMvvmActivityC32.getBounceView()) != null) {
            bounceView.setBounceEnabled(false);
        }
        G3(new r(this));
        F3(new w(this));
    }
}
