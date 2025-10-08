package com.tencent.mm.plugin.teenmode.ui;

import android.app.Activity;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTeenModeChangeEvent;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.nh5;
import wq4.qq2;
import wq4.s76;

/* loaded from: classes7.dex */
public class SettingsTeenModeMainFinder extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f162982h = 0;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f162983e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f162984f;

    /* renamed from: g, reason: collision with root package name */
    public int f162985g = 2;

    public static String K6() {
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.jsv);
    }

    public final void L6() {
        int i16;
        TextView textView = (TextView) findViewById(R.id.o0e);
        TextView textView2 = (TextView) findViewById(R.id.o0g);
        View viewFindViewById = findViewById(R.id.nzv);
        View viewFindViewById2 = findViewById(R.id.nzq);
        textView.setContentDescription(K6());
        textView.setText(K6());
        textView2.setContentDescription(getString(R.string.jsy));
        textView2.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.jsy));
        this.f162983e.setVisibility(8);
        this.f162984f.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i17 = this.f162985g;
        if (i17 == 1) {
            this.f162983e.setVisibility(0);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (((w2) d05.z.f207384a.a(activity).a(w2.class)).f163272h.getList(2).isEmpty()) {
                i16 = R.string.f49090js0;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                Object[] array = arrayList4.toArray();
                i16 = R.string.f49090js0;
                ie0.a.d(viewFindViewById, array, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView.setContentDescription(getString(i16) + K6());
        } else if (i17 == 2) {
            this.f162984f.setVisibility(0);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainFinder", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setContentDescription(getString(R.string.f49090js0) + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.jsy));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMainFinder", "doSaveConfig: write teenMode range %s", Integer.valueOf(this.f162985g));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_FINDER_RANGE_INT_SYNC, Integer.valueOf(this.f162985g));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cm_;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = "";
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        d05.u uVar = d05.u.f207372a;
        w2 w2Var = (w2) uVar.c(getContext()).a(w2.class);
        w2Var.getClass();
        qq2 qq2VarB3 = ((FinderTeenModeLimitVM) ((yp2.c) uVar.e(pp2.f5.class).c(yp2.c.class))).B3();
        w2Var.f163272h = qq2VarB3;
        w2Var.f163269e = qq2VarB3.getInteger(1);
        int i16 = 0;
        w2Var.f163268d = w2Var.f163272h.getInteger(0);
        w2Var.f163270f = w2Var.f163272h.getLong(3);
        com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeContentManageUIC", "initSelectedContent: origin teenagerInfo selectedBirthMon=" + w2Var.f163269e + ", selectedBirthYear=" + w2Var.f163268d + ", selectContentFlag=" + w2Var.f163270f, null);
        if (w2Var.f163272h.getList(2).size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderTeenModeContentManageUIC", "initSelectedContent: teenagerInfo is null", null);
        } else {
            w2Var.B3();
            if (((l44.a0) bv4.n0.c(l44.a0.class)).A2()) {
                TextView textView = (TextView) w2Var.getActivity().findViewById(R.id.nzn);
                Activity context = w2Var.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                try {
                    if (Settings.Secure.getInt(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver(), "minors_mode", 0) == 1) {
                        i16 = Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TeenModeUtil", "Setting not found: " + e16.getMessage(), null);
                }
                if (i16 == 1) {
                    str = "0~2 \u5c81";
                } else if (i16 == 2) {
                    str = "3~7 \u5c81";
                } else if (i16 == 3) {
                    str = "8~11 \u5c81";
                } else if (i16 == 4) {
                    str = "12~15 \u5c81";
                } else if (i16 == 5) {
                    str = "16~17 \u5c81";
                }
                textView.setText(str);
            }
        }
        this.f162983e = (WeImageView) findViewById(R.id.o0d);
        this.f162984f = (WeImageView) findViewById(R.id.o0f);
        this.f162985g = ((l44.a0) bv4.n0.c(l44.a0.class)).X7();
        L6();
        ((View) this.f162983e.getParent()).setOnClickListener(new d5(this));
        ((View) this.f162984f.getParent()).setOnClickListener(new e5(this));
        findViewById(R.id.o0j).setOnClickListener(new f5(this));
        findViewById(R.id.o0k).setOnClickListener(new g5(this));
        setBackBtn(new h5(this));
        String string = getString(R.string.o_m);
        SpannableString spannableString = new SpannableString(string);
        int length = string.length() - 2;
        int length2 = string.length();
        if (length > 0) {
            spannableString.setSpan(new i5(this), length, length2, 33);
            TextView textView2 = (TextView) findViewById(R.id.nzq);
            textView2.setText(spannableString);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        s76 s76Var = new s76();
        s76Var.f409668d = this.f162985g;
        if (((m44.t1) bv4.n0.c(m44.t1.class)).f302564h != null) {
            nh5 nh5Var = new nh5();
            s76Var.f409669e = nh5Var;
            nh5Var.d(((m44.t1) bv4.n0.c(m44.t1.class)).f302564h.getBytes());
        }
        s76Var.f409670f = ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i;
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(223, s76Var));
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        FinderTeenModeChangeEvent finderTeenModeChangeEvent = new FinderTeenModeChangeEvent();
        finderTeenModeChangeEvent.f51677g.f213412a = 2;
        finderTeenModeChangeEvent.e();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(w2.class);
    }
}
