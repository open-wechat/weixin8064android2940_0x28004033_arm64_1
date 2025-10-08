package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class SightUploadUI extends MMActivity {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f156894w = 0;

    /* renamed from: e, reason: collision with root package name */
    public SnsEditText f156895e;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f156897g;

    /* renamed from: i, reason: collision with root package name */
    public SnsSightUploadSayFooter f156899i;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f156904q;

    /* renamed from: v, reason: collision with root package name */
    public DisplayMetrics f156909v;

    /* renamed from: f, reason: collision with root package name */
    public z4 f156896f = null;

    /* renamed from: h, reason: collision with root package name */
    public String f156898h = "";

    /* renamed from: m, reason: collision with root package name */
    public String f156900m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f156901n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f156902o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f156903p = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f156905r = false;

    /* renamed from: s, reason: collision with root package name */
    public int f156906s = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f156907t = false;

    /* renamed from: u, reason: collision with root package name */
    public long f156908u = 0;

    public static /* synthetic */ SnsEditText K6(SightUploadUI sightUploadUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsEditText snsEditText = sightUploadUI.f156895e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        return snsEditText;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        return R.layout.ctl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsEditText snsEditText = (SnsEditText) findViewById(R.id.n7y);
        this.f156895e = snsEditText;
        snsEditText.getInputExtras(true).putInt("wechat_scene", 3);
        this.f156895e.getInputExtras(true).putBoolean("if_support_wx_emoji", true);
        this.f156895e.postDelayed(new n8(this, this.f156909v.widthPixels - (this.f156895e.getPaddingLeft() + this.f156897g.getPaddingRight())), 100L);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("Kdescription"))) {
            this.f156895e.setText(getIntent().getStringExtra("Kdescription"));
        }
        this.f156895e.setBackListener(new o8(this));
        SnsSightUploadSayFooter snsSightUploadSayFooter = (SnsSightUploadSayFooter) findViewById(R.id.m9x);
        this.f156899i = snsSightUploadSayFooter;
        snsSightUploadSayFooter.setMMEditText(this.f156895e);
        this.f156899i.setVisibility(0);
        setBackBtn(new p8(this));
        if (getIntent().getBooleanExtra("KSightDraftEntrance", true)) {
            addIconOptionMenu(1, R.raw.sight_draft_menu, new r8(this));
        }
        addTextOptionMenu(0, getString(R.string.f46523ya), new t8(this), null, com.tencent.mm.ui.xa.BLACK);
        enableOptionMenu(true);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
            return;
        }
        if (i16 == 6 || i16 == 5 || i16 == 10) {
            SnsSightUploadSayFooter snsSightUploadSayFooter = this.f156899i;
            snsSightUploadSayFooter.getClass();
            SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            } else {
                if (i16 == 10) {
                    snsSightUploadSayFooter.f157613s.d(i16, i17, intent);
                } else if (i16 == 5) {
                    snsSightUploadSayFooter.f157612r.b(i16, i17, intent, null);
                }
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
            }
        }
        if (i16 == 5) {
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
                return;
            }
            int intExtra = intent.getIntExtra("Ktag_range_index", 0);
            if (intExtra >= 2) {
                this.f156900m = intent.getStringExtra("Klabel_name_list");
                this.f156901n = intent.getStringExtra("Kother_user_name_list");
                List listAsList = Arrays.asList(this.f156900m.split(","));
                List<String> listAsList2 = !com.tencent.mm.sdk.platformtools.x8.K0(this.f156901n) ? Arrays.asList(this.f156901n.split(",")) : null;
                SnsMethodCalculate.markStartTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
                this.f156904q = new ArrayList();
                if (listAsList != null && listAsList.size() > 0) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        List<String> listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e((String) it.next()));
                        if (listJ == null || listJ.size() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightUploadUI", "dz: getContactNamesFromLabels,namelist get bu label is null", null);
                            break;
                        }
                        for (String str : listJ) {
                            if (!this.f156904q.contains(str)) {
                                this.f156904q.add(str);
                            }
                        }
                    }
                }
                if (listAsList != null) {
                    Iterator it5 = listAsList.iterator();
                    int i18 = 0;
                    while (it5.hasNext()) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) it5.next())) {
                            i18++;
                        }
                    }
                    this.f156902o = i18;
                }
                this.f156903p = 0;
                if (listAsList2 != null && listAsList2.size() > 0) {
                    for (String str2 : listAsList2) {
                        if (!this.f156904q.contains(str2)) {
                            this.f156904q.add(str2);
                            this.f156903p++;
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getContactNamesFromLabelsAndOtherUserName", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
                if (intExtra == 2) {
                    this.f156905r = false;
                } else {
                    this.f156905r = true;
                }
            }
            if (1 == intExtra) {
                this.f156906s = 1;
            } else {
                this.f156906s = 0;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        qo4.l1.f(this);
        super.onCreate(bundle);
        this.f156909v = getResources().getDisplayMetrics();
        i9 i9Var = new i9(this);
        this.f156896f = i9Var;
        i9Var.i(bundle);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pm_);
        this.f156897g = linearLayout;
        linearLayout.addView(this.f156896f.b());
        setMMTitle(R.string.jg9);
        getSupportActionBar().w(getResources().getDrawable(R.color.f35550f3));
        this.f156907t = getIntent().getBooleanExtra("KSnsPostManu", false);
        this.f156908u = getIntent().getLongExtra("KTouchCameraTime", 0L);
        initView();
        qo4.l1.c(this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        super.onDestroy();
        ((i9) this.f156896f).e();
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f156899i;
        snsSightUploadSayFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SightLocationWidget sightLocationWidget = snsSightUploadSayFooter.f157613s;
        sightLocationWidget.getClass();
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        ru0.e eVar = sightLocationWidget.E;
        if (eVar != null) {
            ((ru0.p) eVar).k(sightLocationWidget.H);
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsSightUploadSayFooter snsSightUploadSayFooter2 = this.f156899i;
        snsSightUploadSayFooter2.getClass();
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        ChatFooterPanel chatFooterPanel = snsSightUploadSayFooter2.f157609o;
        if (chatFooterPanel != null) {
            chatFooterPanel.l();
            snsSightUploadSayFooter2.f157609o.a();
        }
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        super.onPause();
        hideVKB();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        super.onResume();
        SnsSightUploadSayFooter snsSightUploadSayFooter = this.f156899i;
        snsSightUploadSayFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        if (snsSightUploadSayFooter.f157609o.getVisibility() == 8) {
            snsSightUploadSayFooter.f157608n.showVKB();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
    }
}
