package dc2;

import android.view.View;
import cc2.p8;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends e {

    /* renamed from: g, reason: collision with root package name */
    public final String f209950g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p8 helper, View view) {
        super(helper, 3);
        o.g(helper, "helper");
        this.f209950g = "assistant.more";
        this.f209958f = view;
    }

    @Override // dc2.e
    public String g() {
        return this.f209950g;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }
}
