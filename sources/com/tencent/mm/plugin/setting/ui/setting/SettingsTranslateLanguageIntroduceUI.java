package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.WeSwitch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes3.dex */
public class SettingsTranslateLanguageIntroduceUI extends MMActivity {

    /* renamed from: m */
    public static final /* synthetic */ int f151293m = 0;

    /* renamed from: e */
    public ConstraintLayout f151294e;

    /* renamed from: f */
    public WeSwitch f151295f;

    /* renamed from: g */
    public View f151296g;

    /* renamed from: h */
    public TextView f151297h;

    /* renamed from: i */
    public final IListener f151298i = new IListener<ChangeTranslateLanguageEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -348375692;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
            dl.a2 a2Var = ((ChangeTranslateLanguageEvent) iEvent).f51382g;
            if (a2Var == null) {
                return false;
            }
            String str = a2Var.f212274c;
            int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
            SettingsTranslateLanguageIntroduceUI.this.K6(str);
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI$1 */
    public class AnonymousClass1 extends IListener<ChangeTranslateLanguageEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -348375692;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
            dl.a2 a2Var = ((ChangeTranslateLanguageEvent) iEvent).f51382g;
            if (a2Var == null) {
                return false;
            }
            String str = a2Var.f212274c;
            int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
            SettingsTranslateLanguageIntroduceUI.this.K6(str);
            return false;
        }
    }

    public final void K6(String str) throws Resources.NotFoundException {
        if (this.f151297h == null) {
            return;
        }
        if (str == null) {
            str = com.tencent.mm.sdk.platformtools.k2.d();
        }
        String string = getString(R.string.bs1);
        String strB = com.tencent.mm.sdk.platformtools.k2.b(this, str, R.array.v, string);
        if (strB != null) {
            string = strB;
        }
        this.f151297h.setText(string);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.djl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getColor(R.color.c));
        setNavigationbarColor(getColor(R.color.c));
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
                SettingsTranslateLanguageIntroduceUI settingsTranslateLanguageIntroduceUI = this.f151299d;
                settingsTranslateLanguageIntroduceUI.hideVKB();
                settingsTranslateLanguageIntroduceUI.finish();
                return true;
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.qho);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
                    SettingsTranslateLanguageIntroduceUI settingsTranslateLanguageIntroduceUI = this.f151300d;
                    settingsTranslateLanguageIntroduceUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", settingsTranslateLanguageIntroduceUI, array);
                    ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Ka(settingsTranslateLanguageIntroduceUI, null);
                    ie0.a.h(settingsTranslateLanguageIntroduceUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        this.f151294e = (ConstraintLayout) findViewById(R.id.sl6);
        this.f151296g = findViewById(R.id.t93);
        this.f151295f = (WeSwitch) findViewById(R.id.tyq);
        boolean booleanExtra = getIntent().getBooleanExtra("highlight_auto_translation", false);
        ((gn.s) ((ds2.w) bv4.n0.c(ds2.w.class))).getClass();
        boolean zI = gn.d.f254624a.e().i("enable_globally", false);
        if (booleanExtra) {
            View view = this.f151296g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "initAutoTranslationSwitch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "initAutoTranslationSwitch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f151296g;
            kotlin.jvm.internal.o.g(view2, "view");
            kw4.a.b(view2, 0.0f, 750L, new hm(view2), 1, null);
        } else {
            View view3 = this.f151296g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "initAutoTranslationSwitch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "initAutoTranslationSwitch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f151295f.setCheck(zI);
        this.f151295f.setSwitchListener(new SettingsTranslateLanguageIntroduceUI$$c());
        this.f151294e.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI$$d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i16 = SettingsTranslateLanguageIntroduceUI.f151293m;
                SettingsTranslateLanguageIntroduceUI settingsTranslateLanguageIntroduceUI = this.f151301d;
                settingsTranslateLanguageIntroduceUI.getClass();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view4);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", settingsTranslateLanguageIntroduceUI, array);
                settingsTranslateLanguageIntroduceUI.f151295f.performClick();
                ie0.a.h(settingsTranslateLanguageIntroduceUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsTranslateLanguageIntroduceUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        ImageView imageView = (ImageView) findViewById(R.id.ql9);
        if (imageView != null) {
            imageView.setColorFilter(getColor(R.color.a84), PorterDuff.Mode.SRC_IN);
        }
        this.f151297h = (TextView) findViewById(R.id.qqu);
        K6(com.tencent.mm.sdk.platformtools.k2.c(this));
        this.f151298i.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f151298i.dead();
        boolean booleanExtra = getIntent().getBooleanExtra("highlight_auto_translation", false);
        String talker = getIntent().getStringExtra("from_talker");
        if (booleanExtra && this.f151295f.f198119x && !com.tencent.mm.sdk.platformtools.x8.K0(talker)) {
            ((gn.s) ((ds2.w) bv4.n0.c(ds2.w.class))).getClass();
            kotlin.jvm.internal.o.g(talker, "talker");
            gn.d dVar = gn.d.f254624a;
            if (dVar.e().i("enable_globally_sys_tip", false)) {
                return;
            }
            dVar.e().C("enable_globally_sys_tip", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoTranslationSysTipHelper", "insertSysTip talkerMap:".concat(talker), null);
            ah0.v.J(null, new gn.e(new com.tencent.mm.storage.i8(), talker));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(op3.q.class);
    }
}
