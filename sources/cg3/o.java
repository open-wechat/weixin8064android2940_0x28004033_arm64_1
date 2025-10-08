package cg3;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Arrays;
import nt0.x1;
import p53.u0;
import wq4.ir3;
import wq4.jr3;
import wq4.kr3;
import wq4.lr3;
import yy0.t1;

/* loaded from: classes4.dex */
public final class o extends UIComponent implements x {

    /* renamed from: m */
    public static jr3 f23687m;

    /* renamed from: d */
    public int f23688d;

    /* renamed from: e */
    public String f23689e;

    /* renamed from: f */
    public String f23690f;

    /* renamed from: g */
    public String f23691g;

    /* renamed from: h */
    public final oh5.g f23692h;

    /* renamed from: i */
    public r3 f23693i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f23692h = oh5.h.a(new m(activity));
    }

    public final NewBizInfoSettingUI B3() {
        return (NewBizInfoSettingUI) ((oh5.n) this.f23692h).getValue();
    }

    public final void C3(boolean z16, com.tencent.mm.ui.base.preference.r rVar) throws Resources.NotFoundException {
        if (!z16) {
            if (rVar != null) {
                ((h0) rVar).w("preference_key_tip");
            }
            if (rVar != null) {
                ((h0) rVar).notifyDataSetChanged();
                return;
            }
            return;
        }
        Preference preference = new Preference(getContext());
        preference.f186195v = false;
        preference.J("preference_key_tip");
        preference.G = R.layout.eb;
        String string = getContext().getResources().getString(R.string.bc7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.f23689e}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        preference.S(str);
        if (rVar != null) {
            ((h0) rVar).w("preference_key_tip");
        }
        if (rVar != null) {
            ((h0) rVar).d(preference, -1);
        }
        if (rVar != null) {
            ((h0) rVar).notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        m2.j("NewBizInfoSettingJsApiUIC", "create", null);
        if (!B3().f145121f.u2()) {
            ((h0) B3().f145120e).t();
        }
        if (B3().f145122g != null && !t1.b(B3().f145122g.field_appId)) {
            this.f23691g = B3().f145122g.field_appId;
        }
        this.f23690f = getIntent().getStringExtra("Contact_User");
        String stringExtra = getIntent().getStringExtra("Contact_Nick");
        this.f23689e = stringExtra;
        if (stringExtra == null) {
            u0 u0Var = (u0) n0.c(u0.class);
            String str = this.f23690f;
            ((o53.a) u0Var).getClass();
            this.f23689e = x1.c(str);
        }
        String str2 = this.f23690f;
        ir3 ir3Var = new ir3();
        ir3Var.f401820d = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ir3Var;
        lVar.f66575b = new jr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-getalluseuserinfo";
        lVar.f66577d = 4975;
        zt0.c cVar = zt0.d.f447376a;
        e eVar = new e(cVar.a(lVar.a()));
        String str3 = this.f23690f;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        kr3 kr3Var = new kr3();
        kr3Var.f403392d = str3;
        kr3Var.f403393e = iCurrentTimeMillis;
        kr3Var.f403394f = 10;
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = kr3Var;
        lVar2.f66575b = new lr3();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/jsapi-getbizuseuserinforecordlist";
        lVar2.f66577d = 1850;
        h hVar = new h(cVar.a(lVar2.a()));
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        us4.i.d(((mb3.b) c1VarA).B3(), null, new l(eVar, hVar, this, null), 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        m2.j("NewBizInfoSettingJsApiUIC", "finish", null);
        f23687m = null;
    }
}
