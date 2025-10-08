package com.tencent.mm.splash;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.legacy.app.m0;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
class SplashHackActivity extends HellActivity {

    /* renamed from: d */
    public String f183150d;

    /* renamed from: e */
    public final boolean f183151e;

    public SplashHackActivity() {
        this.f183151e = false;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 100) {
            finish();
            j.d("WxSplash.SplashHackActivity", "unknown request code.", new Object[0]);
        } else if (i17 != -100) {
            j.d("WxSplash.SplashHackActivity", "Back pressed", new Object[0]);
            if (Build.VERSION.SDK_INT >= 31) {
                finish();
            } else {
                onBackPressed();
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j.d("WxSplash.SplashHackActivity", "onCreate", new Object[0]);
        setVisible(false);
        if (j.b()) {
            Intent intent = new Intent(this, (Class<?>) j.f183172p);
            intent.putExtra("hashcode", hashCode());
            if (!this.f183151e) {
                startActivityForResult(intent, 100);
                overridePendingTransition(0, 0);
                return;
            }
            intent.putExtra("replay_intent", getIntent());
            intent.putExtra("real_activity", this.f183150d);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/splash/SplashHackActivity", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/splash/SplashHackActivity", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j.d("WxSplash.SplashHackActivity", "onDestroy", new Object[0]);
        j.f183157a.remove(this);
        setVisible(true);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        boolean z16 = false;
        j.d("WxSplash.SplashHackActivity", "onNewIntent.", new Object[0]);
        d dVar = j.f183161e;
        if (dVar != null) {
            ((m0) dVar).getClass();
            if (intent != null && c2.g(intent, "absolutely_exit_pid", 0) == Process.myPid()) {
                m2.j("MicroMsg.WeChatSplashStartup", "handle exit intent.", null);
                nb.h(c2.c(intent, "kill_service", true));
                z16 = true;
            }
            if (z16) {
                finish();
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        j.d("WxSplash.SplashHackActivity", "onPause", new Object[0]);
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j.d("WxSplash.SplashHackActivity", "onResume", new Object[0]);
    }

    public SplashHackActivity(boolean z16) {
        this.f183151e = false;
        this.f183151e = z16;
    }
}
