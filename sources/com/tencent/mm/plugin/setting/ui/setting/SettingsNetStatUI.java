package com.tencent.mm.plugin.setting.ui.setting;

import android.database.Cursor;
import android.os.Bundle;
import android.text.format.DateFormat;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes10.dex */
public class SettingsNetStatUI extends MMPreference {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f151179g = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151180e;

    /* renamed from: f, reason: collision with root package name */
    public long f151181f;

    public final void M6() {
        ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
        com.tencent.mm.modelstat.d0 d0VarDa = com.tencent.mm.modelstat.w0.da();
        int i16 = (int) (this.f151181f / 86400000);
        d0VarDa.f67354f.a(true);
        com.tencent.mm.modelstat.v vVar = null;
        Cursor cursorA = d0VarDa.f67352d.a("SELECT MAX( id), MAX( peroid), SUM( textCountIn), SUM( textBytesIn), SUM( imageCountIn), SUM( imageBytesIn), SUM( voiceCountIn), SUM( voiceBytesIn), SUM( videoCountIn), SUM( videoBytesIn), SUM( mobileBytesIn), SUM( wifiBytesIn), SUM( sysMobileBytesIn), SUM( sysWifiBytesIn), SUM( textCountOut), SUM( textBytesOut), SUM( imageCountOut), SUM( imageBytesOut), SUM( voiceCountOut), SUM( voiceBytesOut), SUM( videoCountOut), SUM( videoBytesOut), SUM( mobileBytesOut), SUM( wifiBytesOut), SUM( sysMobileBytesOut), SUM( sysWifiBytesOut ), SUM( realMobileBytesIn ), SUM( realWifiBytesIn ), SUM( realMobileBytesOut ), SUM( realWifiBytesOut ) FROM netstat WHERE peroid >= " + i16 + "", null, 2);
        if (cursorA.moveToFirst()) {
            vVar = new com.tencent.mm.modelstat.v();
            vVar.a(cursorA);
        }
        cursorA.close();
        if (vVar == null) {
            vVar = new com.tencent.mm.modelstat.v();
        }
        ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
        this.f151181f = com.tencent.mm.modelstat.w0.da().s0();
        ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_info").S(getString(R.string.izy, DateFormat.format(getString(R.string.fcl, ""), this.f151181f).toString()));
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_mobile");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNetStatUI", "dknetflow updateFlowStatistic mobile out:%d in:%d", Long.valueOf(vVar.f67457x), Long.valueOf(vVar.f67445l));
        preferenceH.P(getString(R.string.izx, com.tencent.mm.sdk.platformtools.x8.e0(vVar.f67457x + vVar.f67445l)));
        preferenceH.M(8);
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_wifi");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNetStatUI", "dknetflow updateFlowStatistic wifi out:%d in:%d", Long.valueOf(vVar.f67458y), Long.valueOf(vVar.f67446m));
        preferenceH2.P(getString(R.string.izx, com.tencent.mm.sdk.platformtools.x8.e0(vVar.f67458y + vVar.f67446m)));
        preferenceH2.M(8);
        ((NetStatPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_mobile_detail")).K = false;
        ((NetStatPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_wifi_detail")).K = true;
        ((com.tencent.mm.ui.base.preference.h0) this.f151180e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean autoRefresh() {
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50463cc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f48873j00);
        ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
        com.tencent.mm.modelstat.d0 d0VarDa = com.tencent.mm.modelstat.w0.da();
        d0VarDa.getClass();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 86400000) * 86400000) / 86400000);
        if (d0VarDa.q0(iCurrentTimeMillis) == null) {
            com.tencent.mm.modelstat.v vVar = new com.tencent.mm.modelstat.v();
            vVar.f67436c = iCurrentTimeMillis;
            vVar.f67435b = -1;
            d0VarDa.t0(vVar);
        }
        this.f151180e = getPreferenceScreen();
        ((i50.s) ((j50.w) bv4.n0.c(j50.w.class))).getClass();
        this.f151181f = com.tencent.mm.modelstat.w0.da().s0();
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151180e).h("settings_netstat_info");
        String str = new SimpleDateFormat(getString(R.string.fcl), Locale.US).format(new Date(this.f151181f));
        preferenceH.S(getString(R.string.izy, str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsNetStatUI", "title datatime = " + str, null);
        setBackBtn(new gi(this));
        addTextOptionMenu(0, getString(R.string.f48874j01), new hi(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        M6();
    }
}
