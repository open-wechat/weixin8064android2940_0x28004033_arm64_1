package sz0;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSafeDeviceNameEvent;
import com.tencent.mm.autogen.events.GetSafeDeviceTypeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import wq4.vg;

/* loaded from: classes7.dex */
public class m1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public MMActivity f359752d;

    /* renamed from: f */
    public String f359754f;

    /* renamed from: h */
    public final k1 f359756h;

    /* renamed from: i */
    public rz0.d1 f359757i;

    /* renamed from: m */
    public rz0.d1 f359758m;

    /* renamed from: p */
    public final l1 f359761p;

    /* renamed from: e */
    public boolean f359753e = false;

    /* renamed from: g */
    public r3 f359755g = null;

    /* renamed from: n */
    public boolean f359759n = true;

    /* renamed from: o */
    public String f359760o = "";

    public m1(l1 l1Var, MMActivity mMActivity, k1 k1Var) {
        this.f359761p = l1Var;
        this.f359752d = mMActivity;
        this.f359756h = k1Var;
        zz0.a aVar = (zz0.a) com.tencent.mm.sdk.event.q.f181913a.a(zz0.a.class);
        MMActivity lifecycleOwner = this.f359752d;
        g1 g1Var = new g1(this);
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        aVar.f181879d.observe(lifecycleOwner, g1Var);
    }

    public final void a(int i16, Bundle bundle) {
        l1 l1Var = l1.BINDMOBILE;
        l1 l1Var2 = this.f359761p;
        if (l1Var2 == l1Var || l1Var2 == l1.CHANGEMOBILE) {
            rg0.j1.d().s(132, this);
        }
        if (!x8.K0(this.f359760o)) {
            bundle.putString("policyTicket", this.f359760o);
        }
        k1 k1Var = this.f359756h;
        if (k1Var != null) {
            k1Var.a(i16, bundle);
        }
    }

    public void b() {
        rg0.j1.d().s(132, this);
        this.f359752d = null;
        this.f359753e = true;
        r3 r3Var = this.f359755g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    public final void c() {
        String str = this.f359760o;
        l1 l1Var = this.f359761p;
        m2.j("MicroMsg.SmsBindMobileObserver", "sendGetVerifyReq %s policyTicket:%s", l1Var, str);
        l1 l1Var2 = l1.BINDMOBILE;
        l1 l1Var3 = l1.CHANGEMOBILE;
        if (l1Var == l1Var2 || l1Var == l1Var3) {
            rz0.d1 d1Var = new rz0.d1(this.f359754f, l1Var == l1Var3 ? 18 : 1, "", 0, "");
            this.f359758m = d1Var;
            ((vg) d1Var.f350912d.f66620a.f66594a).D = this.f359760o;
            rg0.j1.d().g(this.f359758m);
        }
    }

    public void d(String str) {
        l1 l1Var = l1.BINDMOBILE;
        l1 l1Var2 = this.f359761p;
        if (l1Var2 == l1Var || l1Var2 == l1.CHANGEMOBILE) {
            rg0.j1.d().a(132, this);
        }
        this.f359754f = str;
        this.f359753e = false;
        c();
        r3 r3Var = this.f359755g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        MMActivity mMActivity = this.f359752d;
        this.f359755g = tw4.e1.P(mMActivity, "", mMActivity.getString(R.string.yb), false, true, new h1(this));
    }

    public void e(String str, String str2, int i16, String str3) {
        m2.j("MicroMsg.SmsBindMobileObserver", "start send verify sms %s %s %s", str, str2, Integer.valueOf(i16));
        if (x8.K0(this.f359754f)) {
            this.f359754f = str;
        }
        r3 r3Var = this.f359755g;
        if (r3Var != null) {
            r3Var.setCancelable(true);
        }
        l1 l1Var = l1.BINDMOBILE;
        l1 l1Var2 = l1.CHANGEMOBILE;
        l1 l1Var3 = this.f359761p;
        if (l1Var3 == l1Var || l1Var3 == l1Var2) {
            rg0.j1.d().a(132, this);
            GetSafeDeviceNameEvent getSafeDeviceNameEvent = new GetSafeDeviceNameEvent();
            getSafeDeviceNameEvent.f51754g.f213278a = this.f359752d;
            getSafeDeviceNameEvent.e();
            String str4 = getSafeDeviceNameEvent.f51755h.f213417a;
            GetSafeDeviceTypeEvent getSafeDeviceTypeEvent = new GetSafeDeviceTypeEvent();
            getSafeDeviceTypeEvent.e();
            String str5 = getSafeDeviceTypeEvent.f51756g.f213509a;
            if (l1Var3 == l1Var2 && i16 != 25) {
                i16 = 19;
            }
            this.f359753e = false;
            rz0.d1 d1Var = new rz0.d1(this.f359754f, i16, str2, 0, "", str4, str5);
            com.tencent.mm.protobuf.f fVar = d1Var.f350912d.f66620a.f66594a;
            ((vg) fVar).E = str3;
            this.f359757i = d1Var;
            ((vg) fVar).D = this.f359760o;
            rg0.j1.d().g(this.f359757i);
            r3 r3Var2 = this.f359755g;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            MMActivity mMActivity = this.f359752d;
            this.f359755g = tw4.e1.P(mMActivity, "", mMActivity.getString(R.string.ahe), false, true, new i1(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x023b  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r18, int r19, java.lang.String r20, com.tencent.mm.modelbase.n1 r21) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sz0.m1.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
