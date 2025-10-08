package dc2;

import android.view.View;
import cc2.p8;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: g, reason: collision with root package name */
    public final String f209961g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p8 helper, View view) {
        super(helper, 2);
        o.g(helper, "helper");
        this.f209961g = "audience.more";
        this.f209958f = view;
    }

    @Override // dc2.e
    public String g() {
        return this.f209961g;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }
}
