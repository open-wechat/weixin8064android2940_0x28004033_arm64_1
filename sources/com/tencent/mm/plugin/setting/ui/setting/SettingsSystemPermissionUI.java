package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ls35/k;", "mStatusBarHeightCallback", "Ls35/k;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SettingsSystemPermissionUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final List f151290e = ph5.c0.i(Integer.valueOf(R.id.f40667cu3), Integer.valueOf(R.id.f40668cu4), Integer.valueOf(R.id.cu5), Integer.valueOf(R.id.cu6), Integer.valueOf(R.id.cu7), Integer.valueOf(R.id.cu8), Integer.valueOf(R.id.cu9));

    /* renamed from: f, reason: collision with root package name */
    public final List f151291f = ph5.c0.i(Integer.valueOf(R.id.a4g), Integer.valueOf(R.id.a4h), Integer.valueOf(R.id.a4i), Integer.valueOf(R.id.a4j), Integer.valueOf(R.id.a4k), Integer.valueOf(R.id.a4l), Integer.valueOf(R.id.a4m));

    /* renamed from: g, reason: collision with root package name */
    public View f151292g;
    private s35.k mStatusBarHeightCallback;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45464cm5;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.kti);
        View viewFindViewById2 = findViewById(R.id.ktc);
        View viewFindViewById3 = findViewById(R.id.ktn);
        View viewFindViewById4 = findViewById(R.id.ktk);
        View viewFindViewById5 = findViewById(R.id.ktm);
        View viewFindViewById6 = findViewById(R.id.kt9);
        boolean z16 = false;
        for (Map.Entry entry : ((LinkedHashMap) ph5.c1.k(new oh5.l("android.permission.ACCESS_FINE_LOCATION", viewFindViewById), new oh5.l("android.permission.READ_CONTACTS", viewFindViewById2), new oh5.l("android.permission.READ_EXTERNAL_STORAGE", viewFindViewById3), new oh5.l("android.permission.RECORD_AUDIO", viewFindViewById4), new oh5.l("android.permission.ACTIVITY_RECOGNITION", viewFindViewById5), new oh5.l("android.permission.CAMERA", viewFindViewById6))).entrySet()) {
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (pp4.u.h(getContext(), str)) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z16 = true;
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (z16) {
            View viewFindViewById7 = findViewById(R.id.gth);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById7, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById8 = findViewById(R.id.kcb);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById8, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById9 = findViewById(R.id.gth);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById9, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById10 = findViewById(R.id.kcb);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById10, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById10.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = 102L;
        userPrivacySettingClientReportStruct.f58607i = userPrivacySettingClientReportStruct.b("DeviceID", vn.w0.c(), true);
        userPrivacySettingClientReportStruct.f58608j = userPrivacySettingClientReportStruct.b("CurrentPrivacyFullStatus", ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ya(), true);
        userPrivacySettingClientReportStruct.k();
        Iterator it = this.f151290e.iterator();
        while (it.hasNext()) {
            View viewFindViewById11 = findViewById(((Number) it.next()).intValue());
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById11, arrayList7.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById11.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Iterator it5 = this.f151291f.iterator();
        while (it5.hasNext()) {
            View viewFindViewById12 = findViewById(((Number) it5.next()).intValue());
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById12, arrayList8.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById12.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById12, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        findViewById(R.id.nuo).setOnClickListener(new yl(this));
        findViewById(R.id.ktn).setOnClickListener(new zl(this));
        viewFindViewById2.setOnClickListener(new am(this));
        viewFindViewById6.setOnClickListener(new bm(this));
        viewFindViewById4.setOnClickListener(new cm(this));
        viewFindViewById5.setOnClickListener(new dm(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        customfixStatusbar(true);
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.f39176ei);
        this.f151292g = viewFindViewById;
        if (viewFindViewById != null && s35.m.f351716g) {
            s35.m mVarB = s35.m.b(this);
            xl xlVar = new xl(this);
            this.mStatusBarHeightCallback = xlVar;
            mVarB.d(xlVar);
            getWindow().getDecorView().requestApplyInsets();
            s35.n.e(getWindow());
        }
        setNavigationbarColor(getResources().getColor(R.color.f35332c));
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.f35332c));
        setActionbarElementColor(getContext().getResources().getColor(R.color.FG_0));
        setBackBtn(new em(this));
        com.tencent.mm.ui.oj.o0(((TextView) findViewById(R.id.obc)).getPaint(), 0.8f);
        supportLightStatusBar();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        View viewFindViewById2 = findViewById(R.id.gth);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ScrollView");
        ((ScrollView) viewFindViewById2).setOnScrollChangeListener(new fm(this, c0Var));
        Integer[] numArr = {Integer.valueOf(R.id.gtc), Integer.valueOf(R.id.gtd)};
        for (int i16 = 0; i16 < 2; i16++) {
            TextView textView = (TextView) findViewById(numArr[i16].intValue());
            if (textView != null) {
                textView.setOnClickListener(new gm(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }
}
