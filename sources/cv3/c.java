package cv3;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import au3.k;
import bv3.m;
import bv3.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import ot3.o;
import pw3.l0;
import rg0.j1;
import tw4.u7;

/* loaded from: classes4.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final Context f206432d;

    /* renamed from: e */
    public i1 f206433e;

    /* renamed from: f */
    public r3 f206434f;

    /* renamed from: g */
    public View f206435g;

    /* renamed from: h */
    public ImageView f206436h;

    /* renamed from: i */
    public TextView f206437i;

    /* renamed from: m */
    public TextView f206438m;

    /* renamed from: n */
    public TextView f206439n;

    /* renamed from: o */
    public TextView f206440o;

    /* renamed from: p */
    public Button f206441p;

    /* renamed from: q */
    public String f206442q;

    /* renamed from: r */
    public String f206443r;

    /* renamed from: s */
    public String f206444s;

    /* renamed from: t */
    public uq3.a f206445t;

    /* renamed from: u */
    public final int f206446u;

    /* renamed from: v */
    public k f206447v;

    /* renamed from: w */
    public AdClickActionInfo f206448w;

    public c(Context context, int i16) {
        this.f206432d = context;
        this.f206446u = i16;
    }

    public static void a(c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        r3 r3Var = cVar.f206434f;
        if (r3Var != null && r3Var.isShowing()) {
            cVar.f206434f.dismiss();
            m2.j("ADAppointment.ADAppointmentHalfScreenWidget", "hideProgressDlg", null);
        }
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public static /* synthetic */ uq3.a b(c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        uq3.a aVar = cVar.f206445t;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        return aVar;
    }

    public static void c(c cVar, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showToast", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        if (!TextUtils.isEmpty(str)) {
            Context context = cVar.f206432d;
            try {
                if (z16) {
                    u7.h(context, str);
                } else {
                    u7.g(context, str);
                }
            } catch (Throwable th6) {
                m2.e("ADAppointment.ADAppointmentHalfScreenWidget", "showToast, exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("showToast", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public static /* synthetic */ k d(c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        k kVar = cVar.f206447v;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        return kVar;
    }

    public final void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", this.f206444s);
            jSONObject.put("uxinfo", this.f206443r);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f206446u == 0 ? 1 : 2);
            JSONObject jSONObject2 = new JSONObject();
            uq3.a aVar = this.f206445t;
            jSONObject2.put("appointmentId", aVar == null ? 0L : aVar.f374827a);
            jSONObject2.put("opType", i16);
            jSONObject.put("extInfo", jSONObject2);
            l0.a("timeline_ad_appointment_submit_action", jSONObject.toString());
        } catch (Throwable th6) {
            m2.e("ADAppointment.ADAppointmentHalfScreenWidget", "doCancelReport, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        i1 i1Var = this.f206433e;
        if (i1Var != null && i1Var.i()) {
            this.f206433e.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public void g(k kVar, AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setActionBtnParam", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        this.f206447v = kVar;
        this.f206448w = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setActionBtnParam", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public void h(String str, String str2, uq3.a aVar, String str3) {
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        if (TextUtils.isEmpty(str2) || aVar == null) {
            m2.e("ADAppointment.ADAppointmentHalfScreenWidget", "showBottomSheet err, uxinfo=" + str2 + ", info=" + aVar, null);
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            return;
        }
        m2.j("ADAppointment.ADAppointmentHalfScreenWidget", "showBottomSheet, status=" + str3 + ", appointmentId=" + aVar.f374827a + ", uxInfo=" + str2, null);
        this.f206443r = str2;
        this.f206444s = str;
        this.f206445t = aVar;
        this.f206442q = str3;
        if (this.f206433e == null) {
            SnsMethodCalculate.markStartTimeMs("initBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            Context context = this.f206432d;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cf, (ViewGroup) null);
            this.f206435g = viewInflate;
            this.f206436h = (ImageView) viewInflate.findViewById(R.id.a_4);
            this.f206437i = (TextView) viewInflate.findViewById(R.id.kbq);
            this.f206438m = (TextView) viewInflate.findViewById(R.id.odf);
            this.f206439n = (TextView) viewInflate.findViewById(R.id.ci2);
            this.f206440o = (TextView) viewInflate.findViewById(R.id.cut);
            viewInflate.findViewById(R.id.close_icon).setOnClickListener(this);
            Button button = (Button) viewInflate.findViewById(R.id.azj);
            this.f206441p = button;
            button.setOnClickListener(this);
            SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            this.f206437i.setText(this.f206445t.f374828b);
            this.f206438m.setText(this.f206445t.f374830d);
            this.f206439n.setText(this.f206445t.f374831e);
            this.f206440o.setText(this.f206445t.f374832f);
            int i16 = this.f206446u;
            if (i16 != 0 && i16 != 1) {
                this.f206441p.setText(this.f206445t.f374833g);
            } else if ("0".equals(this.f206442q)) {
                this.f206441p.setText(this.f206445t.f374833g);
                this.f206441p.setEnabled(true);
            } else if ("1".equals(this.f206442q)) {
                this.f206441p.setText(this.f206445t.f374834h);
                this.f206441p.setEnabled(true);
                this.f206441p.setBackgroundResource(R.drawable.jy);
                this.f206441p.setTextColor(context.getResources().getColor(R.color.aax));
            } else if ("1000".equals(this.f206442q)) {
                this.f206441p.setText(this.f206445t.f374841o);
                this.f206441p.setEnabled(false);
            }
            if (a3.q()) {
                m.a(this.f206445t.f374829c, this.f206436h);
            } else {
                z.c(this.f206445t.f374829c, this.f206436h);
            }
            SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
            i1 i1Var = new i1(context, true, 0);
            this.f206433e = i1Var;
            i1Var.r(this.f206435g, true);
            i1 i1Var2 = this.f206433e;
            i1Var2.M1 = true;
            i1Var2.e(true);
            if (i16 == 2) {
                this.f206433e.O1 = true;
            }
            SnsMethodCalculate.markEndTimeMs("initBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        }
        if (!this.f206433e.i()) {
            this.f206433e.u();
        }
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        Context context = this.f206432d;
        String string = context.getString(R.string.zq);
        if (this.f206434f == null) {
            this.f206434f = r3.d(context, string, true, 0, null);
        }
        if (!this.f206434f.isShowing()) {
            this.f206434f.show();
        }
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/ADAppointmentHalfScreenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        if (id6 == R.id.close_icon) {
            f();
        } else if (id6 == R.id.azj) {
            int i16 = this.f206446u;
            if (i16 == 0 || i16 == 1) {
                f();
                if ("0".equals(this.f206442q)) {
                    i();
                    String str = this.f206444s;
                    String str2 = this.f206443r;
                    long j16 = this.f206445t.f374827a;
                    a aVar = new a(this);
                    HashMap map = nr3.d.f313585a;
                    SnsMethodCalculate.markStartTimeMs("doAppointment", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
                    m2.j("ADAppointment.AdAppointmentHelper", "doAppointment, id=" + j16 + ", snsId=" + str + ", uxInfo=" + str2, null);
                    o oVar = new o(str2, j16, 0);
                    j1.d().a(5159, new nr3.c(str, j16, 0, aVar));
                    j1.d().g(oVar);
                    SnsMethodCalculate.markEndTimeMs("doAppointment", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
                    e(0);
                } else {
                    i();
                    String str3 = this.f206444s;
                    String str4 = this.f206443r;
                    long j17 = this.f206445t.f374827a;
                    b bVar = new b(this);
                    HashMap map2 = nr3.d.f313585a;
                    SnsMethodCalculate.markStartTimeMs("cancelAppointment", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
                    m2.j("ADAppointment.AdAppointmentHelper", "cancelAppointment, id=" + j17 + ", snsId=" + str3 + ", uxInfo=" + str4, null);
                    o oVar2 = new o(str4, j17, 1);
                    j1.d().a(5159, new nr3.c(str3, j17, 1, bVar));
                    j1.d().g(oVar2);
                    SnsMethodCalculate.markEndTimeMs("cancelAppointment", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
                    e(1);
                }
            } else {
                f();
            }
        }
        try {
            Context context = this.f206432d;
            if (context instanceof SnsAdNativeLandingPagesUI) {
                ka.f((SnsAdNativeLandingPagesUI) context);
            }
        } catch (Throwable unused) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/ADAppointmentHalfScreenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
    }
}
