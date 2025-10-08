package androidx.preference;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final x f7480a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7481b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7482c = false;

    public d(PreferenceGroup preferenceGroup, x xVar) {
        this.f7480a = xVar;
        this.f7481b = preferenceGroup.f7423d;
    }

    public final List a(PreferenceGroup preferenceGroup) {
        this.f7482c = false;
        boolean z16 = preferenceGroup.V != Integer.MAX_VALUE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iM = preferenceGroup.M();
        int i16 = 0;
        for (int i17 = 0; i17 < iM; i17++) {
            Preference preferenceL = preferenceGroup.L(i17);
            if (preferenceL.C) {
                if (!z16 || i16 < preferenceGroup.V) {
                    arrayList.add(preferenceL);
                } else {
                    arrayList2.add(preferenceL);
                }
                if (preferenceL instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceL;
                    if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                        List<Preference> listA = a(preferenceGroup2);
                        if (z16 && this.f7482c) {
                            throw new IllegalArgumentException("Nested expand buttons are not supported!");
                        }
                        for (Preference preference : listA) {
                            if (!z16 || i16 < preferenceGroup.V) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i16++;
                        }
                    } else {
                        continue;
                    }
                } else {
                    i16++;
                }
            }
        }
        if (z16 && i16 > preferenceGroup.V) {
            c cVar = new c(this.f7481b, arrayList2, preferenceGroup.f7425f);
            cVar.f7428i = new b(this, preferenceGroup);
            arrayList.add(cVar);
        }
        this.f7482c |= z16;
        return arrayList;
    }
}
