package com.tencent.mm.ui.tools;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.plugin.account.ui.DisasterUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class NewTaskUI extends MMBaseActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m, reason: collision with root package name */
    public static NewTaskUI f196890m;

    /* renamed from: f, reason: collision with root package name */
    public SecurityImage f196891f = null;

    /* renamed from: g, reason: collision with root package name */
    public final c4 f196892g = new c4();

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f196893h = null;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f196894i = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.tools.NewTaskUI.1
        {
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/tools/NewTaskUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/tools/NewTaskUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "onCreate :%d", Integer.valueOf(hashCode()));
        setContentView(R.layout.f44261j3);
        nt0.n8.e().a(701, this);
        nt0.n8.e().a(252, this);
        f196890m = this;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(0, "", "", "");
        nt0.n8.e().g(v0Var);
        this.f196893h = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.gic), true, true, new e6(this, v0Var));
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "onDestroy :%d", Integer.valueOf(hashCode()));
        if (equals(f196890m)) {
            f196890m = null;
        }
        ProgressDialog progressDialog = this.f196893h;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f196893h.dismiss();
        }
        SecurityImage securityImage = this.f196891f;
        if (securityImage != null && (g0Var = securityImage.f185604n) != null) {
            g0Var.dismiss();
            securityImage.f185604n = null;
        }
        nt0.n8.e().s(701, this);
        nt0.n8.e().s(252, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f196894i.dead();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f196894i.alive();
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "onSceneEnd :%d  [%d,%d,%s]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f196893h;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f196893h.dismiss();
        }
        if (i16 == 4 && i17 == -3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "summerauth MM_ERR_PASSWORD need kick out acc ready[%b]", Boolean.valueOf(rg0.j1.a()));
            if (com.tencent.mm.plugin.account.ui.d.a(f196890m, i16, i17, new Intent().setClass(f196890m, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str)) {
                return;
            }
        }
        if (i16 != 4 || (i17 != -6 && i17 != -311 && i17 != -310)) {
            f196890m = null;
            finish();
            return;
        }
        boolean z16 = n1Var instanceof com.tencent.mm.modelsimple.v0;
        c4 c4Var = this.f196892g;
        if (z16) {
            com.tencent.mm.modelsimple.v0 v0Var = (com.tencent.mm.modelsimple.v0) n1Var;
            c4Var.f197062e = v0Var.Q();
            c4Var.f197061d = v0Var.N();
            c4Var.f197059b = v0Var.P();
            c4Var.f197060c = v0Var.O();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", "onSceneEnd dkwt imgSid:" + c4Var.f197059b + " img len" + c4Var.f197061d.length + " " + eo.k.c(), null);
        }
        if (this.f196891f == null) {
            c4 c4Var2 = this.f196892g;
            this.f196891f = rw4.j.a(this, R.string.hxl, c4Var2.f197062e, c4Var2.f197061d, c4Var2.f197059b, c4Var2.f197060c, new g6(this), new h6(this), new i6(this), c4Var2);
        } else {
            String str2 = c4Var.f197059b;
            int length = c4Var.f197061d.length;
            eo.k.c();
            this.f196891f.b(c4Var.f197062e, c4Var.f197061d, c4Var.f197059b, c4Var.f197060c);
        }
    }
}
