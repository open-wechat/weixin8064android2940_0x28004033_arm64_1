package cc2;

import android.view.View;

/* loaded from: classes.dex */
public final class q8 extends dc2.e {

    /* renamed from: g, reason: collision with root package name */
    public final String f22589g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(p8 helper, View view) {
        super(helper, 1);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22589g = "startlive.more";
        this.f209958f = view;
    }

    @Override // dc2.e
    public String g() {
        return this.f22589g;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }
}
