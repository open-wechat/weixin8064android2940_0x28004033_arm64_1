package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

@p55.d(0)
/* loaded from: classes.dex */
public class LoginSelectUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f69106f = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f69107e;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.f45272bt1;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50417b0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        vz0.y yVar = vz0.z.f387276a;
        if (!oj.A()) {
            super.onBackPressed();
            return;
        }
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        intentB.putExtra("can_finish", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginSelectUI", "onBackPressed", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginSelectUI", "onBackPressed", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setNavigationbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.aaw);
        if (getListView() != null) {
            getListView().setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getListView().getLayoutParams();
            layoutParams.width = lk.e(getContext(), R.dimen.d_);
            getListView().setLayoutParams(layoutParams);
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f69107e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("phone_and_pad", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f69107e).notifyDataSetChanged();
        us4.i.d(new LifecycleScope("aspad", this, 1), null, new nt0.f1(new nt0.g1() { // from class: com.tencent.mm.plugin.account.ui.LoginSelectUI$$a
            @Override // nt0.g1
            public final void a(boolean z16) {
                final LoginSelectUI loginSelectUI = this.f69108a;
                int i16 = LoginSelectUI.f69106f;
                loginSelectUI.getClass();
                if (z16) {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.account.ui.LoginSelectUI$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            LoginSelectUI loginSelectUI2 = loginSelectUI;
                            ((com.tencent.mm.ui.base.preference.h0) loginSelectUI2.f69107e).m("phone_and_pad", false);
                            ((com.tencent.mm.ui.base.preference.h0) loginSelectUI2.f69107e).notifyDataSetChanged();
                        }
                    });
                }
            }
        }, Build.BRAND.toLowerCase(), vn.w0.m() + Build.CPU_ABI, null), 1, null);
        if (oj.Q()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f69107e).h("phone_and_pad").S(getResources().getString(R.string.fe8));
            ((com.tencent.mm.ui.base.preference.h0) this.f69107e).h("only_pad").S(getResources().getString(R.string.fe9));
        }
        vz0.y yVar = vz0.z.f387276a;
        if (oj.A()) {
            setBackBtnVisible(false);
        } else {
            setBackBtn(new x5(this));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("phone_and_pad")) {
            oq4.l.h(this, "login_exdevice", ".ui.LoginAsExDeviceUI");
            overridePendingTransition(R.anim.f34657c4, R.anim.f34573p);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.I(1570L, 1L);
        } else if (str.equals("only_pad")) {
            Intent intent = new Intent(this, (Class<?>) MobileInputUI.class);
            intent.putExtra("mobile_input_purpose", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginSelectUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginSelectUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.I(1570L, 0L);
        }
        return false;
    }
}
