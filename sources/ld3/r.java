package ld3;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes10.dex */
public class r implements tf1.l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        m2.j("OfflineHandleAuthResponse", "autoAuth: %s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        ((t0) t0.f344539d).B(new q(this));
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
