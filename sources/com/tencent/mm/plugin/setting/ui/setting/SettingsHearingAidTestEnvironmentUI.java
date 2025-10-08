package com.tencent.mm.plugin.setting.ui.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.haid.RepairerConfigHAidThreshDb;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class SettingsHearingAidTestEnvironmentUI extends MMActivity {
    public boolean A5 = true;
    public boolean B5;
    public BroadcastReceiver C5;

    /* renamed from: e, reason: collision with root package name */
    public WeButton f151039e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f151040f;

    /* renamed from: g, reason: collision with root package name */
    public SoundWaveView f151041g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f151042h;

    /* renamed from: i, reason: collision with root package name */
    public int f151043i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f151044m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f151045n;

    /* renamed from: o, reason: collision with root package name */
    public final float f151046o;

    /* renamed from: p, reason: collision with root package name */
    public final List f151047p;

    /* renamed from: q, reason: collision with root package name */
    public long f151048q;

    /* renamed from: r, reason: collision with root package name */
    public wk.w f151049r;

    /* renamed from: s, reason: collision with root package name */
    public final long f151050s;

    /* renamed from: t, reason: collision with root package name */
    public final Handler f151051t;

    /* renamed from: z5, reason: collision with root package name */
    public View f151052z5;

    public SettingsHearingAidTestEnvironmentUI() {
        oh5.h.a(od.f151876d);
        this.f151046o = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigHAidThreshDb());
        this.f151047p = new ArrayList();
        this.f151048q = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).aa();
        this.f151049r = new wk.w(16000, 1, 10);
        this.f151050s = System.currentTimeMillis();
        this.f151051t = new Handler(Looper.getMainLooper(), new id(this));
    }

    public static final void K6(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        settingsHearingAidTestEnvironmentUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetect end", null);
        settingsHearingAidTestEnvironmentUI.f151049r.l();
        if (!settingsHearingAidTestEnvironmentUI.f151045n) {
            ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).da(settingsHearingAidTestEnvironmentUI.f151048q);
            settingsHearingAidTestEnvironmentUI.f151045n = true;
        }
        Intent intent = new Intent();
        intent.setClass(settingsHearingAidTestEnvironmentUI, SettingsHearingAidVolumeConfirmUI.class);
        intent.putExtra("audio_test_type", settingsHearingAidTestEnvironmentUI.f151043i);
        intent.putExtra("audio_auto_play", settingsHearingAidTestEnvironmentUI.f151044m);
        settingsHearingAidTestEnvironmentUI.startActivityForResult(intent);
    }

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetectInitEnvironment", null);
        this.f151049r.g(50);
        wk.w wVar = this.f151049r;
        wVar.f392685m = -19;
        wVar.f392697y = new jd(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetect start", null);
        if (this.f151049r.k()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetect startRecord failed", null);
        this.f151049r.l();
        ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).da(this.f151048q);
    }

    public final void b(boolean z16) {
        WeButton weButton = this.f151039e;
        if (weButton == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton.setEnabled(!z16);
        WeButton weButton2 = this.f151039e;
        if (weButton2 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton2.setClickable(!z16);
        View view = this.f151052z5;
        if (view == null) {
            kotlin.jvm.internal.o.o("mBtnStartView");
            throw null;
        }
        view.setClickable(z16);
        if (z16) {
            View view2 = this.f151052z5;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("mBtnStartView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI", "showPrepare", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI", "showPrepare", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f151052z5;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("mBtnStartView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI", "showPrepare", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI", "showPrepare", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e() {
        this.f151049r.l();
        if (this.f151045n) {
            return;
        }
        ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).da(this.f151048q);
        this.f151045n = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ebc;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new kd(this));
        TextView textView = (TextView) findViewById(R.id.odf);
        if (textView != null) {
            com.tencent.mm.ui.oj.p0(textView.getPaint());
        }
        TextView textView2 = (TextView) findViewById(R.id.cut);
        if (textView2 != null) {
            com.tencent.mm.ui.oj.p0(textView2.getPaint());
        }
        View viewFindViewById = findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f151040f = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ngc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151039e = (WeButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.e_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f151052z5 = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.cut);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f151042h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.k_m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f151041g = (SoundWaveView) viewFindViewById5;
        this.f151043i = getIntent().getIntExtra("audio_test_type", 1);
        this.f151044m = getIntent().getBooleanExtra("audio_auto_play", true);
        SoundWaveView soundWaveView = this.f151041g;
        if (soundWaveView == null) {
            kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
            throw null;
        }
        soundWaveView.setWaveColor(getContext().getResources().getColor(R.color.f35361a84));
        SoundWaveView soundWaveView2 = this.f151041g;
        if (soundWaveView2 == null) {
            kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
            throw null;
        }
        soundWaveView2.f184865y = true;
        float[] fArr = vv4.j.f386994a;
        soundWaveView2.f184856p = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 5);
        soundWaveView2.f184857q = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 3);
        soundWaveView2.f184860t = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 70);
        soundWaveView2.f184862v = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 37);
        soundWaveView2.f184858r = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 2);
        soundWaveView2.f184866z = 197;
        soundWaveView2.f184863w = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), soundWaveView2.f184866z);
        soundWaveView2.f184864x = com.tencent.mm.ui.lk.a(soundWaveView2.getContext(), 70);
        SoundWaveView soundWaveView3 = this.f151041g;
        if (soundWaveView3 == null) {
            kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
            throw null;
        }
        soundWaveView3.setVolumeChange(0.005d);
        WeButton weButton = this.f151039e;
        if (weButton == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton.post(new nd(this));
        lp3.t.f299149a.d();
        b(true);
        View view = this.f151052z5;
        if (view == null) {
            kotlin.jvm.internal.o.o("mBtnStartView");
            throw null;
        }
        view.setOnClickListener(new np(this));
        WeButton weButton2 = this.f151039e;
        if (weButton2 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton2.setOnClickListener(new qp(this));
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (is4.a.D(context)) {
            TextView textView3 = this.f151042h;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("descTv");
                throw null;
            }
            textView3.setTextSize(0, is4.a.f(getContext(), R.dimen.amr) / is4.a.m(getContext()));
        }
        L6();
        this.C5 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidTestEnvironmentUI.onCreate.7
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("isGetFocus", false) : false;
                SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = SettingsHearingAidTestEnvironmentUI.this;
                settingsHearingAidTestEnvironmentUI.A5 = booleanExtra;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "receive AudioFocus Change,current state is " + settingsHearingAidTestEnvironmentUI.A5, null);
                if (settingsHearingAidTestEnvironmentUI.A5) {
                    if (settingsHearingAidTestEnvironmentUI.B5) {
                        settingsHearingAidTestEnvironmentUI.onRestart();
                        return;
                    }
                    return;
                }
                settingsHearingAidTestEnvironmentUI.e();
                SoundWaveView soundWaveView4 = settingsHearingAidTestEnvironmentUI.f151041g;
                if (soundWaveView4 == null) {
                    kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
                    throw null;
                }
                soundWaveView4.i(0);
                settingsHearingAidTestEnvironmentUI.b(true);
            }
        };
        IntentFilter intentFilter = new IntentFilter("hearing_aid_message");
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.C5;
        if (broadcastReceiver != null) {
            dVarA.b(broadcastReceiver, intentFilter);
        } else {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e();
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.C5;
        if (broadcastReceiver == null) {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
        dVarA.d(broadcastReceiver);
        this.f151051t.removeCallbacksAndMessages(null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetect destroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        e();
        this.B5 = false;
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (!this.A5 || !this.f151045n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetectRestart ignore", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidTestEnvironmentUI", "audioDetectRestart", null);
        this.f151048q = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).aa();
        this.f151045n = false;
        this.f151049r = new wk.w(16000, 1, 10);
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.B5 = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(z8.class);
    }
}
