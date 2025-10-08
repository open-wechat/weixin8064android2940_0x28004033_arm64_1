package androidx.lifecycle;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public class u0 implements h5.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f7329a;

    public u0(v0 v0Var) {
        this.f7329a = v0Var;
    }

    @Override // h5.d
    public Bundle a() {
        v0 v0Var = this.f7329a;
        for (Map.Entry entry : new HashMap(v0Var.f7332b).entrySet()) {
            Bundle bundleA = ((h5.d) entry.getValue()).a();
            String str = (String) entry.getKey();
            if (bundleA != null) {
                v0Var.getClass();
                Class[] clsArr = v0.f7330e;
                for (int i16 = 0; i16 < 29; i16++) {
                    if (!clsArr[i16].isInstance(bundleA)) {
                    }
                }
                throw new IllegalArgumentException("Can't put value with type " + bundleA.getClass() + " into saved state");
            }
            j0 j0Var = (j0) ((HashMap) v0Var.f7333c).get(str);
            if (j0Var != null) {
                j0Var.setValue(bundleA);
            } else {
                ((HashMap) v0Var.f7331a).put(str, bundleA);
            }
        }
        Set<String> setKeySet = ((HashMap) v0Var.f7331a).keySet();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(setKeySet.size());
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
        for (String str2 : setKeySet) {
            arrayList.add(str2);
            arrayList2.add(((HashMap) v0Var.f7331a).get(str2));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("keys", arrayList);
        bundle.putParcelableArrayList("values", arrayList2);
        return bundle;
    }
}
