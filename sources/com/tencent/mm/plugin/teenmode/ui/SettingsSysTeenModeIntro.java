package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;

@tw4.a(1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SettingsSysTeenModeIntro extends MMActivity {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f162932t = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f162933e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f162934f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f162935g;

    /* renamed from: h, reason: collision with root package name */
    public View f162936h;

    /* renamed from: i, reason: collision with root package name */
    public Button f162937i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f162938m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f162939n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f162940o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f162941p;

    /* renamed from: q, reason: collision with root package name */
    public Button f162942q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f162943r = true;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f162944s = oh5.h.a(new j3(this));

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.f34695d6);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ebf;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return super.importUIComponents();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str = "";
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.actionbar_up_indicator);
        this.f162936h = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nt0.b2.X();
        View viewFindViewById2 = findViewById(R.id.tzh);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById2;
        this.f162941p = textView;
        sj.b(textView);
        if (this.f162938m) {
            TextView textView2 = this.f162941p;
            if (textView2 != null) {
                textView2.setText(getString(R.string.o_p));
            }
        } else if (this.f162939n) {
            TextView textView3 = this.f162941p;
            if (textView3 != null) {
                textView3.setText(getString(R.string.o_j));
            }
        } else if (this.f162943r) {
            TextView textView4 = this.f162941p;
            if (textView4 != null) {
                textView4.setText(getString(R.string.o_d));
            }
        } else {
            TextView textView5 = this.f162941p;
            if (textView5 != null) {
                textView5.setText(getString(R.string.o_z));
            }
        }
        View viewFindViewById3 = findViewById(R.id.nzu);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.f162933e = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tzg);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.f162934f = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tzd);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.f162935g = (TextView) viewFindViewById5;
        TextView textView6 = this.f162934f;
        if (textView6 != null) {
            int iJ3 = ((l44.a0) bv4.n0.c(l44.a0.class)).j3(getContext());
            if (iJ3 == 1) {
                str = "0~2 \u5c81";
            } else if (iJ3 == 2) {
                str = "3~7 \u5c81";
            } else if (iJ3 == 3) {
                str = "8~11 \u5c81";
            } else if (iJ3 == 4) {
                str = "12~15 \u5c81";
            } else if (iJ3 == 5) {
                str = "16~17 \u5c81";
            }
            textView6.setText(getString(R.string.o_r, str));
        }
        if (this.f162938m) {
            TextView textView7 = this.f162935g;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            if (this.f162940o) {
                TextView textView8 = this.f162934f;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
                View viewFindViewById6 = findViewById(R.id.tze);
                if (viewFindViewById6 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById6, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById7 = findViewById(R.id.tzf);
                if (viewFindViewById7 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById7, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById7.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                TextView textView9 = this.f162933e;
                if (textView9 != null) {
                    textView9.setGravity(17);
                }
                TextView textView10 = this.f162934f;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
                View viewFindViewById8 = findViewById(R.id.tze);
                if (viewFindViewById8 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById8, arrayList4.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById8.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById9 = findViewById(R.id.tzf);
                if (viewFindViewById9 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById9, arrayList5.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById9.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        } else {
            TextView textView11 = this.f162935g;
            if (textView11 != null) {
                textView11.setVisibility(4);
            }
        }
        if (this.f162938m) {
            String string = getString(R.string.o_w);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getString(R.string.o_w);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            int iM = wk5.n0.M(string, string2, 0, false, 6, null);
            if (iM < 0) {
                return;
            }
            int length = string2.length() + iM;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new g3(this), iM, length, 18);
            TextView textView12 = this.f162935g;
            if (textView12 != null) {
                textView12.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
            }
            TextView textView13 = this.f162935g;
            if (textView13 != null) {
                textView13.setClickable(true);
            }
            TextView textView14 = this.f162935g;
            if (textView14 != null) {
                textView14.setText(spannableStringBuilder);
            }
        } else {
            if (this.f162939n) {
                TextView textView15 = this.f162933e;
                if (textView15 != null) {
                    textView15.setText(getString(R.string.o_v));
                }
                TextView textView16 = this.f162933e;
                if (textView16 != null) {
                    textView16.setGravity(17);
                }
            } else {
                TextView textView17 = this.f162933e;
                if (textView17 != null) {
                    textView17.setVisibility(8);
                }
            }
            TextView textView18 = this.f162934f;
            if (textView18 != null) {
                textView18.setVisibility(8);
            }
            TextView textView19 = this.f162935g;
            if (textView19 != null) {
                textView19.setVisibility(4);
            }
        }
        View viewFindViewById10 = findViewById(R.id.tzk);
        kotlin.jvm.internal.o.e(viewFindViewById10, "null cannot be cast to non-null type android.widget.Button");
        Button button = (Button) viewFindViewById10;
        this.f162942q = button;
        button.setOnClickListener(new h3(this));
        if (this.f162938m || !this.f162939n) {
            Button button2 = this.f162942q;
            if (button2 != null) {
                button2.setVisibility(8);
            }
        } else {
            Button button3 = this.f162942q;
            if (button3 != null) {
                button3.setVisibility(0);
            }
        }
        View viewFindViewById11 = findViewById(R.id.nzr);
        kotlin.jvm.internal.o.e(viewFindViewById11, "null cannot be cast to non-null type android.widget.Button");
        Button button4 = (Button) viewFindViewById11;
        this.f162937i = button4;
        if (this.f162939n) {
            button4.setText(getString(R.string.o_k));
        } else if (this.f162938m) {
            button4.setText(getString(R.string.o_t));
        } else {
            button4.setText(getString(R.string.o_t));
            ((l44.a0) bv4.n0.c(l44.a0.class)).R4();
            l44.a0.getService().m(36);
        }
        Button button5 = this.f162937i;
        if (button5 != null) {
            sj.a(button5);
        }
        Button button6 = this.f162937i;
        if (button6 != null) {
            button6.setOnClickListener(new i3(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if ((i16 == 100 && i17 == -1) || (i16 == 101 && i17 == -1)) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).R4();
            l44.a0.getService().m(36);
            Intent intent2 = new Intent(getContext(), (Class<?>) SettingsSysTeenModeIntro.class);
            y5 y5Var = new y5();
            y5Var.r(false);
            intent2.putExtra("IntentKey_TeenModeIntroData", y5Var.toXml());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.f34690d1, R.anim.f34695d6);
        super.onCreate(bundle);
        String str = "";
        setMMTitle("");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_NEED_NOTICE_STATE_BOOLEAN_SYNC, Boolean.FALSE);
        oh5.g gVar = this.f162944s;
        this.f162938m = ((y5) ((oh5.n) gVar).getValue()).p();
        this.f162939n = l44.a0.getService().isTeenMode() && !l44.a0.getService().xc();
        this.f162943r = ((y5) ((oh5.n) gVar).getValue()).k();
        this.f162940o = ((y5) ((oh5.n) gVar).getValue()).o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenMode.SettingsSysTeenModeIntro", "[" + hashCode() + "]isSysTeenModeOpen: " + this.f162938m + ", isTeenModeManualOpen: " + this.f162939n + ", isCloseWithSys: " + this.f162943r + ", isSysAgeChanged: " + this.f162940o, null);
        if (!((y5) ((oh5.n) gVar).getValue()).m()) {
            initView();
            if (this.f162938m) {
                ((l44.a0) bv4.n0.c(l44.a0.class)).d4();
                return;
            }
            return;
        }
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.actionbar_up_indicator);
        this.f162936h = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initAgeChangeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initAgeChangeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nt0.b2.X();
        View viewFindViewById2 = findViewById(R.id.tzh);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById2;
        this.f162941p = textView;
        sj.b(textView);
        TextView textView2 = this.f162941p;
        if (textView2 != null) {
            int iJ3 = ((l44.a0) bv4.n0.c(l44.a0.class)).j3(getContext());
            if (iJ3 == 1) {
                str = "0~2 \u5c81";
            } else if (iJ3 == 2) {
                str = "3~7 \u5c81";
            } else if (iJ3 == 3) {
                str = "8~11 \u5c81";
            } else if (iJ3 == 4) {
                str = "12~15 \u5c81";
            } else if (iJ3 == 5) {
                str = "16~17 \u5c81";
            }
            textView2.setText(getString(R.string.o_s, str));
        }
        View viewFindViewById3 = findViewById(R.id.nzr);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
        Button button = (Button) viewFindViewById3;
        this.f162937i = button;
        button.setText(getString(R.string.o_t));
        Button button2 = this.f162937i;
        if (button2 != null) {
            button2.setOnClickListener(new f3(this));
        }
        View viewFindViewById4 = findViewById(R.id.nzu);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById4;
        this.f162933e = textView3;
        textView3.setVisibility(8);
        View viewFindViewById5 = findViewById(R.id.tzg);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) viewFindViewById5;
        this.f162934f = textView4;
        textView4.setVisibility(8);
        View viewFindViewById6 = findViewById(R.id.tzf);
        if (viewFindViewById6 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById6, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initAgeChangeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro", "initAgeChangeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById7 = findViewById(R.id.tzk);
        kotlin.jvm.internal.o.e(viewFindViewById7, "null cannot be cast to non-null type android.widget.Button");
        Button button3 = (Button) viewFindViewById7;
        this.f162942q = button3;
        button3.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenMode.SettingsSysTeenModeIntro", "onDestroy: triggerSync", null);
        ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(7);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
    }
}
