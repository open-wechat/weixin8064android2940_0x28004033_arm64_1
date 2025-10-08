package com.tencent.mm.plugin.forcenotify.ui;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Looper;
import android.os.Vibrator;
import android.view.KeyEvent;
import as2.d0;
import as2.e0;
import as2.f0;
import as2.k0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import e10.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.g;
import oh5.h;
import oh5.n;
import tw4.a;
import xr2.c0;
import yr2.c;
import yr2.p;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/forcenotify/ui/ForceNotifyShowUI;", "Lcom/tencent/mm/plugin/forcenotify/ui/BaseForceNotifyShowUI;", "<init>", "()V", "plugin-force-notify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ForceNotifyShowUI extends BaseForceNotifyShowUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f129146t = 0;

    /* renamed from: i, reason: collision with root package name */
    public MediaPlayer f129149i;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f129150m;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f129151n;

    /* renamed from: q, reason: collision with root package name */
    public boolean f129154q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f129155r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f129156s;

    /* renamed from: g, reason: collision with root package name */
    public final g f129147g = h.a(new e0(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f129148h = h.a(new k0(this));

    /* renamed from: o, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f129152o = d0.f8923d;

    /* renamed from: p, reason: collision with root package name */
    public final q3 f129153p = new q3(Looper.getMainLooper());

    public ForceNotifyShowUI() {
        h.a(new f0(this));
    }

    public final AudioManager K6() {
        return (AudioManager) ((n) this.f129147g).getValue();
    }

    public final void L6() {
        String str = this.f129131e;
        m2.j(str, "reset", null);
        if (this.f129156s) {
            this.f129154q = false;
            this.f129155r = false;
        }
        getWindow().getDecorView().setKeepScreenOn(false);
        getWindow().clearFlags(128);
        q3 q3Var = this.f129153p;
        q3Var.removeCallbacksAndMessages(null);
        try {
            q3Var.removeCallbacks(this.f129150m);
            M6();
        } catch (IllegalStateException e16) {
            m2.n(str, e16, "", new Object[0]);
        }
    }

    public final void M6() {
        try {
            ((Vibrator) ((n) this.f129148h).getValue()).cancel();
            MediaPlayer mediaPlayer = this.f129149i;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.f129149i;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
            getWindow().getDecorView().setKeepScreenOn(false);
            getWindow().clearFlags(128);
            K6().abandonAudioFocus(this.f129152o);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbi;
    }

    @Override // com.tencent.mm.plugin.forcenotify.ui.BaseForceNotifyShowUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m2.j(this.f129131e, "[onBackPressed]", null);
        c cVar = this.f129132f;
        if (cVar == null || !(cVar instanceof p)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        p pVar = (p) cVar;
        long j16 = 1000;
        sb6.append(pVar.f438987n / j16);
        sb6.append(pVar.f438984h);
        ((c0) ((q) n0.c(q.class))).da(cVar.f438946d, sb6.toString(), 8, kc.c() / j16);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0372  */
    @Override // com.tencent.mm.plugin.forcenotify.ui.BaseForceNotifyShowUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.forcenotify.ui.BaseForceNotifyShowUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        String str;
        super.onDestroy();
        L6();
        this.f129151n = null;
        this.f129150m = null;
        c cVar = this.f129132f;
        if (cVar == null || (str = cVar.f438946d) == null) {
            return;
        }
        zr2.a.f447209d.e(str);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        m2.j(this.f129131e, "[onKeyDown] keyCode:" + i16, null);
        L6();
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j(this.f129131e, "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j(this.f129131e, "onResume", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j(this.f129131e, "onStart", null);
        if (this.f129154q || this.f129155r) {
            q3 q3Var = this.f129153p;
            q3Var.postDelayed(this.f129151n, 1000L);
            q3Var.postDelayed(this.f129150m, 60000L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        L6();
        m2.j(this.f129131e, "onStop", null);
    }
}
