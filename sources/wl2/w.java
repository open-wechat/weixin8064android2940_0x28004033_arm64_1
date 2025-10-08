package wl2;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.zk;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import g32.z5;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import oe2.s4;
import org.json.JSONObject;
import pp2.k9;
import rg0.j1;
import wq4.ku2;
import xm2.j7;

/* loaded from: classes2.dex */
public final class w extends UIComponent {

    /* renamed from: d */
    public final String f393448d;

    /* renamed from: e */
    public ku2 f393449e;

    /* renamed from: f */
    public q f393450f;

    /* renamed from: g */
    public TextView f393451g;

    /* renamed from: h */
    public int f393452h;

    /* renamed from: i */
    public boolean f393453i;

    /* renamed from: m */
    public int f393454m;

    /* renamed from: n */
    public boolean f393455n;

    /* renamed from: o */
    public s4 f393456o;

    /* renamed from: p */
    public int f393457p;

    /* renamed from: q */
    public zk f393458q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393448d = "Finder.WxaAdUIC";
        this.f393452h = 15;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        j7 j7Var;
        ia0 ia0Var;
        if (!(this.f393449e != null) || this.f393453i) {
            return super.onBackPressed();
        }
        zk zkVar = this.f393458q;
        if (zkVar != null && (j7Var = zkVar.f101378o) != null && (ia0Var = j7Var.f424994h) != null) {
            ((FinderVideoRecycler) ia0Var).P3(a3.f181960a);
        }
        r1 r1Var = new r1(getContext());
        r1Var.g(getResources().getString(R.string.cjs));
        r1Var.n(getResources().getString(R.string.sq));
        r1Var.l(t.f393445a);
        r1Var.j(getResources().getString(R.string.cmj));
        r1Var.i(new u(this));
        r1Var.e(new v(this));
        r1Var.o();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        h42.c cVarO0;
        View viewFindViewById = findViewById(R.id.ggn);
        if (this.f393449e != null) {
            WeImageView weImageView = (WeImageView) viewFindViewById.findViewById(R.id.aa4);
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_close);
            }
            if (weImageView != null) {
                weImageView.setIconColor(getResources().getColor(R.color.ud));
            }
            weImageView.getLayoutParams().width = (int) getResources().getDimension(R.dimen.cz);
            weImageView.getLayoutParams().height = (int) getResources().getDimension(R.dimen.cz);
            View viewFindViewById2 = findViewById(R.id.ggl);
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/sharerel/WxaAdUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            LayoutInflater layoutInflaterB = ad.b(getContext());
            View decorView = getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            layoutInflaterB.inflate(R.layout.adx, (ViewGroup) decorView, true);
            View viewFindViewById3 = findViewById(R.id.jr);
            this.f393451g = (TextView) viewFindViewById3.findViewById(R.id.js);
            viewFindViewById3.setPadding(0, nk.h(getActivity()), 0, 0);
            ah0.v.V(new s(this));
            ku2 ku2Var = this.f393449e;
            if (ku2Var != null) {
                q qVar = new q(getContext(), ku2Var);
                this.f393450f = qVar;
                ku2 ku2Var2 = qVar.f393434b;
                qVar.f393438f = kc.c();
                try {
                    String string = ku2Var2.getString(5);
                    if (string == null) {
                        string = "";
                    }
                    JSONObject jSONObject = new JSONObject(string);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weapp_extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObject.put("report_type", 1);
                    jSONObject.put("report_link", ku2Var2.getString(3));
                    jSONObject.put("viewable", false);
                    jSONObject.put("exposure_type", 0);
                    jSONObjectOptJSONObject.put("exp_time", qVar.f393438f);
                    jSONObjectOptJSONObject.put("clk_time", 0);
                    jSONObject.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    j1.d().g(new z5(1, string2));
                } catch (Throwable th6) {
                    m2.n(qVar.f393435c, th6, "reportExpose", new Object[0]);
                }
                Activity context = getContext();
                q qVar2 = this.f393450f;
                kotlin.jvm.internal.o.d(qVar2);
                new o(context, viewFindViewById3, ku2Var, qVar2);
            }
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            if (jzVar == null || (cVarO0 = k9.O0(jzVar, 0, 1, null)) == null) {
                return;
            }
            cVarO0.a(new r(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        ku2 ku2Var = new ku2();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_MINI_APP_AD_FLOW_INFO");
        if (byteArrayExtra == null) {
            ku2Var = null;
        } else {
            try {
                ku2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f393449e = ku2Var;
        if (ku2Var != null) {
            if (ku2Var.getInteger(10) > 0) {
                this.f393452h = ku2Var.getInteger(10);
            } else {
                this.f393452h = 15;
            }
        }
    }
}
