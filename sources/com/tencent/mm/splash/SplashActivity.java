package com.tencent.mm.splash;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.legacy.app.WeChatSplash;
import com.tencent.mm.legacy.app.l0;
import com.tencent.mm.legacy.app.m0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import com.tencent.mm.xlog.app.XLogSetup;
import ht4.b1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import nt0.l8;
import rg0.j1;

/* loaded from: classes11.dex */
public class SplashActivity extends HellActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f183142h = 0;

    /* renamed from: d, reason: collision with root package name */
    public Intent f183143d;

    /* renamed from: e, reason: collision with root package name */
    public String f183144e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f183145f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f183146g = false;

    public final void B6() {
        j.d("WxSplash.SplashActivity", "Call requestPermissions.", new Object[0]);
        ((m0) j.f183161e).f64506a.getClass();
        m2.j("MicroMsg.LauncherUI.LauncherUICheckPermissionHelper", "ingore check permission on init", null);
        D6();
    }

    public void C6() {
        d dVar = j.f183161e;
        if (dVar == null) {
            j.d("WxSplash.SplashActivity", "permissions delegate is null, call splash finish directly.", new Object[0]);
            D6();
            return;
        }
        k kVar = new k(this);
        m0 m0Var = (m0) dVar;
        m0Var.getClass();
        if (((!j1.b().n() && l8.f314322c.a("login_user_name", "").equals("")) && a0.f181955j) ? nb.j(this, new l0(m0Var, kVar)) : false) {
            j.d("WxSplash.SplashActivity", "Waiting for GPRS permission permit.", new Object[0]);
        } else {
            B6();
        }
    }

    public final void D6() throws PackageManager.NameNotFoundException {
        j.d("WxSplash.SplashActivity", "Call splashFinished.", new Object[0]);
        if (this.f183146g) {
            return;
        }
        this.f183146g = true;
        j.d("WxSplash.SplashActivity", "this.isFinishing() = %s.", Boolean.valueOf(isFinishing()));
        if (isFinishing()) {
            onBackPressed();
        } else {
            if (b1.f264818a) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(a3.f181960a.getPackageName(), "com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI"));
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/splash/SplashActivity", "splashFinished", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/splash/SplashActivity", "splashFinished", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            if (this.f183145f) {
                Intent intent2 = new Intent();
                intent2.setClassName(this, this.f183144e);
                intent2.setAction(this.f183143d.getAction());
                intent2.putExtras(this.f183143d);
                intent2.setClipData(this.f183143d.getClipData());
                j.d("WxSplash.SplashActivity", "mReplayRealActivity %s, mReplayIntent.getFlags() %x", this.f183144e, Integer.valueOf(this.f183143d.getFlags()));
                if (Build.VERSION.SDK_INT >= 29) {
                    intent2.setIdentifier(this.f183143d.getIdentifier());
                }
                intent2.setSourceBounds(this.f183143d.getSourceBounds());
                intent2.setPackage(this.f183143d.getPackage());
                intent2.setDataAndType(this.f183143d.getData(), this.f183143d.getType());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/splash/SplashActivity", "splashFinished", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                ie0.a.f(this, "com/tencent/mm/splash/SplashActivity", "splashFinished", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                overridePendingTransition(R.anim.f34745em, R.anim.f34746en);
                new Handler().postDelayed(new l(this), 300L);
            } else {
                setResult(-100);
                int intExtra = getIntent().getIntExtra("hashcode", 0);
                j.d("WxSplash.SplashActivity", "target hashcode = %s.", Integer.valueOf(intExtra));
                Iterator it = j.f183157a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SplashHackActivity splashHackActivity = (SplashHackActivity) it.next();
                    int iHashCode = splashHackActivity.hashCode();
                    Object[] objArr = new Object[2];
                    objArr[0] = Integer.valueOf(iHashCode);
                    objArr[1] = Boolean.valueOf(intExtra == iHashCode);
                    j.d("WxSplash.SplashActivity", "compare hashcode = %s, result: %s.", objArr);
                    if (intExtra == iHashCode) {
                        j.h(splashHackActivity);
                        break;
                    }
                }
                new Handler().postDelayed(new m(this), 50L);
            }
        }
        new Handler().postDelayed(new n(this), 5000L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        vg0.c cVar;
        super.onCreate(bundle);
        ((HashSet) j.f183164h).add(this);
        j.d("WxSplash.SplashActivity", "onCreate", new Object[0]);
        this.f183143d = (Intent) getIntent().getParcelableExtra("replay_intent");
        this.f183144e = getIntent().getStringExtra("real_activity");
        this.f183145f = this.f183143d != null;
        if (!j.f183165i) {
            j.d("WxSplash.SplashActivity", "no need splash, finish", new Object[0]);
            C6();
        }
        if (j.f183170n == null || (cVar = WeChatSplash.f64486a) == null || !cVar.a() || !a3.o()) {
            return;
        }
        a3.w();
        XLogSetup.realSetupXlog();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((HashSet) j.f183164h).remove(this);
        j.d("WxSplash.SplashActivity", "onDestroy", new Object[0]);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        j.d("WxSplash.SplashActivity", "onPause", new Object[0]);
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        d dVar = j.f183161e;
        if (dVar != null) {
            ((m0) dVar).f64506a.a(this, i16, strArr, iArr);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j.d("WxSplash.SplashActivity", "onResume", new Object[0]);
    }
}
