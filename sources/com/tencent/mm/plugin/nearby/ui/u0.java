package com.tencent.mm.plugin.nearby.ui;

import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class u0 implements com.tencent.mm.ui.base.preference.q0 {

    /* renamed from: a */
    public final /* synthetic */ NearbyPersonalInfoUI f143394a;

    public u0(NearbyPersonalInfoUI nearbyPersonalInfoUI) {
        this.f143394a = nearbyPersonalInfoUI;
    }

    @Override // com.tencent.mm.ui.base.preference.q0
    public boolean a(Preference preference, Object obj) {
        String str = (String) obj;
        boolean zEqualsIgnoreCase = "male".equalsIgnoreCase(str);
        NearbyPersonalInfoUI nearbyPersonalInfoUI = this.f143394a;
        if (zEqualsIgnoreCase) {
            nearbyPersonalInfoUI.f143282f = 1;
            return false;
        }
        if (!"female".equalsIgnoreCase(str)) {
            return false;
        }
        nearbyPersonalInfoUI.f143282f = 2;
        return false;
    }
}
