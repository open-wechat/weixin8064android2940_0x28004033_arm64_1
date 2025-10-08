package com.tencent.mm.plugin.setting.ui.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import di5.a;
import java.io.IOException;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import up3.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidVolumeConfirmUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SettingsHearingAidVolumeConfirmUI extends MMActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f151076t = 0;
    public boolean A5;
    public BroadcastReceiver B5;

    /* renamed from: e, reason: collision with root package name */
    public WeButton f151077e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f151078f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f151079g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f151080h;

    /* renamed from: o, reason: collision with root package name */
    public int f151084o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f151085p;

    /* renamed from: q, reason: collision with root package name */
    public MediaPlayer f151086q;

    /* renamed from: z5, reason: collision with root package name */
    public boolean f151089z5 = true;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f151081i = new pe(this);

    /* renamed from: m, reason: collision with root package name */
    public final Handler f151082m = new Handler(Looper.getMainLooper());

    /* renamed from: n, reason: collision with root package name */
    public final oe f151083n = new oe(this);

    /* renamed from: r, reason: collision with root package name */
    public final String f151087r = com.tencent.mm.vfs.q7.b("care_mode_hearing_aid");

    /* renamed from: s, reason: collision with root package name */
    public final long f151088s = System.currentTimeMillis();

    public final void K6() throws IllegalStateException, IOException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidVolumeConfirmUI", "play audio", null);
        this.f151086q = new MediaPlayer();
        try {
            String str = i90.a1.B.f268491d;
            try {
                ParcelFileDescriptor parcelFileDescriptorA = com.tencent.mm.vfs.w6.A(com.tencent.mm.vfs.z7.a(this.f151087r + '/' + str), null, "r");
                kotlin.jvm.internal.o.d(parcelFileDescriptorA);
                MediaPlayer mediaPlayer = this.f151086q;
                if (mediaPlayer != null) {
                    mediaPlayer.setDataSource(parcelFileDescriptorA.getFileDescriptor());
                    mediaPlayer.setLooping(true);
                    parcelFileDescriptorA.close();
                    mediaPlayer.setOnErrorListener(new qe(this));
                    mediaPlayer.prepareAsync();
                    mediaPlayer.setOnPreparedListener(new re(mediaPlayer));
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidVolumeConfirmUI", "Audio file not found: " + str, null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsHearingAidVolumeConfirmUI", e16, "playSound failed", new Object[0]);
            L6();
        }
    }

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidVolumeConfirmUI", "SettingsHearingAidVolumeConfirmUI current time is " + System.currentTimeMillis() + " stop", null);
        MediaPlayer mediaPlayer = this.f151086q;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.f151086q;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.f151086q = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ebe;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (intent != null ? intent.getBooleanExtra("audio_test_abandon", false) : false) {
            setResult(0, intent);
            finish();
        }
        if (intent != null ? intent.getBooleanExtra("audio_reoptimize", false) : false) {
            setResult(0, intent);
            finish();
        }
        if (i17 == -1) {
            setResult(i17);
            finish();
        } else {
            if (i17 != 0) {
                return;
            }
            setResult(i17);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalStateException, IOException, IllegalArgumentException {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new le(this));
        TextView textView = (TextView) findViewById(R.id.cut);
        if (textView != null) {
            com.tencent.mm.ui.oj.p0(textView.getPaint());
        }
        View viewFindViewById = findViewById(R.id.ngc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f151077e = (WeButton) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ty6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151079g = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t9i);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        this.f151078f = weImageView;
        weImageView.setIconColor(getContext().getResources().getColor(R.color.FG_4));
        View viewFindViewById4 = findViewById(R.id.u16);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f151080h = (TextView) viewFindViewById4;
        this.f151084o = getIntent().getIntExtra("audio_test_type", 0);
        getIntent().getIntExtra("audio_snr", 0);
        this.f151085p = getIntent().getBooleanExtra("audio_auto_play", false);
        up3.x xVar = (up3.x) ((i90.y0) bv4.n0.c(i90.y0.class));
        xVar.f374725d = xVar.aa().getStreamVolume(3);
        int streamMaxVolume = ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).aa().getStreamMaxVolume(3);
        int streamVolume = ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).aa().getStreamVolume(3);
        ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).aa().setStreamVolume(3, Math.max((int) (streamMaxVolume * 0.3f), (int) (streamVolume * 0.8d)), 4);
        WeButton weButton = this.f151077e;
        if (weButton == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton.setOnClickListener(new me(this));
        if (fp.b.a()) {
            WeButton weButton2 = this.f151077e;
            if (weButton2 == null) {
                kotlin.jvm.internal.o.o("mBtnStart");
                throw null;
            }
            weButton2.setBackgroundResource(R.drawable.d3e);
        } else {
            WeButton weButton3 = this.f151077e;
            if (weButton3 == null) {
                kotlin.jvm.internal.o.o("mBtnStart");
                throw null;
            }
            weButton3.setBackgroundResource(R.drawable.d3d);
        }
        WeImageView weImageView2 = this.f151078f;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("mBtnStartIcon");
            throw null;
        }
        weImageView2.setIconColor(getContext().getResources().getColor(R.color.aby));
        WeButton weButton4 = this.f151077e;
        if (weButton4 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        weButton4.setEnabled(true);
        FrameLayout frameLayout = this.f151079g;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("startFrame");
            throw null;
        }
        frameLayout.setEnabled(true);
        K6();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (is4.a.D(context)) {
            textView.setTextSize(0, is4.a.f(getContext(), R.dimen.amr) / is4.a.m(getContext()));
        }
        this.f151082m.post(this.f151083n);
        this.B5 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidVolumeConfirmUI$registerListener$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) throws IllegalStateException, IOException, IllegalArgumentException {
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("isGetFocus", false) : false;
                SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI = this.f151090a;
                settingsHearingAidVolumeConfirmUI.f151089z5 = booleanExtra;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidVolumeConfirmUI", "receive AudioFocus Change,current state is " + settingsHearingAidVolumeConfirmUI.f151089z5, null);
                if (settingsHearingAidVolumeConfirmUI.f151089z5 && settingsHearingAidVolumeConfirmUI.A5) {
                    settingsHearingAidVolumeConfirmUI.K6();
                    settingsHearingAidVolumeConfirmUI.f151082m.post(settingsHearingAidVolumeConfirmUI.f151083n);
                } else {
                    settingsHearingAidVolumeConfirmUI.L6();
                    settingsHearingAidVolumeConfirmUI.f151082m.removeCallbacks(settingsHearingAidVolumeConfirmUI.f151083n);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter("hearing_aid_message");
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.B5;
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
        L6();
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.B5;
        if (broadcastReceiver == null) {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
        dVarA.d(broadcastReceiver);
        ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).fa();
        up3.x xVar = (up3.x) ((i90.y0) bv4.n0.c(i90.y0.class));
        xVar.aa().setStreamVolume(3, xVar.f374725d, 4);
        this.f151082m.removeCallbacks(this.f151083n);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f151089z5) {
            L6();
            final up3.x xVar = (up3.x) ((i90.y0) bv4.n0.c(i90.y0.class));
            if (!xVar.f374726e) {
                xVar.f374726e = true;
                xVar.f374727f = xVar.aa().getStreamVolume(3);
                xVar.f374728g = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.setting.ui.setting.service.SettingsHearingAidSettingsHearingAidVolumeLockService$lockVolume$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        if (context == null || intent == null) {
                            return;
                        }
                        int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                        if (o.b(intent.getAction(), "android.media.VOLUME_CHANGED_ACTION") && intExtra == 3) {
                            x xVar2 = xVar;
                            xVar2.aa().setStreamVolume(3, xVar2.f374727f, 4);
                            a aVar = xVar2.f374729h;
                            if (aVar != null) {
                                aVar.invoke();
                            }
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                if (eo.h.a(33)) {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(xVar.f374728g, intentFilter);
                } else {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(xVar.f374728g, intentFilter, 4);
                }
            }
            this.f151082m.removeCallbacks(this.f151083n);
        }
        this.A5 = false;
    }

    @Override // android.app.Activity
    public void onRestart() throws IllegalStateException, IOException, IllegalArgumentException {
        super.onRestart();
        if (this.f151089z5 && this.f151086q == null) {
            ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).fa();
            K6();
            this.f151082m.post(this.f151083n);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.A5 = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(z8.class);
    }
}
