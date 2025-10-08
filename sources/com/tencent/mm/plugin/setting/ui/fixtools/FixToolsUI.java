package com.tencent.mm.plugin.setting.ui.fixtools;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c70.h3;
import com.tencent.mm.R;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.matrix.o;
import com.tencent.mm.plugin.messenger.foundation.u;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMMHeaderPreference;
import com.tencent.mm.repairer.config.profile.RepairerConfigRecoverContactSwitch;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import di5.p;
import h90.h1;
import i90.x0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import lp3.n;
import nt0.b2;
import nt0.kc;
import oy1.e;
import qy1.d;
import r53.c3;
import r53.i3;
import rd5.t0;
import rg0.j1;
import tq4.lf;
import tw4.a;
import tw4.e1;
import v53.g;
import vs4.c;
import yp3.b;

@a(3)
/* loaded from: classes9.dex */
public class FixToolsUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f150696f = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f150697e;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50409ar;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        this.f150697e = getPreferenceScreen();
        setMMTitle(R.string.f_r);
        SettingsAboutMMHeaderPreference settingsAboutMMHeaderPreference = (SettingsAboutMMHeaderPreference) ((h0) this.f150697e).h("fix_tools_micromsg_header");
        String strA = a0.a(getContext(), lf.f366626g);
        if (lf.f366630k) {
            strA = strA + " " + js4.r.b(this);
        } else {
            String str = z.f182616a;
        }
        settingsAboutMMHeaderPreference.K = strA;
        int intExtra = getIntent().getIntExtra("entry_fix_tools", 2);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(873L, intExtra, 1L, false);
        g0Var.idkeyStat(873L, 0L, 1L, false);
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: pp3.m$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = FixToolsUI.f150696f;
                this.f329667d.finish();
                return true;
            }
        });
        IconPreference iconPreference = (IconPreference) ((h0) this.f150697e).h("fix_tools_aggressive_clean");
        iconPreference.W(getString(R.string.f_t));
        boolean z17 = false;
        iconPreference.X(0);
        r rVar = this.f150697e;
        ((c2) ((h3) n0.c(h3.class))).getClass();
        ((h0) rVar).m("fix_tools_matrix", !o.INSTANCE.p());
        r rVar2 = this.f150697e;
        if ("1".equals(((e) ((e0) n0.c(e0.class))).Ia("clicfg_fixtools_show_file_analyse", "0")) || c.a()) {
            z16 = false;
        } else {
            String str2 = z.f182616a;
            z16 = true;
        }
        ((h0) rVar2).m("fix_tools_file_analyse", z16);
        if (!yp3.c.f438350a.a()) {
            ((h0) this.f150697e).m("fix_tools_chat_msg_time", true);
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n("filehelper", true);
        if (!((d3VarN == null || (x8.K0(d3VarN.F0()) && !d3VarN.r2() && d3VarN.u2())) ? false : true)) {
            ((h0) this.f150697e).m("fix_tools_filehelper", true);
        }
        ((u) ((c3) n0.c(c3.class))).getClass();
        if (!g.f378795b) {
            if (d.g().c(new RepairerConfigRecoverContactSwitch()) == 1) {
                z17 = true;
            }
        }
        if (z17) {
            return;
        }
        ((h0) this.f150697e).m("fix_tools_contact_recover", true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (preference.f186190q.equals("fix_tools_uplog")) {
            ((h1) ((x0) n0.c(x0.class))).getClass();
            if (n.a().f299129a) {
                MMWizardActivity.O6(this, new Intent(this, (Class<?>) FixToolsUpLogUploadingUI.class));
            } else {
                Intent intent = new Intent(this, (Class<?>) FixToolsUplogUI.class);
                intent.putExtra("entry_fix_tools_uplog", 9);
                MMWizardActivity.O6(this, intent);
            }
            return true;
        }
        boolean z16 = false;
        if (preference.f186190q.equals("fix_tools_db_recover")) {
            Intent className = new Intent().setClassName(getContext(), "com.tencent.mm.plugin.dbbackup.DBRecoveryUI");
            className.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            AppCompatActivity context = getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(className);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "goToRecovery", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "goToRecovery", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (preference.f186190q.equals("fix_tools_contact_recover")) {
            final r3 r3VarP = e1.P(this, getString(R.string.f46545yv), "\u4fee\u590d\u4e2d", true, false, null);
            try {
                ((u) ((c3) n0.c(c3.class))).aa(this, new l() { // from class: pp3.m$$b
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        Boolean bool = (Boolean) obj;
                        int i16 = FixToolsUI.f150696f;
                        FixToolsUI fixToolsUI = this.f329668d;
                        fixToolsUI.getClass();
                        r3VarP.dismiss();
                        co.a.makeText(fixToolsUI, bool.booleanValue() ? "\u4fee\u590d\u5b8c\u6210" : "\u4fee\u590d\u5931\u8d25", 1).show();
                        if (!bool.booleanValue()) {
                            return null;
                        }
                        ((h0) fixToolsUI.f150697e).m("fix_tools_contact_recover", true);
                        ((h0) fixToolsUI.f150697e).notifyDataSetChanged();
                        return null;
                    }
                });
            } catch (Throwable th6) {
                m2.n("MicroMsg.FixToolsUI", th6, "fixContactRecover err", new Object[0]);
                r3VarP.dismiss();
                co.a.makeText(this, "\u4fee\u590d\u5931\u8d25", 1).show();
            }
            return true;
        }
        if (preference.f186190q.endsWith("fix_tools_matrix")) {
            if (!pg.d.c()) {
                co.a.makeText(this, "Matrix is never installed", 0).show();
            }
            return true;
        }
        if (preference.f186190q.endsWith("fix_tools_search")) {
            Intent intent2 = new Intent(a3.f181960a, (Class<?>) FixSearchUI.class);
            intent2.addFlags(67108864);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "goToSearchUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "goToSearchUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (preference.f186190q.equals("fix_force_update")) {
            ((la4.o) ((ma4.e) n0.c(ma4.e.class))).Ta(1, getContext());
            return true;
        }
        if (preference.f186190q.equals("fix_tools_chat_msg_time")) {
            final r3 r3VarD = r3.d(this, getString(R.string.f46439vx), false, 0, null);
            p pVar = new p() { // from class: pp3.m$$c
                @Override // di5.p
                public final Object invoke(Object obj, Object obj2) {
                    Integer num = (Integer) obj;
                    Integer num2 = (Integer) obj2;
                    int i16 = FixToolsUI.f150696f;
                    FixToolsUI fixToolsUI = this.f329670d;
                    fixToolsUI.getClass();
                    boolean zEquals = num.equals(num2);
                    r3 r3Var = r3VarD;
                    if (!zEquals) {
                        r3Var.setMessage(String.format("%d/%d", Integer.valueOf(num.intValue()), Integer.valueOf(num2.intValue())));
                        r3Var.show();
                        return null;
                    }
                    r3Var.dismiss();
                    if (yp3.c.f438350a.a()) {
                        return null;
                    }
                    ((h0) fixToolsUI.f150697e).m("fix_tools_chat_msg_time", true);
                    ((h0) fixToolsUI.f150697e).notifyDataSetChanged();
                    int i17 = c4.f198366n;
                    b4 b4Var = new b4(fixToolsUI);
                    b4Var.f198353c = fixToolsUI.getString(R.string.f46412v5);
                    b4Var.c();
                    return null;
                }
            };
            if (kc.f314306a) {
                ArrayList arrayList3 = new ArrayList();
                Cursor cursorC = ((u1) ((i3) j1.s(i3.class))).ga().C(1, new ArrayList(), "*", true);
                kotlin.jvm.internal.o.f(cursorC, "getNecessaryCursorWithConversation(...)");
                while (cursorC.moveToNext()) {
                    p3 p3Var = new p3();
                    p3Var.convertFrom(cursorC);
                    if (p3Var.F0() > kc.c()) {
                        arrayList3.add(p3Var);
                        vc5.g.c("MicroMsg.ChatMsgTimeFixer", "[getWrongConversation] collect wrong conversation: " + p3Var.l1() + ' ' + p3Var.F0());
                    }
                }
                cursorC.close();
                if (arrayList3.isEmpty()) {
                    vc5.g.c("MicroMsg.ChatMsgTimeFixer", "fix all time but it's empty");
                } else {
                    vc5.g.c("MicroMsg.ChatMsgTimeFixer", "collect wrong conversation size:" + arrayList3.size());
                    pVar.invoke(0, Integer.valueOf(arrayList3.size()));
                    ((t0) t0.f344539d).g(new b(arrayList3, pVar));
                    yp3.c.f438351b = null;
                    z16 = true;
                }
            } else {
                vc5.g.c("MicroMsg.ChatMsgTimeFixer", "fix all time but not sync time");
            }
            if (z16) {
                r3VarD.show();
            }
            return true;
        }
        if (preference.f186190q.equals("fix_tools_aggressive_clean")) {
            oq4.l.j(this, "clean", ".ui.CleanUI", new Intent(), null);
            return true;
        }
        if (preference.f186190q.equals("fix_tools_file_analyse")) {
            Intent intent3 = new Intent(getContext(), (Class<?>) FixToolsFileListUI.class);
            intent3.addFlags(67108864);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent3);
            Collections.reverse(arrayList4);
            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList4.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (!preference.f186190q.equals("fix_tools_filehelper")) {
            return false;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n("filehelper", true);
        if (d3VarN != null) {
            if (!d3VarN.u2()) {
                d3VarN.Q2();
                z16 = true;
            }
            if (!x8.K0(d3VarN.F0())) {
                d3VarN.y1("");
                z16 = true;
            }
            if (d3VarN.r2()) {
                d3VarN.r3();
                z16 = true;
            }
            if (z16) {
                b2.e0(d3VarN, true);
                ((h0) this.f150697e).m("fix_tools_filehelper", true);
                int i16 = c4.f198366n;
                b4 b4Var = new b4(this);
                b4Var.f198353c = getString(R.string.ntp);
                b4Var.c();
            }
        }
        return true;
    }
}
