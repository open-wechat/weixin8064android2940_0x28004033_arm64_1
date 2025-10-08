package com.tencent.mm.ui.conversation;

import android.widget.ListView;
import com.tencent.mm.repairer.config.global.RepairerConfigPreloadConvItem;

/* loaded from: classes7.dex */
public class na {

    /* renamed from: a, reason: collision with root package name */
    public ListView f195007a;

    /* renamed from: b, reason: collision with root package name */
    public r3 f195008b;

    /* renamed from: c, reason: collision with root package name */
    public o5 f195009c;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f195011e;

    /* renamed from: f, reason: collision with root package name */
    public Runnable f195012f;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f195014h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.b0 f195015i;

    /* renamed from: d, reason: collision with root package name */
    public boolean f195010d = false;

    /* renamed from: g, reason: collision with root package name */
    public int f195013g = -1;

    public na() {
        this.f195014h = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigPreloadConvItem()) == 1;
        this.f195015i = new com.tencent.mm.pluginsdk.ui.b0(new ka(this));
    }

    public static void a(na naVar, int i16) {
        naVar.getClass();
        if (i16 < 0) {
            i16 = 300;
        }
        naVar.b();
        if (naVar.f195011e == null) {
            naVar.f195011e = new com.tencent.mm.sdk.platformtools.q3("pre load mainui avatar");
        }
        naVar.f195010d = false;
        com.tencent.mm.sdk.platformtools.q3 q3Var = naVar.f195011e;
        ma maVar = new ma(naVar);
        naVar.f195012f = maVar;
        q3Var.postDelayed(maVar, i16);
    }

    public final void b() {
        Runnable runnable;
        if (!this.f195010d) {
            this.f195010d = true;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f195011e;
        if (q3Var != null && (runnable = this.f195012f) != null) {
            q3Var.removeCallbacks(runnable);
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var2 = this.f195011e;
        if (q3Var2 != null) {
            q3Var2.quit();
            this.f195011e = null;
        }
    }
}
