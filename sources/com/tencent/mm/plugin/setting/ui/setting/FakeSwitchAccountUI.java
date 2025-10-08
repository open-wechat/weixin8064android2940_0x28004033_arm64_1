package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.model.SwitchAccountModel;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@tw4.a(19)
/* loaded from: classes9.dex */
public class FakeSwitchAccountUI extends MMActivity {

    /* renamed from: q */
    public static final /* synthetic */ int f150771q = 0;

    /* renamed from: e */
    public SwitchAccountGridView f150772e;

    /* renamed from: f */
    public TextView f150773f;

    /* renamed from: g */
    public String f150774g;

    /* renamed from: h */
    public final Map f150775h = new HashMap();

    /* renamed from: i */
    public com.tencent.mm.sdk.platformtools.e4 f150776i;

    /* renamed from: m */
    public int f150777m;

    /* renamed from: n */
    public String f150778n;

    /* renamed from: o */
    public int f150779o;

    /* renamed from: p */
    public float f150780p;

    public static void K6(FakeSwitchAccountUI fakeSwitchAccountUI) {
        fakeSwitchAccountUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "jump to launcher", null);
        fakeSwitchAccountUI.f150776i.d();
        try {
            Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(fakeSwitchAccountUI.getBodyView());
            String str = com.tencent.mm.ui.r2.f196411a;
            com.tencent.mm.vfs.w6.h(str);
            if (bitmapW != null) {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, str, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FakeSwitchAccountUI", "getBitmap from AccountGrid null!", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FakeSwitchAccountUI", "getBitmap from AccountGrid failed! %s", e16.getMessage());
        }
        Intent intent = new Intent();
        intent.setClassName(fakeSwitchAccountUI, "com.tencent.mm.ui.LauncherUI");
        intent.addFlags(268468224);
        intent.putExtra("LauncherUI.jump_switch_account", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(fakeSwitchAccountUI, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/FakeSwitchAccountUI", "jumpToLauncher", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fakeSwitchAccountUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(fakeSwitchAccountUI, "com/tencent/mm/plugin/setting/ui/setting/FakeSwitchAccountUI", "jumpToLauncher", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fakeSwitchAccountUI.finish();
        tw4.f.f(fakeSwitchAccountUI);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cm3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.a48));
        setBackBtnVisible(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "FakeSwitchAccount onCreate", null);
        this.f150773f = (TextView) findViewById(R.id.nt9);
        SwitchAccountGridView switchAccountGridView = (SwitchAccountGridView) findViewById(R.id.nt7);
        this.f150772e = switchAccountGridView;
        switchAccountGridView.setClickable(false);
        this.f150777m = getIntent().getIntExtra("key_mm_process_pid", 0);
        this.f150774g = getIntent().getStringExtra("key_switch_from_wx_username");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "title %s", getResources().getString(R.string.iz5));
        this.f150773f.setText(getResources().getString(R.string.iz5));
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_switch_account_users");
        Map map = this.f150775h;
        if (parcelableArrayListExtra != null) {
            Iterator it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                SwitchAccountModel switchAccountModel = (SwitchAccountModel) it.next();
                ((HashMap) map).put(switchAccountModel.f150679d, switchAccountModel);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "account count %d", Integer.valueOf(((HashMap) map).size()));
        this.f150772e.setUseSystemDecoder(true);
        this.f150772e.a(map);
        this.f150772e.setLastLoginWxUsername(this.f150774g);
        this.f150772e.setLogoutState(true);
        this.f150772e.b();
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.myLooper(), (com.tencent.mm.sdk.platformtools.d4) new p2(this), true);
        this.f150776i = e4Var;
        e4Var.c(1500L, 500L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.f150778n = getIntent().getStringExtra("key_langauage_code");
            this.f150780p = getIntent().getFloatExtra("key_font_scale_size", 1.0f);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f150778n)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "country %s", this.f150778n);
                com.tencent.mm.sdk.platformtools.g8.a("language_key", this.f150778n);
                MMActivity.initLanguage(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f150778n);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "fontScale %f", Float.valueOf(this.f150780p));
            is4.a.F(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f150780p);
            initView();
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "fake switch account destroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "fake switch account resume", null);
        Intent intent = new Intent("action_kill_mm_process");
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        sendBroadcast(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FakeSwitchAccountUI", "fake switch account stop", null);
    }
}
