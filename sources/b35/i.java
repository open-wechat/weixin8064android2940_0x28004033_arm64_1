package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class i extends rb3.a {

    /* renamed from: d */
    public final oh5.g f11743d;

    /* renamed from: e */
    public final oh5.g f11744e;

    /* renamed from: f */
    public final oh5.g f11745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11743d = oh5.h.a(new g(activity, this));
        this.f11744e = oh5.h.a(new h(activity, this));
        this.f11745f = oh5.h.a(new f(this));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (qb3.f) ((oh5.n) this.f11745f).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}
