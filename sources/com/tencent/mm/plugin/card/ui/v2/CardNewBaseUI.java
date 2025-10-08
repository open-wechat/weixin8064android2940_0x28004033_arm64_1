package com.tencent.mm.plugin.card.ui.v2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v3.VipCardListUI;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import g70.f;
import h70.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n20.e;
import o20.g;
import pp4.u;
import rm1.r0;
import rm1.s0;
import rm1.t0;
import rm1.u0;
import ru0.c;
import ru0.p;
import s3.h;
import yt4.e1;
import yt4.g0;
import yt4.h0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v2/CardNewBaseUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class CardNewBaseUI extends MMActivity {

    /* renamed from: g, reason: collision with root package name */
    public boolean f89836g;

    /* renamed from: e, reason: collision with root package name */
    public float f89834e = -85.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f89835f = -1000.0f;

    /* renamed from: h, reason: collision with root package name */
    public final c f89837h = new s0(this);

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f89838i = new u0(this);

    public static /* synthetic */ void L6(CardNewBaseUI cardNewBaseUI, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFinishLocationThings");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        cardNewBaseUI.K6(i16, z16);
    }

    public abstract void K6(int i16, boolean z16);

    public final void M6() {
        m2.j("MicroMsg.CardNewBaseUI", "request location: %s", Boolean.valueOf(this.f89836g));
        if (this.f89836g) {
            ((e) ((g) n0.c(g.class))).getClass();
            p.d().i(this.f89837h, false);
            c1.e(22, 10);
            x3.i(this.f89838i, 4000L);
        }
    }

    public final void N6() {
        m2.j("MicroMsg.CardNewBaseUI", "stop location", null);
        ((e) ((g) n0.c(g.class))).getClass();
        p.d().k(this.f89837h);
        x3.l(this.f89838i);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.CardNewBaseUI", "requestCode: %s, resultCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 563) {
            M6();
            return;
        }
        if (i16 != 564) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        j jVar = (j) n0.c(j.class);
        AppCompatActivity context = getContext();
        ((f) jVar).getClass();
        this.f89836g = u.d(context, "android.permission.ACCESS_FINE_LOCATION", false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        if ((getContext() instanceof CouponAndGiftCardListV4UI) || (getContext() instanceof CardTicketListUI) || (getContext() instanceof HistoryCardListUI) || (getContext() instanceof CardInvalidTicketListUI)) {
            this.f89836g = false;
            return;
        }
        String[] strArr = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
        ((f) ((j) n0.c(j.class))).getClass();
        if (u.h(this, strArr)) {
            z16 = true;
        } else {
            for (int i16 = 0; i16 < 2; i16++) {
                String str = strArr[i16];
                long j16 = r4.G().getLong("had_show_rationale_dlg_" + str + "_69", 0L);
                long jF = u.f(str, 69);
                if (System.currentTimeMillis() - j16 < 172800000 || !(jF == 0 || h.e(this, str))) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (!z16) {
            L6(this, -2, false, 2, null);
            return;
        }
        boolean zGa = ((f) ((j) n0.c(j.class))).ga(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 69, null, getContext() instanceof VipCardListUI ? getString(R.string.aw8) : null);
        this.f89836g = zGa;
        if (zGa) {
            if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).ga(h0.LOCAION, g0.f439615z, new r0(this))) {
                return;
            }
            M6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        x3.l(this.f89838i);
        N6();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (i16 != 69) {
            super.onRequestPermissionsResult(i16, permissions, grantResults);
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            this.f89836g = true;
            M6();
        } else {
            this.f89836g = false;
            tw4.e1.B(this, getString(R.string.at7), getString(R.string.hht), getString(R.string.g6z), getString(R.string.baz), false, new t0(this), null);
            L6(this, -2, false, 2, null);
        }
    }
}
