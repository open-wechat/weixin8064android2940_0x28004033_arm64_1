package l53;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f296030a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f296031b;

    public d(ArrayList inputs, Bundle bundle) {
        o.g(inputs, "inputs");
        this.f296030a = inputs;
        this.f296031b = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f296030a, dVar.f296030a) && o.b(this.f296031b, dVar.f296031b);
    }

    public int hashCode() {
        int iHashCode = this.f296030a.hashCode() * 31;
        Bundle bundle = this.f296031b;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "MediaInputInfo(inputs=" + this.f296030a + ", extra=" + this.f296031b + ')';
    }
}
