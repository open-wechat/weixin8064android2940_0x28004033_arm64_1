package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes7.dex */
public final class k extends ob3.a implements i73.j {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f315696d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f315697e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315696d = oh5.h.a(new h(this));
        this.f315697e = oh5.h.a(new j(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ll.o oVar = (ll.o) ((i73.i) bv4.n0.c(i73.i.class));
        oVar.getClass();
        us4.i.d((LifecycleScope) ((oh5.n) oVar.f298665m).getValue(), null, new ll.h(oVar, this, null), 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ll.o oVar = (ll.o) ((i73.i) bv4.n0.c(i73.i.class));
        oVar.getClass();
        us4.i.d((LifecycleScope) ((oh5.n) oVar.f298665m).getValue(), null, new ll.l(oVar, this, null), 1, null);
    }

    @Override // i73.j
    public void t3(i73.m event) {
        kotlin.jvm.internal.o.g(event, "event");
        g73.a aVar = event.f268057f;
        if (aVar != null) {
            if (!(aVar.f236580a == ((Number) ((oh5.n) this.f315696d).getValue()).longValue() && kotlin.jvm.internal.o.b(aVar.a(), (String) ((oh5.n) this.f315697e).getValue()))) {
                aVar = null;
            }
            if (aVar != null) {
                ah0.v.V(new i(this, event));
            }
        }
    }
}
