package pz2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.contact.h5;
import kotlin.jvm.internal.o;
import oh5.n;
import r25.x;

/* loaded from: classes.dex */
public final class j extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f331930d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f331931e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f331932f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f331933g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f331934h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f331935i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f331936m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f331930d = h5.g(1, 2);
        this.f331931e = oh5.h.a(new i(this));
        this.f331932f = oh5.h.a(new a(this));
        this.f331933g = oh5.h.a(new h(this));
        this.f331934h = oh5.h.a(new c(this));
        this.f331935i = oh5.h.a(new b(this));
        this.f331936m = oh5.h.a(new d(activity, this));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (x) ((n) this.f331936m).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && intent != null && i16 == 1) {
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        G3(e.f331925d);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), new f(this));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new g(this));
    }
}
