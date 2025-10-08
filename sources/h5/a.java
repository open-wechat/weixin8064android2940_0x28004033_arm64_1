package h5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class a implements d {

    /* renamed from: a */
    public final Set f259100a;

    public a(b registry) {
        o.g(registry, "registry");
        this.f259100a = new LinkedHashSet();
        registry.b("androidx.savedstate.Restarter", this);
    }

    @Override // h5.d
    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f259100a));
        return bundle;
    }
}
