package pz2;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.n;
import sz2.e2;

/* loaded from: classes.dex */
public final class l extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f331938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f331938d = oh5.h.a(new k(activity));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (e2) ((n) this.f331938d).getValue();
    }
}
