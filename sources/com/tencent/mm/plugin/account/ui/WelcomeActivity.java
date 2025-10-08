package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
/* loaded from: classes11.dex */
public class WelcomeActivity extends MMFragmentActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f69382i = {"public_profile"};

    /* renamed from: e, reason: collision with root package name */
    public WelcomeSelectView f69383e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.mmfb.sdk.l f69384f;

    /* renamed from: g, reason: collision with root package name */
    public final ThirdAppRegisterStruct f69385g = new ThirdAppRegisterStruct();

    /* renamed from: h, reason: collision with root package name */
    public final yy0.c1 f69386h = new yy0.c1();

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "onActivityResult, requestCode:%d, resultCode:%d, data==null:%b", objArr);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        intentB.putExtra("can_finish", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeActivity", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/WelcomeActivity", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getSupportActionBar().o();
        getWindow().getDecorView().setSystemUiVisibility(1280);
        if (Build.VERSION.SDK_INT >= 26 && !com.tencent.mm.ui.y9.q()) {
            getWindow().setNavigationBarColor(getResources().getColor(R.color.f35360a1));
        }
        WelcomeSelectView welcomeSelectView = new WelcomeSelectView(this);
        this.f69383e = welcomeSelectView;
        setContentView(welcomeSelectView);
        WelcomeSelectView welcomeSelectView2 = this.f69383e;
        welcomeSelectView2.a(welcomeSelectView2.f69387d, 300L);
        welcomeSelectView2.a(welcomeSelectView2.f69390g, 300L);
        View view = welcomeSelectView2.f69387d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeSelectView", "slideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/WelcomeSelectView", "slideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        welcomeSelectView2.f69390g.setVisibility(0);
        com.tencent.mm.sdk.platformtools.x3.h(new aj(welcomeSelectView2));
        this.f69383e.f69390g.setOnClickListener(new pi(this));
        this.f69383e.f69388e.setOnClickListener(new qi(this));
        ArrayList arrayList2 = new ArrayList();
        tw4.h4 h4Var = new tw4.h4(this, 1001, 0);
        h4Var.f367663s = R.string.hvy;
        arrayList2.add(h4Var);
        tw4.h4 h4Var2 = new tw4.h4(this, 1002, 0);
        if (cv0.c.c()) {
            h4Var2.f367663s = R.string.hvx;
            arrayList2.add(h4Var2);
        }
        if (arrayList2.size() <= 1) {
            this.f69383e.f69389f.setOnClickListener(new vi(this));
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        i1Var.f198461i = new ri(this, arrayList2);
        i1Var.f198469q = new si(this);
        i1Var.f198453d = new ti(this);
        this.f69383e.f69389f.setOnClickListener(new ui(this, i1Var, arrayList2, h4Var2));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f69385g.k();
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69384f;
        if (lVar != null) {
            lVar.c(this);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f69386h.c(this, i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WelcomeSelectView welcomeSelectView = this.f69383e;
        String strO = com.tencent.mm.sdk.platformtools.k2.o(welcomeSelectView.f69391h.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), welcomeSelectView.f69391h);
        welcomeSelectView.f69390g.setText(com.tencent.mm.sdk.platformtools.k2.g(welcomeSelectView.f69391h, R.array.f34853v, R.string.f46435vs));
        if (strO != null && strO.equals("language_default")) {
            welcomeSelectView.f69390g.setText(welcomeSelectView.f69391h.getString(R.string.gi6));
        }
        welcomeSelectView.f69388e.setText(R.string.g1i);
        welcomeSelectView.f69389f.setText(R.string.g1h);
    }
}
