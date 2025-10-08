package com.tencent.mm.plugin.setting.ui.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;

@tw4.a(1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class SettingsHearingAidFinishUI extends MMActivity {
    public boolean A5 = true;

    /* renamed from: e */
    public i90.m0 f151016e;

    /* renamed from: f */
    public SettingsHearingAidAudioCardView f151017f;

    /* renamed from: g */
    public WeButton f151018g;

    /* renamed from: h */
    public WeButton f151019h;

    /* renamed from: i */
    public TextView f151020i;

    /* renamed from: m */
    public TextView f151021m;

    /* renamed from: n */
    public boolean f151022n;

    /* renamed from: o */
    public boolean f151023o;

    /* renamed from: z5 */
    public BroadcastReceiver f151024z5;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onResume$1", "Landroid/content/BroadcastReceiver;", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidFinishUI$onResume$1 */
    /* loaded from: classes15.dex */
    public final class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("isGetFocus", false) : false;
            SettingsHearingAidFinishUI settingsHearingAidFinishUI = SettingsHearingAidFinishUI.this;
            settingsHearingAidFinishUI.A5 = booleanExtra;
            if (settingsHearingAidFinishUI.A5) {
                return;
            }
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidFinishUI.f151017f;
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView");
                throw null;
            }
            if (settingsHearingAidAudioCardView.isPlaying) {
                if (settingsHearingAidAudioCardView != null) {
                    settingsHearingAidAudioCardView.b(true);
                } else {
                    kotlin.jvm.internal.o.o("audioCardView");
                    throw null;
                }
            }
        }
    }

    public static final void K6(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        settingsHearingAidFinishUI.getClass();
        Intent intent = new Intent();
        intent.setClass(settingsHearingAidFinishUI, SettingsHearingAidTestEnvironmentUI.class);
        intent.putExtra("audio_test_type", 1);
        intent.putExtra("audio_auto_play", settingsHearingAidFinishUI.f151023o);
        settingsHearingAidFinishUI.startActivityForResult(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.eba;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalStateException, IOException, IllegalArgumentException {
        super.onCreate(bundle);
        this.f151022n = getIntent().getBooleanExtra("process_is_from_init", false);
        this.f151023o = getIntent().getBooleanExtra("audio_auto_play", true);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.Brand_BG_110));
        setNavigationbarColor(getResources().getColor(R.color.Brand_BG_110));
        hideActionbarLine();
        if (this.f151022n) {
            setBackBtnVisible(true);
            setBackBtn(new uc(this), R.raw.actionbar_icon_dark_close);
        } else {
            setBackBtnVisible(false);
        }
        View viewFindViewById = findViewById(R.id.sec);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f151020i = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.g68);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151018g = (WeButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tsk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f151019h = (WeButton) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.sea);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f151017f = (SettingsHearingAidAudioCardView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.sni);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f151021m = (TextView) viewFindViewById5;
        if (this.f151022n) {
            String stringExtra = getIntent().getStringExtra("audio_mode");
            if (stringExtra == null) {
                stringExtra = i90.a1.f268473f.f268492e.name();
            }
            kotlin.jvm.internal.o.d(stringExtra);
            this.f151016e = i90.m0.valueOf(stringExtra);
            getIntent().getStringExtra("audio_mode");
            TextView textView = this.f151021m;
            if (textView == null) {
                kotlin.jvm.internal.o.o("retestView");
                throw null;
            }
            textView.setVisibility(4);
            TextView textView2 = this.f151020i;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView2.setText(getString(R.string.nw8));
            WeButton weButton = this.f151018g;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            weButton.setText(getString(R.string.nw7));
            WeButton weButton2 = this.f151019h;
            if (weButton2 == null) {
                kotlin.jvm.internal.o.o("retestBtn");
                throw null;
            }
            weButton2.setText(getString(R.string.nx2));
        } else {
            String stringExtra2 = getIntent().getStringExtra("audio_mode_name");
            if (stringExtra2 == null) {
                stringExtra2 = "TEST2_NONE";
            }
            i90.a1 a1VarValueOf = i90.a1.valueOf(stringExtra2);
            Objects.toString(a1VarValueOf.f268492e);
            this.f151016e = a1VarValueOf.f268492e;
        }
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = this.f151017f;
        if (settingsHearingAidAudioCardView == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        if (this.f151022n) {
            String string = getString(R.string.nw5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            settingsHearingAidAudioCardView.setName(string);
            i90.m0 m0Var = this.f151016e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("finalMode");
                throw null;
            }
            settingsHearingAidAudioCardView.setSource(l.x.valueOf(m0Var.name()).f294836d);
        } else {
            String string2 = getString(R.string.nw4);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            settingsHearingAidAudioCardView.setName(string2);
            i90.m0 m0Var2 = this.f151016e;
            if (m0Var2 == null) {
                kotlin.jvm.internal.o.o("finalMode");
                throw null;
            }
            settingsHearingAidAudioCardView.setSource(m0Var2.f268535d);
        }
        if (com.tencent.mm.ui.oj.C()) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = this.f151017f;
            if (settingsHearingAidAudioCardView2 == null) {
                kotlin.jvm.internal.o.o("audioCardView");
                throw null;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) settingsHearingAidAudioCardView2.findViewById(R.id.se9);
            constraintLayout.setBackgroundResource(R.drawable.bj);
            ((TextView) constraintLayout.findViewById(R.id.a76)).setTextColor(Color.parseColor("#8C000000"));
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (is4.a.D(context)) {
            TextView textView3 = this.f151020i;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            com.tencent.mm.ui.wj.e(textView3, (int) (is4.a.f(getContext(), R.dimen.dj) / is4.a.m(getContext())));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView3 = this.f151017f;
            if (settingsHearingAidAudioCardView3 == null) {
                kotlin.jvm.internal.o.o("audioCardView");
                throw null;
            }
            com.tencent.mm.ui.wj.e(settingsHearingAidAudioCardView3, (int) (is4.a.f(getContext(), R.dimen.df) / is4.a.m(getContext())));
            TextView textView4 = this.f151021m;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("retestView");
                throw null;
            }
            com.tencent.mm.ui.wj.d(textView4, (int) (is4.a.f(getContext(), R.dimen.dk) / is4.a.m(getContext())));
            WeButton weButton3 = this.f151019h;
            if (weButton3 == null) {
                kotlin.jvm.internal.o.o("retestBtn");
                throw null;
            }
            com.tencent.mm.ui.wj.d(weButton3, (int) (is4.a.f(getContext(), R.dimen.dh) / is4.a.m(getContext())));
        }
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView4 = this.f151017f;
        if (settingsHearingAidAudioCardView4 == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        settingsHearingAidAudioCardView4.setClickable(true);
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView5 = this.f151017f;
        if (settingsHearingAidAudioCardView5 == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        settingsHearingAidAudioCardView5.setOnClickListener(new vc(this));
        WeButton weButton4 = this.f151018g;
        if (weButton4 == null) {
            kotlin.jvm.internal.o.o("finishBtn");
            throw null;
        }
        weButton4.setOnClickListener(new wc(this));
        WeButton weButton5 = this.f151019h;
        if (weButton5 == null) {
            kotlin.jvm.internal.o.o("retestBtn");
            throw null;
        }
        weButton5.setOnClickListener(new yc(this));
        TextView textView5 = this.f151020i;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView5.setTextSize(0, is4.a.f(getContext(), R.dimen.h1) * is4.a.m(getContext()));
        TextView textView6 = this.f151020i;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        com.tencent.mm.ui.oj.p0(textView6.getPaint());
        WeButton weButton6 = this.f151018g;
        if (weButton6 == null) {
            kotlin.jvm.internal.o.o("finishBtn");
            throw null;
        }
        weButton6.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        WeButton weButton7 = this.f151019h;
        if (weButton7 == null) {
            kotlin.jvm.internal.o.o("retestBtn");
            throw null;
        }
        weButton7.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
        TextView textView7 = this.f151021m;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("retestView");
            throw null;
        }
        textView7.setClickable(true);
        TextView textView8 = this.f151021m;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("retestView");
            throw null;
        }
        textView8.setOnClickListener(new ad(this));
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView6 = this.f151017f;
        if (settingsHearingAidAudioCardView6 != null) {
            settingsHearingAidAudioCardView6.a(false);
        } else {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.f151024z5;
        if (broadcastReceiver != null) {
            dVarA.d(broadcastReceiver);
        } else {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 == 4) {
            return false;
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = this.f151017f;
        if (settingsHearingAidAudioCardView == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        int i16 = SettingsHearingAidAudioCardView.f150995u;
        settingsHearingAidAudioCardView.b(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f151024z5 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidFinishUI.onResume.1
            public AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("isGetFocus", false) : false;
                SettingsHearingAidFinishUI settingsHearingAidFinishUI = SettingsHearingAidFinishUI.this;
                settingsHearingAidFinishUI.A5 = booleanExtra;
                if (settingsHearingAidFinishUI.A5) {
                    return;
                }
                SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidFinishUI.f151017f;
                if (settingsHearingAidAudioCardView == null) {
                    kotlin.jvm.internal.o.o("audioCardView");
                    throw null;
                }
                if (settingsHearingAidAudioCardView.isPlaying) {
                    if (settingsHearingAidAudioCardView != null) {
                        settingsHearingAidAudioCardView.b(true);
                    } else {
                        kotlin.jvm.internal.o.o("audioCardView");
                        throw null;
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter("hearing_aid_message");
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.f151024z5;
        if (broadcastReceiver != null) {
            dVarA.b(broadcastReceiver, intentFilter);
        } else {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
    }
}
