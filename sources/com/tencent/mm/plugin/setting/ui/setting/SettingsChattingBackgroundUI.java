package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public class SettingsChattingBackgroundUI extends MMReportPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f150968i = 0;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150969f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f150970g;

    /* renamed from: h, reason: collision with root package name */
    public String f150971h;

    public final String M6(boolean z16) {
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.j0 j0VarFa = mv0.r0.fa();
        return this.f150970g ? j0VarFa.s0("default", z16) : j0VarFa.s0(this.f150971h, z16);
    }

    public final boolean N6() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = getContext();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), getContext());
        if (!zA) {
            return false;
        }
        O6();
        return true;
    }

    public final void O6() {
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        String strL = vj0.b.L();
        String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((i70.e) oVar).getClass();
        if (com.tencent.mm.pluginsdk.ui.tools.g7.k(this, strL, str, 2)) {
            return;
        }
        co.a.makeText(this, getString(R.string.igw), 1).show();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50449bw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Preference preferenceH;
        setMMTitle(R.string.iq7);
        this.f150969f = getPreferenceScreen();
        boolean booleanExtra = getIntent().getBooleanExtra("isApplyToAll", true);
        this.f150970g = booleanExtra;
        if (!booleanExtra && (preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f150969f).h("settings_chatting_bg_apply_to_all")) != null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150969f).v(preferenceH);
        }
        this.f150971h = getIntent().getStringExtra(gl.d4.COL_USERNAME);
        setBackBtn(new ba(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (intent == null) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("CropImageMode", 2);
            intent2.putExtra("CropImage_bg_vertical", M6(true));
            intent2.putExtra("CropImage_bg_horizontal", M6(false));
            ((com.tencent.mm.app.p7) hp3.g.b()).n(this, intent, intent2, py2.a.a(), 4, null);
            return;
        }
        if (i16 == 2) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context applicationContext = getApplicationContext();
            String strA = py2.a.a();
            ((i70.e) oVar).getClass();
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
            if (strB == null) {
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("CropImageMode", 2);
            intent3.putExtra("CropImage_ImgPath", strB);
            intent3.putExtra("CropImage_bg_vertical", M6(true));
            intent3.putExtra("CropImage_bg_horizontal", M6(false));
            ((com.tencent.mm.app.p7) hp3.g.b()).m(this, intent3, 4);
            return;
        }
        if (i16 != 3) {
            if (i16 == 4 && i17 == -1) {
                rg0.j1.u().d().w(66820, -1);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10198, -1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", "set chating bg id:%d", -1);
                if (this.f150970g) {
                    rg0.j1.u().d().w(12311, -1);
                    ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                    mv0.r0.fa().e0(1);
                } else {
                    ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                    mv0.b bVarAa = mv0.r0.aa();
                    mv0.a aVarE0 = bVarAa.e0(this.f150971h);
                    if (aVarE0 == null) {
                        mv0.a aVar = new mv0.a();
                        aVar.f307162a = this.f150971h;
                        aVar.f307163b = -1;
                        bVarAa.q0(aVar);
                    } else {
                        aVarE0.f307163b = -1;
                        bVarAa.s0(aVarE0);
                    }
                }
            }
        } else if (i17 != -1) {
            return;
        }
        if (this.f150970g) {
            return;
        }
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", str + " item has been clicked!", null);
        if (str.equals("settings_chatting_bg_select_bg")) {
            Intent intent = new Intent();
            intent.setClass(this, SettingsSelectBgUI.class);
            intent.putExtra("isApplyToAll", this.f150970g);
            intent.putExtra(gl.d4.COL_USERNAME, this.f150971h);
            startActivityForResult(intent, 3);
            return true;
        }
        if (str.equals("settings_chatting_bg_select_from_album")) {
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.g(this, 1, null);
            return true;
        }
        if (str.equals("settings_chatting_bg_take_photo")) {
            return N6();
        }
        if (!str.equals("settings_chatting_bg_apply_to_all")) {
            return false;
        }
        tw4.e1.t(getContext(), getString(R.string.iq8), "", new fa(this), null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 16) {
            if (iArr[0] == 0) {
                O6();
                return;
            } else {
                tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new ca(this), null);
                return;
            }
        }
        if (i16 != 145) {
            return;
        }
        if (iArr[0] == 0) {
            N6();
        } else {
            tw4.e1.B(this, getString(R.string.hhi), getString(R.string.hht), getString(R.string.g6z), getString(R.string.apj), false, new da(this), new ea(this));
        }
    }
}
