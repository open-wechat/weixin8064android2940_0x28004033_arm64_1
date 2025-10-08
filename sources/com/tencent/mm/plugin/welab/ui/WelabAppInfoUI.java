package com.tencent.mm.plugin.welab.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.welab.ui.widget.WelabRoundCornerImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import dl4.q;
import dl4.y;
import fl4.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import jl4.a;
import kl4.b;
import kl4.d;
import kl4.e;
import kl4.f;
import lv0.b0;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.av3;
import wq4.bv3;

/* loaded from: classes9.dex */
public class WelabAppInfoUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f177887e;

    /* renamed from: f, reason: collision with root package name */
    public a f177888f;

    /* renamed from: g, reason: collision with root package name */
    public int f177889g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f177890h;

    /* renamed from: i, reason: collision with root package name */
    public WelabRoundCornerImageView f177891i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f177892m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f177893n;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f177894o;

    /* renamed from: p, reason: collision with root package name */
    public View f177895p;

    /* renamed from: q, reason: collision with root package name */
    public Button f177896q;

    /* renamed from: r, reason: collision with root package name */
    public View f177897r;

    /* renamed from: s, reason: collision with root package name */
    public MMSwitchBtn f177898s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f177899t;

    /* renamed from: u, reason: collision with root package name */
    public View f177900u;

    /* renamed from: v, reason: collision with root package name */
    public View f177901v;

    /* renamed from: w, reason: collision with root package name */
    public f f177902w;

    /* renamed from: x, reason: collision with root package name */
    public final View.OnClickListener f177903x = new e(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d__;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        if (this.f177888f == null) {
            m2.e("WelabAppInfoUI", "info is null", null);
            return;
        }
        setMMTitleVisibility(8);
        Window window = getWindow();
        window.clearFlags(201326592);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.aav));
        if (getSupportActionBar() != null) {
            getSupportActionBar().j().setBackgroundColor(getResources().getColor(R.color.aav));
        }
        setBackBtn(new kl4.a(this));
        this.f177891i = (WelabRoundCornerImageView) findViewById(R.id.a19);
        this.f177892m = (TextView) findViewById(R.id.obc);
        this.f177893n = (TextView) findViewById(R.id.ns9);
        this.f177894o = (RecyclerView) findViewById(R.id.hat);
        this.f177895p = findViewById(R.id.f39964a20);
        this.f177896q = (Button) findViewById(R.id.kio);
        this.f177897r = findViewById(R.id.e0k);
        this.f177898s = (MMSwitchBtn) findViewById(R.id.btf);
        this.f177899t = (TextView) findViewById(R.id.ntu);
        this.f177900u = findViewById(R.id.njf);
        this.f177901v = findViewById(R.id.kib);
        this.f177894o.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f177894o.setOverScrollMode(2);
        f fVar = new f(this);
        this.f177902w = fVar;
        this.f177894o.setAdapter(fVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setIsDarkActionbarBg(true);
        hideActionbarLine();
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("para_appid");
            this.f177887e = stringExtra;
            a aVarB = q.f214902c.b(stringExtra);
            this.f177888f = aVarB;
            this.f177889g = aVarB.field_Switch;
            this.f177890h = getIntent().getIntExtra("para_from_with_red_point", 0) == 1;
        }
        initView();
        y.b(this.f177887e, 2, this.f177890h);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f177889g != this.f177888f.field_Switch) {
            q qVar = q.f214902c;
            m2.j("WelabAppInfoUI", "update welab info [%b] originSwitch[%d] newSwitch[%d]", Boolean.valueOf(qVar.c().update(this.f177888f, new String[0])), Integer.valueOf(this.f177889g), Integer.valueOf(this.f177888f.field_Switch));
            this.f177889g = this.f177888f.field_Switch;
            bv3 bv3Var = new bv3();
            av3 av3Var = new av3();
            a aVar = this.f177888f;
            av3Var.f395121d = aVar.field_bItemFromXExpt == 1 ? 0 : x8.D1(aVar.field_expId, 0);
            a aVar2 = this.f177888f;
            av3Var.f395122e = aVar2.field_LabsAppId;
            av3Var.f395123f = aVar2.field_Switch != 2 ? 2 : 1;
            bv3Var.f395941d.add(av3Var);
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(207, bv3Var));
            y.b(this.f177887e, this.f177888f.field_Switch == 2 ? 4 : 5, this.f177890h);
            if (this.f177888f.field_Switch == 2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f177888f);
                qVar.f(arrayList);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws NoSuchFieldException, Resources.NotFoundException {
        String strYc;
        super.onResume();
        if (!this.f177888f.G0()) {
            View view = this.f177895p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (this.f177888f.field_Type != 1) {
            View view2 = this.f177895p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f177895p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setAppSiwtch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f177899t.setText(getResources().getString(R.string.l_b) + this.f177888f.D0("field_Title"));
            SharedPreferences sharedPreferences = getSharedPreferences(getPackageName() + "_preferences", 0);
            this.f177898s.setEnabled(true);
            if (this.f177888f.field_Switch == 2) {
                sharedPreferences.edit().putBoolean("switch_" + this.f177888f.field_LabsAppId, true).commit();
                this.f177898s.setCheck(true);
            } else {
                sharedPreferences.edit().putBoolean("switch_" + this.f177888f.field_LabsAppId, false).commit();
                this.f177898s.setCheck(false);
            }
            this.f177898s.setSwitchListener(new b(this));
        }
        if (this.f177888f.G0()) {
            this.f177896q.setText(getResources().getString(R.string.l__) + this.f177888f.D0("field_Title"));
            if (this.f177888f.field_Type == 1) {
                this.f177896q.setVisibility(8);
            } else {
                this.f177896q.setVisibility(0);
                this.f177896q.setOnClickListener(new kl4.c(this));
            }
        } else {
            this.f177896q.setVisibility(8);
        }
        this.f177892m.setText(q.f214902c.a(this.f177888f));
        this.f177893n.setText(this.f177888f.D0("field_Introduce"));
        if (this.f177888f.G0()) {
            View view4 = this.f177897r;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setFeedbackState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setFeedbackState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f177897r.setOnClickListener(new d(this));
        } else {
            View view5 = this.f177897r;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setFeedbackState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setFeedbackState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f177888f.G0()) {
            View view6 = this.f177900u;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = this.f177901v;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view8 = this.f177900u;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = this.f177901v;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/welab/ui/WelabAppInfoUI", "setLabWarningState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String strD0 = this.f177888f.D0("field_ImgUrl_android");
        if (TextUtils.isEmpty(strD0)) {
            strD0 = this.f177888f.D0("field_ImgUrl");
        }
        List listAsList = TextUtils.isEmpty(strD0) ? Collections.EMPTY_LIST : Arrays.asList(strD0.split(";"));
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty((String) it.next())) {
                it.remove();
            }
        }
        if (listAsList.isEmpty()) {
            this.f177894o.setVisibility(8);
        } else {
            this.f177894o.setVisibility(0);
            f fVar = this.f177902w;
            fVar.f291331d = listAsList;
            fVar.notifyDataSetChanged();
        }
        this.f177891i.setCornerRadiusPercent(0.5f);
        vu0.a aVarB = vu0.a.b();
        q qVar = q.f214902c;
        a aVar = this.f177888f;
        qVar.getClass();
        w wVarE = qVar.e(aVar.field_LabsAppId);
        if (wVarE != null) {
            strYc = wVarE.Yc(aVar.field_LabsAppId);
            m2.j("WelabMgr", "get icon url from opener , appid %s, url %s", aVar.field_LabsAppId, strYc);
        } else {
            strYc = "";
        }
        if (TextUtils.isEmpty(strYc)) {
            strYc = aVar.field_Icon;
        }
        aVarB.h(strYc, this.f177891i, qVar.f214904b);
    }
}
