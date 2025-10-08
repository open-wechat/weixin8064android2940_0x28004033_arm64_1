package com.tencent.mm.plugin.setting.ui.setting;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/plugin/setting/ui/setting/nc;", "<init>", "()V", "com/tencent/mm/plugin/setting/ui/setting/pd", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes14.dex */
public final class SettingsHearingAidTestUI extends MMActivity implements nc {
    public boolean A;
    public BroadcastReceiver A5;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public TextView F;
    public i90.a1 G;
    public int H;
    public int I;

    /* renamed from: e, reason: collision with root package name */
    public TextView f151055e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f151056f;

    /* renamed from: g, reason: collision with root package name */
    public SettingsHearingAidAudioCardViewManager f151057g;

    /* renamed from: h, reason: collision with root package name */
    public SettingsHearingAidAudioCardView f151058h;

    /* renamed from: i, reason: collision with root package name */
    public SettingsHearingAidAudioCardView f151059i;

    /* renamed from: m, reason: collision with root package name */
    public SettingsHearingAidAudioCardView f151060m;

    /* renamed from: n, reason: collision with root package name */
    public SettingsHearingAidAudioCardView f151061n;

    /* renamed from: o, reason: collision with root package name */
    public WeButton f151062o;

    /* renamed from: p, reason: collision with root package name */
    public WeButton f151063p;

    /* renamed from: q, reason: collision with root package name */
    public WeButton f151064q;

    /* renamed from: r, reason: collision with root package name */
    public WeImageView f151065r;

    /* renamed from: s, reason: collision with root package name */
    public WeImageView f151066s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f151067t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f151068u;

    /* renamed from: v, reason: collision with root package name */
    public FrameLayout f151069v;

    /* renamed from: w, reason: collision with root package name */
    public FrameLayout f151070w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f151071x;

    /* renamed from: z, reason: collision with root package name */
    public boolean f151073z;

    /* renamed from: y, reason: collision with root package name */
    public final Runnable f151072y = new ke(this);

    /* renamed from: z5, reason: collision with root package name */
    public boolean f151074z5 = true;

    /* renamed from: J, reason: collision with root package name */
    public pd f151054J = pd.f151905d;

    public static final void K6(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        settingsHearingAidTestUI.getClass();
        Intent intent = new Intent(settingsHearingAidTestUI, (Class<?>) SettingsHearingAidInitUI.class);
        intent.putExtra("result_code", 0);
        intent.putExtra("audio_test_abandon", true);
        intent.addFlags(603979776);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(settingsHearingAidTestUI, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "abandonTest", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsHearingAidTestUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsHearingAidTestUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI", "abandonTest", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static final void L6(SettingsHearingAidTestUI settingsHearingAidTestUI, int i16) {
        settingsHearingAidTestUI.getClass();
        settingsHearingAidTestUI.B = i16 == 1;
        settingsHearingAidTestUI.C = i16 == 2;
        settingsHearingAidTestUI.D = i16 == 3;
        settingsHearingAidTestUI.E = i16 == 4;
    }

    public static final void M6(SettingsHearingAidTestUI settingsHearingAidTestUI, i90.a1 a1Var) {
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = settingsHearingAidTestUI.f151057g;
        if (settingsHearingAidAudioCardViewManager == null) {
            kotlin.jvm.internal.o.o("audioCardManager");
            throw null;
        }
        settingsHearingAidAudioCardViewManager.c();
        ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).fa();
        Intent intent = new Intent();
        intent.setClass(settingsHearingAidTestUI, SettingsHearingAidFinishUI.class);
        a1Var.name();
        intent.putExtra("audio_mode_name", a1Var.name());
        settingsHearingAidTestUI.startActivityForResult(intent, settingsHearingAidTestUI.H);
    }

    public final void N6(boolean z16) {
        int i16 = this.H;
        if (i16 != 2) {
            if (i16 == 3) {
                if (!z16) {
                    WeButton weButton = this.f151064q;
                    if (weButton == null) {
                        kotlin.jvm.internal.o.o("continueBtn");
                        throw null;
                    }
                    weButton.setBackgroundResource(R.drawable.d3c);
                    WeImageView weImageView = this.f151067t;
                    if (weImageView == null) {
                        kotlin.jvm.internal.o.o("continueIcon");
                        throw null;
                    }
                    weImageView.setIconColor(getContext().getResources().getColor(R.color.FG_4));
                    this.f151073z = false;
                    return;
                }
                if (this.B || this.C || this.D || this.E) {
                    if (fp.b.a()) {
                        WeButton weButton2 = this.f151064q;
                        if (weButton2 == null) {
                            kotlin.jvm.internal.o.o("continueBtn");
                            throw null;
                        }
                        weButton2.setBackgroundResource(R.drawable.d3e);
                    } else {
                        WeButton weButton3 = this.f151064q;
                        if (weButton3 == null) {
                            kotlin.jvm.internal.o.o("continueBtn");
                            throw null;
                        }
                        weButton3.setBackgroundResource(R.drawable.d3d);
                    }
                    WeImageView weImageView2 = this.f151067t;
                    if (weImageView2 == null) {
                        kotlin.jvm.internal.o.o("continueIcon");
                        throw null;
                    }
                    weImageView2.setIconColor(getContext().getResources().getColor(R.color.aby));
                    this.A = false;
                } else {
                    this.A = true;
                }
                this.f151073z = true;
                return;
            }
            return;
        }
        if (!z16) {
            WeButton weButton4 = this.f151062o;
            if (weButton4 == null) {
                kotlin.jvm.internal.o.o("negativeBtn");
                throw null;
            }
            weButton4.setBackgroundResource(R.drawable.d3c);
            WeImageView weImageView3 = this.f151065r;
            if (weImageView3 == null) {
                kotlin.jvm.internal.o.o("negativeIcon");
                throw null;
            }
            weImageView3.setIconColor(getContext().getResources().getColor(R.color.FG_4));
            WeButton weButton5 = this.f151063p;
            if (weButton5 == null) {
                kotlin.jvm.internal.o.o("positiveBtn");
                throw null;
            }
            weButton5.setBackgroundResource(R.drawable.d3c);
            WeImageView weImageView4 = this.f151066s;
            if (weImageView4 == null) {
                kotlin.jvm.internal.o.o("positiveIcon");
                throw null;
            }
            weImageView4.setIconColor(getContext().getResources().getColor(R.color.FG_4));
            this.f151073z = false;
            return;
        }
        if (fp.b.a()) {
            WeButton weButton6 = this.f151063p;
            if (weButton6 == null) {
                kotlin.jvm.internal.o.o("positiveBtn");
                throw null;
            }
            weButton6.setBackgroundResource(R.drawable.d3e);
        } else {
            WeButton weButton7 = this.f151063p;
            if (weButton7 == null) {
                kotlin.jvm.internal.o.o("positiveBtn");
                throw null;
            }
            weButton7.setBackgroundResource(R.drawable.d3d);
        }
        WeButton weButton8 = this.f151062o;
        if (weButton8 == null) {
            kotlin.jvm.internal.o.o("negativeBtn");
            throw null;
        }
        weButton8.setBackgroundResource(R.drawable.d3f);
        WeImageView weImageView5 = this.f151065r;
        if (weImageView5 == null) {
            kotlin.jvm.internal.o.o("negativeIcon");
            throw null;
        }
        weImageView5.setIconColor(getContext().getResources().getColor(R.color.abw));
        WeImageView weImageView6 = this.f151066s;
        if (weImageView6 == null) {
            kotlin.jvm.internal.o.o("positiveIcon");
            throw null;
        }
        weImageView6.setIconColor(getContext().getResources().getColor(R.color.aby));
        this.f151073z = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ebd;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IllegalStateException, IOException, IllegalArgumentException {
        if ((intent != null ? intent.getBooleanExtra("audio_reoptimize", false) : false) && this.H != 1) {
            setResult(0, intent);
            finish();
        }
        if (intent != null ? intent.getBooleanExtra("audio_test_abandon", false) : false) {
            setResult(0, intent);
            finish();
        }
        if (i17 == -1) {
            setResult(-1);
            finish();
        } else {
            if (i17 != 0) {
                return;
            }
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = this.f151057g;
            if (settingsHearingAidAudioCardViewManager != null) {
                settingsHearingAidAudioCardViewManager.b(settingsHearingAidAudioCardViewManager.f151015i.size() - 1);
            } else {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalStateException, IOException, IllegalArgumentException {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35330a));
        setBackBtn(new wd(this));
        View viewFindViewById = findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f151055e = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.u16);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151056f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.se_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f151057g = (SettingsHearingAidAudioCardViewManager) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tbf);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.F = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tj6);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f151062o = (WeButton) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f42674tn2);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f151063p = (WeButton) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.som);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f151064q = (WeButton) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tj8);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f151065r = (WeImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.f42676tn4);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f151066s = (WeImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.soo);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f151067t = (WeImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.f42675tn3);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f151068u = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.tj7);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f151069v = (FrameLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.son);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f151070w = (FrameLayout) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.sih);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f151071x = (LinearLayout) viewFindViewById14;
        this.H = getIntent().getIntExtra("audio_test_type", 0);
        this.I = getIntent().getIntExtra("audio_snr", 0);
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = this.f151057g;
        if (settingsHearingAidAudioCardViewManager == null) {
            kotlin.jvm.internal.o.o("audioCardManager");
            throw null;
        }
        settingsHearingAidAudioCardViewManager.setAutoPlay(getIntent().getBooleanExtra("audio_auto_play", false));
        TextView textView = this.f151055e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTV");
            throw null;
        }
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        TextView textView2 = this.F;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("lastBtn");
            throw null;
        }
        com.tencent.mm.ui.oj.p0(textView2.getPaint());
        int i16 = this.H;
        if (i16 == 2) {
            this.f151054J = pd.f151905d;
            TextView textView3 = this.f151055e;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView3.setText(getString(R.string.f48111nw2));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = new SettingsHearingAidAudioCardView(this);
            this.f151058h = settingsHearingAidAudioCardView;
            settingsHearingAidAudioCardView.setChooseType(0);
            settingsHearingAidAudioCardView.setSource(i90.a1.A.f268491d);
            String string = getString(R.string.f48110nw1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            settingsHearingAidAudioCardView.setToastText(string);
            settingsHearingAidAudioCardView.setBtnEnable(false);
            WeButton weButton = this.f151063p;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("positiveBtn");
                throw null;
            }
            weButton.setOnClickListener(new je(this));
            WeButton weButton2 = this.f151062o;
            if (weButton2 == null) {
                kotlin.jvm.internal.o.o("negativeBtn");
                throw null;
            }
            weButton2.setOnClickListener(new ge(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = new SettingsHearingAidAudioCardView(this);
            this.f151059i = settingsHearingAidAudioCardView2;
            settingsHearingAidAudioCardView2.setChooseType(0);
            String string2 = getString(R.string.f48110nw1);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            settingsHearingAidAudioCardView2.setToastText(string2);
            settingsHearingAidAudioCardView2.setBtnEnable(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView3 = this.f151058h;
            if (settingsHearingAidAudioCardView3 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView3.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView4 = this.f151059i;
            if (settingsHearingAidAudioCardView4 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView4.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView5 = this.f151058h;
            if (settingsHearingAidAudioCardView5 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView5.setOnClickListener(new qd(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView6 = this.f151059i;
            if (settingsHearingAidAudioCardView6 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView6.setOnClickListener(new rd(this));
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager2 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager2 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            SettingsHearingAidAudioCardView[] settingsHearingAidAudioCardViewArr = new SettingsHearingAidAudioCardView[1];
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView7 = this.f151058h;
            if (settingsHearingAidAudioCardView7 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardViewArr[0] = settingsHearingAidAudioCardView7;
            settingsHearingAidAudioCardViewManager2.a(settingsHearingAidAudioCardViewArr);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager3 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager3 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            SettingsHearingAidAudioCardView[] settingsHearingAidAudioCardViewArr2 = new SettingsHearingAidAudioCardView[1];
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView8 = this.f151059i;
            if (settingsHearingAidAudioCardView8 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardViewArr2[0] = settingsHearingAidAudioCardView8;
            settingsHearingAidAudioCardViewManager3.a(settingsHearingAidAudioCardViewArr2);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager4 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager4 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager4.setPlayFinishedListener(this);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager5 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager5 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager5.b(0);
            TextView textView4 = this.F;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("lastBtn");
                throw null;
            }
            textView4.setVisibility(0);
            TextView textView5 = this.F;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("lastBtn");
                throw null;
            }
            textView5.setOnClickListener(new td(this));
        } else if (i16 == 3) {
            this.f151054J = pd.f151906e;
            TextView textView6 = this.f151055e;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView6.setText(getString(R.string.nwv));
            this.f151058h = new SettingsHearingAidAudioCardView(this);
            this.f151059i = new SettingsHearingAidAudioCardView(this);
            this.f151060m = new SettingsHearingAidAudioCardView(this);
            this.f151061n = new SettingsHearingAidAudioCardView(this);
            FrameLayout frameLayout = this.f151069v;
            if (frameLayout == null) {
                kotlin.jvm.internal.o.o("negativeFrame");
                throw null;
            }
            frameLayout.setVisibility(8);
            FrameLayout frameLayout2 = this.f151068u;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("positiveFrame");
                throw null;
            }
            frameLayout2.setVisibility(8);
            FrameLayout frameLayout3 = this.f151070w;
            if (frameLayout3 == null) {
                kotlin.jvm.internal.o.o("continueFrame");
                throw null;
            }
            frameLayout3.setVisibility(0);
            N6(false);
            this.A = false;
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView9 = this.f151058h;
            if (settingsHearingAidAudioCardView9 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            String string3 = getString(R.string.nww);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            settingsHearingAidAudioCardView9.setName(string3);
            settingsHearingAidAudioCardView9.setChooseType(0);
            String string4 = getString(R.string.nwu);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            settingsHearingAidAudioCardView9.setToastText(string4);
            int i17 = this.I;
            settingsHearingAidAudioCardView9.setSource((i17 != 1 ? i17 != 2 ? i17 != 3 ? i90.a1.f268473f : i90.a1.f268487w : i90.a1.f268485u : i90.a1.f268483s).f268491d);
            settingsHearingAidAudioCardView9.setBtnEnable(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView10 = this.f151059i;
            if (settingsHearingAidAudioCardView10 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            String string5 = getString(R.string.nwx);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            settingsHearingAidAudioCardView10.setName(string5);
            settingsHearingAidAudioCardView10.setChooseType(0);
            String string6 = getString(R.string.nwu);
            kotlin.jvm.internal.o.f(string6, "getString(...)");
            settingsHearingAidAudioCardView10.setToastText(string6);
            int i18 = this.I;
            settingsHearingAidAudioCardView10.setSource((i18 != 1 ? i18 != 2 ? i18 != 3 ? i90.a1.f268473f : i90.a1.f268488x : i90.a1.f268486v : i90.a1.f268484t).f268491d);
            settingsHearingAidAudioCardView10.setBtnEnable(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView11 = this.f151060m;
            if (settingsHearingAidAudioCardView11 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            String string7 = getString(R.string.nwy);
            kotlin.jvm.internal.o.f(string7, "getString(...)");
            settingsHearingAidAudioCardView11.setName(string7);
            settingsHearingAidAudioCardView11.setChooseType(0);
            String string8 = getString(R.string.nwu);
            kotlin.jvm.internal.o.f(string8, "getString(...)");
            settingsHearingAidAudioCardView11.setToastText(string8);
            settingsHearingAidAudioCardView11.setBtnEnable(false);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView12 = this.f151061n;
            if (settingsHearingAidAudioCardView12 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            String string9 = getString(R.string.nwz);
            kotlin.jvm.internal.o.f(string9, "getString(...)");
            settingsHearingAidAudioCardView12.setName(string9);
            settingsHearingAidAudioCardView12.setChooseType(0);
            String string10 = getString(R.string.nwu);
            kotlin.jvm.internal.o.f(string10, "getString(...)");
            settingsHearingAidAudioCardView12.setToastText(string10);
            int i19 = this.I;
            settingsHearingAidAudioCardView12.setSource((i19 != 1 ? i19 != 2 ? i19 != 3 ? i90.a1.f268473f : i90.a1.f268482r : i90.a1.f268479o : i90.a1.f268476i).f268491d);
            settingsHearingAidAudioCardView12.setBtnEnable(false);
            WeButton weButton3 = this.f151064q;
            if (weButton3 == null) {
                kotlin.jvm.internal.o.o("continueBtn");
                throw null;
            }
            weButton3.setOnClickListener(new de(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView13 = this.f151058h;
            if (settingsHearingAidAudioCardView13 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView13.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView14 = this.f151059i;
            if (settingsHearingAidAudioCardView14 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView14.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView15 = this.f151060m;
            if (settingsHearingAidAudioCardView15 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            settingsHearingAidAudioCardView15.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView16 = this.f151061n;
            if (settingsHearingAidAudioCardView16 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            settingsHearingAidAudioCardView16.setClickable(true);
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView17 = this.f151058h;
            if (settingsHearingAidAudioCardView17 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView17.setOnClickListener(new zd(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView18 = this.f151059i;
            if (settingsHearingAidAudioCardView18 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView18.setOnClickListener(new ae(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView19 = this.f151060m;
            if (settingsHearingAidAudioCardView19 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            settingsHearingAidAudioCardView19.setOnClickListener(new be(this));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView20 = this.f151061n;
            if (settingsHearingAidAudioCardView20 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            settingsHearingAidAudioCardView20.setOnClickListener(new ce(this));
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager6 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager6 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            SettingsHearingAidAudioCardView[] settingsHearingAidAudioCardViewArr3 = new SettingsHearingAidAudioCardView[2];
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView21 = this.f151058h;
            if (settingsHearingAidAudioCardView21 == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardViewArr3[0] = settingsHearingAidAudioCardView21;
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView22 = this.f151059i;
            if (settingsHearingAidAudioCardView22 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardViewArr3[1] = settingsHearingAidAudioCardView22;
            settingsHearingAidAudioCardViewManager6.a(settingsHearingAidAudioCardViewArr3);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager7 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager7 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            SettingsHearingAidAudioCardView[] settingsHearingAidAudioCardViewArr4 = new SettingsHearingAidAudioCardView[2];
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView23 = this.f151060m;
            if (settingsHearingAidAudioCardView23 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            settingsHearingAidAudioCardViewArr4[0] = settingsHearingAidAudioCardView23;
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView24 = this.f151061n;
            if (settingsHearingAidAudioCardView24 == null) {
                kotlin.jvm.internal.o.o("audioCardView4");
                throw null;
            }
            settingsHearingAidAudioCardViewArr4[1] = settingsHearingAidAudioCardView24;
            settingsHearingAidAudioCardViewManager7.a(settingsHearingAidAudioCardViewArr4);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager8 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager8 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager8.setPlayFinishedListener(this);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager9 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager9 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager9.b(0);
            TextView textView7 = this.F;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("lastBtn");
                throw null;
            }
            textView7.setVisibility(0);
            TextView textView8 = this.F;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("lastBtn");
                throw null;
            }
            textView8.setOnClickListener(new vd(this));
        }
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (is4.a.D(context)) {
            TextView textView9 = this.f151055e;
            if (textView9 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            com.tencent.mm.ui.wj.e(textView9, (int) (is4.a.f(getContext(), R.dimen.f36536dg) / is4.a.m(getContext())));
            TextView textView10 = this.F;
            if (textView10 == null) {
                kotlin.jvm.internal.o.o("lastBtn");
                throw null;
            }
            com.tencent.mm.ui.wj.d(textView10, (int) (is4.a.f(getContext(), R.dimen.f36535df) / is4.a.m(getContext())));
            LinearLayout linearLayout = this.f151071x;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("btnArray");
                throw null;
            }
            com.tencent.mm.ui.wj.d(linearLayout, (int) (is4.a.f(getContext(), R.dimen.f36537dh) / is4.a.m(getContext())));
            TextView textView11 = this.f151055e;
            if (textView11 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView11.setTextSize(0, is4.a.f(getContext(), R.dimen.amr) / is4.a.m(getContext()));
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager10 = this.f151057g;
            if (settingsHearingAidAudioCardViewManager10 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            com.tencent.mm.ui.wj.e(settingsHearingAidAudioCardViewManager10, (int) (is4.a.f(getContext(), R.dimen.f36535df) / is4.a.m(getContext())));
            TextView textView12 = this.f151056f;
            if (textView12 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            com.tencent.mm.ui.wj.e(textView12, (int) (is4.a.f(getContext(), R.dimen.f36518cz) / is4.a.m(getContext())));
        }
        ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).f374729h = new xd(this);
        this.A5 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidTestUI$registerListener$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("isGetFocus", false) : false;
                SettingsHearingAidTestUI settingsHearingAidTestUI = this.f151075a;
                settingsHearingAidTestUI.f151074z5 = booleanExtra;
                if (settingsHearingAidTestUI.f151074z5) {
                    return;
                }
                SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager11 = settingsHearingAidTestUI.f151057g;
                if (settingsHearingAidAudioCardViewManager11 != null) {
                    settingsHearingAidAudioCardViewManager11.c();
                } else {
                    kotlin.jvm.internal.o.o("audioCardManager");
                    throw null;
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter("hearing_aid_message");
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.A5;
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
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = this.f151057g;
        if (settingsHearingAidAudioCardViewManager == null) {
            kotlin.jvm.internal.o.o("audioCardManager");
            throw null;
        }
        settingsHearingAidAudioCardViewManager.c();
        u4.d dVarA = u4.d.a(this);
        BroadcastReceiver broadcastReceiver = this.A5;
        if (broadcastReceiver == null) {
            kotlin.jvm.internal.o.o("receiver");
            throw null;
        }
        dVarA.d(broadcastReceiver);
        if (this.H == 1) {
            ((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).fa();
            up3.x xVar = (up3.x) ((i90.y0) bv4.n0.c(i90.y0.class));
            xVar.aa().setStreamVolume(3, xVar.f374725d, 4);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 == 4) {
            setResult(0);
            finish();
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
