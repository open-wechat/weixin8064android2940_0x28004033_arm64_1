package rq0;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes6.dex */
public final class d9 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f347882d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f347883e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.g0 f347884f;

    /* renamed from: g, reason: collision with root package name */
    public de5.c f347885g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f347886h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f347882d = true;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(MJTime.InvalidTime);
        this.f347883e = j0Var;
        this.f347884f = j0Var;
        this.f347886h = oh5.h.a(new b9(activity));
    }

    public final void B3() {
        if (!this.f347882d && this.f347885g == null) {
            this.f347885g = ((rd5.t0) rd5.t0.f344539d).e(new c9(this), 0L, 16L);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        boolean z16 = this.f347882d;
        oh5.g gVar = this.f347886h;
        if (z16) {
            ((y8) ((oh5.n) gVar).getValue()).F.observe(getActivity(), new z8(this));
        } else {
            ((y8) ((oh5.n) gVar).getValue()).A.observe(getActivity(), new a9(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        b7 b7Var = (b7) ((y8) ((oh5.n) this.f347886h).getValue()).A.getValue();
        int iOrdinal = b7Var != null ? b7Var.ordinal() : 0;
        a7 a7Var = b7.f347805d;
        if (iOrdinal >= 2) {
            B3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        de5.c cVar;
        if (!this.f347882d && (cVar = this.f347885g) != null) {
            try {
                cVar.cancel(true);
            } catch (Exception unused) {
            }
            this.f347885g = null;
        }
        super.onStop();
    }
}
