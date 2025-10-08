package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import wq4.b64;
import wq4.pw2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsMusicUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SettingsMusicUI extends MMPreference {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f151173m = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151174e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151175f;

    /* renamed from: g, reason: collision with root package name */
    public long f151176g;

    /* renamed from: h, reason: collision with root package name */
    public long f151177h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f151178i = new HashMap();

    public final void M6(String str, boolean z16) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", ph5.c1.j(new oh5.l("view_id", str), new oh5.l("set_opt", Integer.valueOf(z16 ? 1 : 0))), 29375);
    }

    public final void N6(String str, boolean z16) {
        com.tencent.mm.ui.base.preference.r rVar = this.f151174e;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).m(str, !z16);
        }
    }

    public final void O6(boolean z16, long j16, int i16) {
        this.f151177h = z16 ? this.f151177h & (~j16) : this.f151177h | j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMusicUI", "switchStateChange open: " + z16 + ", value: " + j16 + ", functionId: " + i16 + ", extStatus2: " + this.f151177h, null);
        this.f151178i.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50462cb;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsMusicUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        long j16 = nt0.w1.j();
        this.f151177h = j16;
        this.f151176g = j16;
        initView();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(this);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SettingsMusicUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 29375);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f151176g == this.f151177h) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsMusicUI", "doUpdateOplog extStatus2: " + this.f151177h + ", origin: " + this.f151176g, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f151177h));
        HashMap map = this.f151178i;
        for (Map.Entry entry : map.entrySet()) {
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = ((Number) entry.getKey()).intValue();
            pw2Var.f407715e = ((Number) entry.getValue()).intValue();
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        map.clear();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str;
        if (preference != null && (str = preference.f186190q) != null) {
            switch (str.hashCode()) {
                case -854607098:
                    if (str.equals("settings_music_recommend")) {
                        boolean zV = ((CheckBoxPreference) preference).V();
                        pa0.z2 z2Var = (pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class));
                        z2Var.getClass();
                        Boolean boolIa = z2Var.Ia();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "setMusicRecommendState state: " + zV + ", old: " + boolIa, null);
                        ((f74.u7) ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka()).u(null);
                        wt.a0 a0VarFa = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).fa();
                        kotlin.jvm.internal.o.f(a0VarFa, "getAudioPanelFloatBallHelper(...)");
                        wt.a0.r0(a0VarFa, 0, null, 3, null);
                        r74.k.f342985a = true;
                        ((bi1.a0) ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).fa()).A = 0L;
                        b64 b64VarYa = z2Var.ya();
                        if (b64VarYa != null) {
                            b64VarYa.f395338d = zV;
                        }
                        z2Var.aa();
                        ma5.g gVarJ = new k74.f(z2Var.ya()).j();
                        gVarJ.m(this);
                        gVarJ.i(new pa0.w2(z2Var, zV, boolIa));
                        M6("wx_tyt_personlize_switch", zV);
                        break;
                    }
                    break;
                case -150702647:
                    if (str.equals("settings_music_quality")) {
                        boolean zV2 = ((CheckBoxPreference) preference).V();
                        pa0.z2 z2Var2 = (pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class));
                        z2Var2.getClass();
                        b64 b64VarYa2 = z2Var2.ya();
                        Boolean boolValueOf = b64VarYa2 != null ? Boolean.valueOf(b64VarYa2.f395341g) : null;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "setEnableSqQualityInWwan state: " + zV2 + ", old: " + boolValueOf, null);
                        b64 b64VarYa3 = z2Var2.ya();
                        if (b64VarYa3 != null) {
                            b64VarYa3.f395341g = zV2;
                        }
                        z2Var2.aa();
                        ma5.g gVarJ2 = new k74.f(z2Var2.ya()).j();
                        gVarJ2.m(this);
                        gVarJ2.i(new pa0.v2(z2Var2, zV2, boolValueOf));
                        break;
                    }
                    break;
                case 225665241:
                    if (str.equals("settings_music_audio_push")) {
                        boolean zV3 = ((CheckBoxPreference) preference).V();
                        O6(zV3, 2147483648L, 94);
                        M6("wx_tyt_audio_push", zV3);
                        break;
                    }
                    break;
                case 1955811640:
                    if (str.equals("settings_music_taskbar")) {
                        boolean zV4 = ((CheckBoxPreference) preference).V();
                        O6(zV4, 268435456L, 92);
                        M6("wx_tyt_recent_entrance", zV4);
                        break;
                    }
                    break;
            }
        }
        return false;
    }
}
