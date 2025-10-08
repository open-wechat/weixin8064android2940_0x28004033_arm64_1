package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import kotlin.Metadata;
import nt0.kc;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/AuthorizationRequestUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AuthorizationRequestUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f162910e = oh5.h.a(new f0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f162911f = oh5.h.a(new w(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f162912g = oh5.h.a(new y(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f162913h = oh5.h.a(new x(this));

    /* renamed from: i, reason: collision with root package name */
    public boolean f162914i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f162915m;

    public final void K6() {
        if (this.f162914i) {
            return;
        }
        this.f162914i = true;
        int intExtra = getIntent().getIntExtra("intent_extra_type", Integer.MAX_VALUE);
        String stringExtra = getIntent().getStringExtra("intent_extra_key");
        boolean z16 = ((l44.a0) bv4.n0.c(l44.a0.class)).Id(intExtra, stringExtra) && this.f162915m;
        oh5.g gVar = m44.c.f302471a;
        if (stringExtra == null) {
            return;
        }
        String str = intExtra + '#' + stringExtra;
        oh5.g gVar2 = m44.c.f302471a;
        l44.z zVar = (l44.z) ((Map) ((oh5.n) gVar2).getValue()).get(str);
        if (zVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AuthorizationReqCallbackMgr", "callback bizType:" + intExtra + " bizKey:" + stringExtra + " canGoOn:" + z16, null);
            ah0.v.K("AuthorizationReqCallbackMgr", true, new m44.a(zVar, intExtra, stringExtra, z16));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cy7;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 101 && i17 == -1) {
            l44.e0 e0Var = new l44.e0();
            e0Var.field_businessType = getIntent().getIntExtra("intent_extra_type", Integer.MAX_VALUE);
            e0Var.field_businessKey = getIntent().getStringExtra("intent_extra_key");
            com.tencent.mm.storage.d3 d3VarHd = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
            e0Var.field_guardianUserName = d3VarHd != null ? d3VarHd.h1() : null;
            e0Var.field_wardUserName = nt0.w1.s();
            e0Var.field_time = kc.c();
            n44.j.f308728a.a().replace(e0Var);
            ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
            this.f162915m = true;
            setResult(-1);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new z(this));
        boolean booleanExtra = getIntent().getBooleanExtra("intent_extra_can_auth", true);
        oh5.g gVar = this.f162913h;
        oh5.g gVar2 = this.f162912g;
        if (booleanExtra) {
            ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(0);
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
        } else {
            ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(8);
        }
        ((RelativeLayout) ((oh5.n) this.f162910e).getValue()).setOnClickListener(new a0(this));
        if (((l44.a0) bv4.n0.c(l44.a0.class)).Hd() != null) {
            RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) this.f162911f).getValue();
            relativeLayout.setOnClickListener(new d0(relativeLayout, this));
            relativeLayout.setVisibility(0);
        }
        ((Button) findViewById(R.id.f40426bz2)).setOnClickListener(new e0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AuthorizationRequestUI", "onDestroy hadCallback:" + this.f162914i, null);
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AuthorizationRequestUI", "onStop isFinishing:" + isFinishing(), null);
        if (isFinishing()) {
            K6();
        }
    }
}
