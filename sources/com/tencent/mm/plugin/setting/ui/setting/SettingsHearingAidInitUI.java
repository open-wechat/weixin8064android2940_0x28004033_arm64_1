package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@p55.d(1)
/* loaded from: classes7.dex */
public final class SettingsHearingAidInitUI extends MMActivity {

    /* renamed from: s */
    public static final /* synthetic */ int f151026s = 0;

    /* renamed from: e */
    public TextView f151027e;

    /* renamed from: f */
    public TextView f151028f;

    /* renamed from: g */
    public TextView f151029g;

    /* renamed from: h */
    public TextView f151030h;

    /* renamed from: i */
    public TextView f151031i;

    /* renamed from: m */
    public LinearLayout f151032m;

    /* renamed from: n */
    public Button f151033n;

    /* renamed from: o */
    public Button f151034o;

    /* renamed from: p */
    public TextView f151035p;

    /* renamed from: q */
    public boolean f151036q;

    /* renamed from: z5 */
    public ho4.j0 f151038z5;
    public final jp A5 = new jp(this);

    /* renamed from: r */
    public final boolean f151037r = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_HEARING_AID_AUTO_PLAY_SWITCH_BOOLEAN, true);

    public static final void a(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        i90.m0 m0Var;
        settingsHearingAidInitUI.getClass();
        i90.m0 m0VarMa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma();
        i90.m0 m0VarSa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).sa();
        i90.m0 m0VarYa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "current select mode is " + m0VarMa + ", " + m0VarSa + ", " + m0VarYa, null);
        if (settingsHearingAidInitUI.f151036q || (m0VarSa == (m0Var = i90.m0.f268528e) && m0VarYa == m0Var)) {
            Intent intent = new Intent();
            intent.setClass(settingsHearingAidInitUI, SettingsHearingAidTestEnvironmentUI.class);
            intent.putExtra("audio_test_type", 1);
            intent.putExtra("audio_auto_play", settingsHearingAidInitUI.f151037r);
            settingsHearingAidInitUI.startActivityForResult(intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClass(settingsHearingAidInitUI, SettingsHearingAidFinishUI.class);
        StringBuilder sb6 = new StringBuilder("current select mode is ");
        sb6.append(m0VarSa != m0Var ? m0VarSa.name() : m0VarYa.name());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", sb6.toString(), null);
        intent2.putExtra("audio_mode", m0VarSa != m0Var ? m0VarSa.name() : m0VarYa.name());
        intent2.putExtra("process_is_from_init", true);
        settingsHearingAidInitUI.startActivityForResult(intent2);
    }

    public final void K6() {
        i90.m0 m0VarMa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma();
        ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).sa();
        ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya();
        Button button = this.f151033n;
        if (button == null) {
            kotlin.jvm.internal.o.o("startBtn");
            throw null;
        }
        button.setText(getString(R.string.nwq));
        if (m0VarMa != i90.m0.f268528e) {
            M6(false);
            Button button2 = this.f151033n;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("startBtn");
                throw null;
            }
            button2.setVisibility(8);
            Button button3 = this.f151034o;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
            button3.setVisibility(0);
            TextView textView = this.f151027e;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView.setText(getString(R.string.nwn));
            TextView textView2 = this.f151035p;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("funcBtn");
                throw null;
            }
            textView2.setText(getString(R.string.nwp));
            TextView textView3 = this.f151035p;
            if (textView3 != null) {
                textView3.setOnClickListener(new cd(this));
                return;
            } else {
                kotlin.jvm.internal.o.o("funcBtn");
                throw null;
            }
        }
        M6(true);
        TextView textView4 = this.f151027e;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("titleTV");
            throw null;
        }
        textView4.setText(getString(R.string.nws));
        Button button4 = this.f151033n;
        if (button4 == null) {
            kotlin.jvm.internal.o.o("startBtn");
            throw null;
        }
        button4.setVisibility(0);
        Button button5 = this.f151034o;
        if (button5 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        button5.setVisibility(8);
        TextView textView5 = this.f151035p;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("funcBtn");
            throw null;
        }
        textView5.setVisibility(4);
        TextView textView6 = this.f151035p;
        if (textView6 != null) {
            textView6.setOnClickListener(null);
        } else {
            kotlin.jvm.internal.o.o("funcBtn");
            throw null;
        }
    }

    public final void L6(boolean z16, int i16) {
        if (z16) {
            LinearLayout linearLayout = this.f151032m;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("BtnContainer");
                throw null;
            }
            linearLayout.setVisibility(0);
        }
        if (i16 == -1) {
            setResult(-1);
            finish();
        } else {
            if (i16 != 0) {
                return;
            }
            LinearLayout linearLayout2 = this.f151032m;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            } else {
                kotlin.jvm.internal.o.o("BtnContainer");
                throw null;
            }
        }
    }

    public final void M6(boolean z16) {
        if (z16) {
            TextView textView = this.f151028f;
            if (textView == null) {
                kotlin.jvm.internal.o.o("descTV");
                throw null;
            }
            textView.setVisibility(8);
            TextView textView2 = this.f151029g;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("descTV_1");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.f151030h;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("descTV_2");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.f151031i;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("descTV_3");
                throw null;
            }
            textView4.setVisibility(0);
            View viewFindViewById = findViewById(R.id.sqt);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.squ);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = findViewById(R.id.sqv);
            if (viewFindViewById3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView5 = this.f151028f;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("descTV");
            throw null;
        }
        textView5.setVisibility(0);
        TextView textView6 = this.f151029g;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("descTV_1");
            throw null;
        }
        textView6.setVisibility(8);
        TextView textView7 = this.f151030h;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("descTV_2");
            throw null;
        }
        textView7.setVisibility(8);
        TextView textView8 = this.f151031i;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("descTV_3");
            throw null;
        }
        textView8.setVisibility(8);
        View viewFindViewById4 = findViewById(R.id.sqt);
        if (viewFindViewById4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById5 = findViewById(R.id.squ);
        if (viewFindViewById5 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById6 = findViewById(R.id.sqv);
        if (viewFindViewById6 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI", "updateDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ebb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        this.f151036q = intent != null ? intent.getBooleanExtra("audio_is_reoptimize", false) : false;
        L6(intent != null ? intent.getBooleanExtra("audio_test_abandon", false) : false, i17);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new dd(this));
        TextView textView = (TextView) findViewById(R.id.odf);
        if (textView != null) {
            com.tencent.mm.ui.oj.p0(textView.getPaint());
        }
        View viewFindViewById = findViewById(R.id.h6y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.odf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151027e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cut);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f151028f = textView2;
        textView2.setVisibility(8);
        View viewFindViewById4 = findViewById(R.id.sqy);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f151029g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.sqz);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f151030h = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.sr0);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f151031i = (TextView) viewFindViewById6;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (is4.a.D(context)) {
            TextView textView3 = this.f151029g;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("descTV_1");
                throw null;
            }
            textView3.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
            TextView textView4 = this.f151030h;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("descTV_2");
                throw null;
            }
            textView4.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
            TextView textView5 = this.f151031i;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("descTV_3");
                throw null;
            }
            textView5.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
            TextView textView6 = this.f151028f;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("descTV");
                throw null;
            }
            textView6.setTextSize(0, is4.a.f(getContext(), R.dimen.r) * is4.a.m(getContext()));
            TextView textView7 = this.f151027e;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView7.setTextSize(0, is4.a.f(getContext(), R.dimen.h5) / is4.a.m(getContext()));
            TextView textView8 = this.f151027e;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            com.tencent.mm.ui.wj.e(textView8, (int) (is4.a.f(getContext(), R.dimen.dv) * is4.a.m(getContext())));
            TextView textView9 = this.f151027e;
            if (textView9 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            com.tencent.mm.ui.wj.b(textView9);
            TextView textView10 = this.f151028f;
            if (textView10 == null) {
                kotlin.jvm.internal.o.o("descTV");
                throw null;
            }
            com.tencent.mm.ui.wj.e(textView10, (int) (is4.a.f(getContext(), R.dimen.bj) * is4.a.m(getContext())));
            TextView textView11 = this.f151028f;
            if (textView11 == null) {
                kotlin.jvm.internal.o.o("descTV");
                throw null;
            }
            com.tencent.mm.ui.wj.b(textView11);
        }
        View viewFindViewById7 = findViewById(R.id.b09);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f151032m = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.ngc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f151033n = (Button) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f151034o = (Button) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.t7e);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f151035p = (TextView) viewFindViewById10;
        K6();
        Button button = this.f151033n;
        if (button == null) {
            kotlin.jvm.internal.o.o("startBtn");
            throw null;
        }
        button.setOnClickListener(new ed(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "current select mode is " + ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ma() + ", " + ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).sa() + ", " + ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ya(), null);
        Button button2 = this.f151034o;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        button2.setOnClickListener(new gd(this));
        lp3.t tVar = lp3.t.f299149a;
        tVar.d();
        tVar.a(us4.m.b(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ho4.j0 j0Var = this.f151038z5;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Objects.toString(intent);
        this.f151036q = intent != null ? intent.getBooleanExtra("audio_is_reoptimize", false) : false;
        L6(intent != null ? intent.getBooleanExtra("audio_test_abandon", false) : false, intent != null ? intent.getIntExtra("result_code", 0) : 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(z8.class);
    }
}
