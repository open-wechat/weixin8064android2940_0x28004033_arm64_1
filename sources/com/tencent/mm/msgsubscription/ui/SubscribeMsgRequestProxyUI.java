package com.tencent.mm.msgsubscription.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pw0.r;
import pw0.s;
import rg0.a2;
import tw4.a;
import tw4.e1;
import uw0.p1;
import uw0.q1;
import uw0.r1;
import uw0.s1;
import uw0.t1;
import uw0.u1;
import uw0.v1;
import uw0.w1;
import uw0.x1;
import uw0.y1;
import uw0.z1;
import wd1.c0;

@a2
@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/msgsubscription/ui/SubscribeMsgRequestProxyUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SubscribeMsgRequestProxyUI extends MMActivity {

    /* renamed from: v */
    public static final /* synthetic */ int f67752v = 0;

    /* renamed from: e */
    public c0 f67753e;

    /* renamed from: f */
    public r3 f67754f;

    /* renamed from: g */
    public r f67755g;

    /* renamed from: h */
    public int f67756h;

    /* renamed from: i */
    public final g f67757i = h.a(new x1(this));

    /* renamed from: m */
    public final g f67758m = h.a(new s1(this));

    /* renamed from: n */
    public final g f67759n = h.a(new r1(this));

    /* renamed from: o */
    public final g f67760o = h.a(new q1(this));

    /* renamed from: p */
    public final g f67761p = h.a(new uw0.a2(this));

    /* renamed from: q */
    public final g f67762q = h.a(new z1(this));

    /* renamed from: r */
    public final g f67763r = h.a(new t1(this));

    /* renamed from: s */
    public final g f67764s = h.a(new w1(this));

    /* renamed from: t */
    public final g f67765t = h.a(new u1(this));

    /* renamed from: u */
    public final y1 f67766u = new y1(this);

    public static void K6(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI, int i16, String str, boolean z16, Bundle bundle, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        if ((i17 & 8) != 0) {
            bundle = null;
        }
        ((Boolean) ((n) subscribeMsgRequestProxyUI.f67764s).getValue()).booleanValue();
        if (!((Boolean) ((n) subscribeMsgRequestProxyUI.f67764s).getValue()).booleanValue()) {
            r3 r3Var = subscribeMsgRequestProxyUI.f67754f;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (z16) {
                subscribeMsgRequestProxyUI.getContentView().postDelayed(new v1(subscribeMsgRequestProxyUI), 300L);
                return;
            } else {
                subscribeMsgRequestProxyUI.finish();
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("key_result_err_code", i16);
        intent.putExtra("key_result_err_msg", str);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        subscribeMsgRequestProxyUI.setResult(-1, intent);
        r3 r3Var2 = subscribeMsgRequestProxyUI.f67754f;
        if (r3Var2 != null) {
            r3Var2.dismiss();
        }
        if (z16) {
            subscribeMsgRequestProxyUI.getContentView().postDelayed(new v1(subscribeMsgRequestProxyUI), 300L);
        } else {
            subscribeMsgRequestProxyUI.finish();
        }
    }

    public final int L6() {
        return ((Number) ((n) this.f67760o).getValue()).intValue();
    }

    public final String M6() {
        return (String) ((n) this.f67758m).getValue();
    }

    public final int N6() {
        return ((Number) ((n) this.f67757i).getValue()).intValue();
    }

    public final void O6(boolean z16) {
        K6(this, 10005, "user cancel", z16, null, 8, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i16 = this.f67756h;
        s sVar = s.f331221a;
        if (i16 == 3 || i16 == 1) {
            r3 r3Var = this.f67754f;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            s.f331221a.a(this.f67755g);
            O6(false);
            return;
        }
        if (!(i16 == 2)) {
            s.f331221a.a(this.f67755g);
            O6(false);
            return;
        }
        c0 c0Var = this.f67753e;
        if (c0Var != null && c0Var.e()) {
            return;
        }
        s.f331221a.a(this.f67755g);
        O6(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        r rVar;
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.f67754f = e1.P(this, "", getResources().getString(R.string.gga), false, false, null);
        int iN6 = N6();
        g gVar = this.f67765t;
        g gVar2 = this.f67759n;
        if (iN6 == 1) {
            rVar = new r(new WeakReference(getContext()), L6(), M6(), (String) ((n) gVar2).getValue(), (String) ((n) this.f67762q).getValue(), (String) ((n) this.f67763r).getValue(), (String) ((n) gVar).getValue(), this.f67766u);
        } else if (N6() == 2) {
            WeakReference weakReference = new WeakReference(getContext());
            int iL6 = L6();
            String bizAppId = (String) ((n) gVar2).getValue();
            Object value = ((n) this.f67761p).getValue();
            o.f(value, "getValue(...)");
            String extInfo = (String) ((n) gVar).getValue();
            y1 y1Var = this.f67766u;
            o.g(bizAppId, "bizAppId");
            o.g(extInfo, "extInfo");
            rVar = new r(weakReference, iL6, "", bizAppId, "", "", extInfo, y1Var);
            ArrayList arrayList = rVar.f331211j;
            arrayList.clear();
            arrayList.addAll((ArrayList) value);
            arrayList.size();
        } else {
            m2.j("MicroMsg.SubscribeMsgRequestProxyUI", "requestSubscribeMessage scene invalid: " + N6(), null);
            rVar = null;
        }
        this.f67755g = rVar;
        if (rVar != null) {
            rVar.f331219r = N6();
            int iL62 = L6();
            s sVar = s.f331221a;
            if (iL62 == 3 || iL62 == 1) {
                rVar.c();
            } else {
                if (L6() == 2) {
                    rVar.c();
                }
            }
        }
        this.f67756h = L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r3 r3Var = this.f67754f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        r rVar = this.f67755g;
        if (rVar != null) {
            m2.j("MicroMsg.BrandSubscribeMsgRequestController", "release", null);
            g0 g0Var = rVar.f331212k;
            if (g0Var != null) {
                g0Var.dismiss();
            }
            p1 p1Var = rVar.f331213l;
            if (p1Var != null) {
                p1Var.dismiss();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().setStatusBarColor(getResources().getColor(R.color.a9e));
        setNavigationbarColor(getResources().getColor(R.color.b));
    }
}
