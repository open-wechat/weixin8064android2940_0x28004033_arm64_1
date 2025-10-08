package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class pd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ sd f187947d;

    public pd(sd sdVar) {
        this.f187947d = sdVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        boolean z16 = false;
        sd sdVar = this.f187947d;
        if (itemId == 1) {
            if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                Activity activityG = sdVar.f186947d.g();
                ((g70.f) jVar).getClass();
                if (pp4.u.d(activityG, "android.permission.ACCESS_FINE_LOCATION", true)) {
                    h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
                    Activity activityG2 = sdVar.f186947d.g();
                    ((g70.f) jVar2).getClass();
                    if (pp4.u.d(activityG2, "android.permission.ACCESS_COARSE_LOCATION", true)) {
                        z16 = true;
                    }
                }
                if (!z16) {
                    if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                        c01.b.c(sdVar.f186947d.g(), sdVar.f186947d.q().getString(R.string.gh2, com.tencent.mm.sdk.platformtools.k2.d()), 30763, true);
                        return;
                    }
                    ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                    pp4.u.l(sdVar.f186947d.g(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 67);
                    return;
                }
                if (ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(sdVar.f186947d.g()) && ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c()) {
                    ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).d(sdVar.f186947d.g());
                    return;
                }
            } else {
                if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(sdVar.f186947d.g(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 67, null, null)) {
                    return;
                }
                if (ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(sdVar.f186947d.g()) && ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c()) {
                    ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).d(sdVar.f186947d.g());
                    return;
                }
            }
            sdVar.j0();
            return;
        }
        if (itemId != 2) {
            return;
        }
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            h70.j jVar3 = (h70.j) bv4.n0.c(h70.j.class);
            Activity activityG3 = sdVar.f186947d.g();
            ((g70.f) jVar3).getClass();
            if (pp4.u.d(activityG3, "android.permission.ACCESS_FINE_LOCATION", true)) {
                h70.j jVar4 = (h70.j) bv4.n0.c(h70.j.class);
                Activity activityG4 = sdVar.f186947d.g();
                ((g70.f) jVar4).getClass();
                if (pp4.u.d(activityG4, "android.permission.ACCESS_COARSE_LOCATION", true)) {
                    z16 = true;
                }
            }
            if (!z16) {
                if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                    c01.b.c(sdVar.f186947d.g(), sdVar.f186947d.q().getString(R.string.gh2, com.tencent.mm.sdk.platformtools.k2.d()), 30762, true);
                    return;
                }
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                pp4.u.l(sdVar.f186947d.g(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 68);
                return;
            }
            if (ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(sdVar.f186947d.g()) && ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c()) {
                ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).d(sdVar.f186947d.g());
                return;
            }
        } else {
            if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(sdVar.f186947d.g(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 68, null, null)) {
                return;
            }
            if (ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(sdVar.f186947d.g()) && ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).c()) {
                ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).d(sdVar.f186947d.g());
                return;
            }
        }
        sdVar.k0();
    }
}
