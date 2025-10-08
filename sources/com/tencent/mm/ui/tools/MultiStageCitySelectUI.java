package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.storage.RegionCodeDecoder$Region;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class MultiStageCitySelectUI extends MMPreference implements com.tencent.mm.modelbase.u0 {
    public static List G;
    public String C;
    public ArrayList D;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f196871e;

    /* renamed from: q */
    public RegionCodeDecoder$Region[] f196880q;

    /* renamed from: w */
    public boolean f196886w;

    /* renamed from: y */
    public ZoneRecommandPreference f196888y;

    /* renamed from: z */
    public ru0.e f196889z;

    /* renamed from: f */
    public String f196872f = null;

    /* renamed from: g */
    public String f196873g = null;

    /* renamed from: h */
    public String f196874h = null;

    /* renamed from: i */
    public String f196875i = null;

    /* renamed from: m */
    public String f196876m = null;

    /* renamed from: n */
    public String f196877n = null;

    /* renamed from: o */
    public boolean f196878o = false;

    /* renamed from: p */
    public int f196879p = 0;

    /* renamed from: r */
    public boolean f196881r = false;

    /* renamed from: s */
    public boolean f196882s = true;

    /* renamed from: t */
    public boolean f196883t = true;

    /* renamed from: u */
    public boolean f196884u = false;

    /* renamed from: v */
    public boolean f196885v = false;

    /* renamed from: x */
    public boolean f196887x = true;
    public final k7 A = new k7(true, true);
    public final com.tencent.mm.sdk.platformtools.q3 B = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    public final ru0.c E = new y5(this);
    public final Runnable F = new c6(this);

    public void M6() {
        RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrN;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        if (this.f196879p == 3) {
            ArrayList arrayList = new ArrayList();
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrG = com.tencent.mm.storage.e9.k().g();
            if (regionCodeDecoder$RegionArrG != null) {
                for (RegionCodeDecoder$Region regionCodeDecoder$Region : regionCodeDecoder$RegionArrG) {
                    if ("HK".equalsIgnoreCase(regionCodeDecoder$Region.getCode()) || "TW".equalsIgnoreCase(regionCodeDecoder$Region.getCode()) || "MO".equalsIgnoreCase(regionCodeDecoder$Region.getCode())) {
                        arrayList.add(regionCodeDecoder$Region);
                    }
                }
            }
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrN2 = com.tencent.mm.storage.e9.k().n("CN");
            int length = regionCodeDecoder$RegionArrN2.length;
            regionCodeDecoder$RegionArrN = (RegionCodeDecoder$Region[]) Arrays.copyOf(regionCodeDecoder$RegionArrN2, arrayList.size() + length);
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                regionCodeDecoder$RegionArrN[length + i16] = (RegionCodeDecoder$Region) it.next();
                i16++;
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f196872f)) {
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrG2 = com.tencent.mm.storage.e9.k().g();
            if (this.f196884u) {
                ArrayList arrayList2 = new ArrayList();
                if (regionCodeDecoder$RegionArrG2 != null) {
                    for (RegionCodeDecoder$Region regionCodeDecoder$Region2 : regionCodeDecoder$RegionArrG2) {
                        if (!this.D.contains(regionCodeDecoder$Region2.getCode()) && !"CN".equalsIgnoreCase(regionCodeDecoder$Region2.getCode()) && !"HK".equalsIgnoreCase(regionCodeDecoder$Region2.getCode()) && !"TW".equalsIgnoreCase(regionCodeDecoder$Region2.getCode()) && !"MO".equalsIgnoreCase(regionCodeDecoder$Region2.getCode())) {
                            arrayList2.add(regionCodeDecoder$Region2);
                        }
                    }
                }
                regionCodeDecoder$RegionArrN = new RegionCodeDecoder$Region[arrayList2.size()];
                arrayList2.toArray(regionCodeDecoder$RegionArrN);
            } else {
                if (regionCodeDecoder$RegionArrG2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (RegionCodeDecoder$Region regionCodeDecoder$Region3 : regionCodeDecoder$RegionArrG2) {
                        if (!this.D.contains(regionCodeDecoder$Region3.getCode())) {
                            arrayList3.add(regionCodeDecoder$Region3);
                        }
                    }
                    regionCodeDecoder$RegionArrG2 = new RegionCodeDecoder$Region[arrayList3.size()];
                    arrayList3.toArray(regionCodeDecoder$RegionArrG2);
                }
                regionCodeDecoder$RegionArrN = regionCodeDecoder$RegionArrG2;
            }
        } else {
            regionCodeDecoder$RegionArrN = com.tencent.mm.sdk.platformtools.x8.K0(this.f196873g) ? com.tencent.mm.storage.e9.k().n(this.f196872f) : com.tencent.mm.storage.e9.k().e(this.f196872f, this.f196873g);
        }
        this.f196880q = regionCodeDecoder$RegionArrN;
        if (regionCodeDecoder$RegionArrN == null || regionCodeDecoder$RegionArrN.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiStageCitySelectUI", "initZoneItems error ,check zone lists!", null);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f196871e).t();
        if (getIntent().getBooleanExtra("SetSelectLocation", false)) {
            stringExtra = getIntent().getStringExtra("SelectedCountryCode");
            stringExtra2 = getIntent().getStringExtra("SelectedProvinceCode");
            stringExtra3 = getIntent().getStringExtra("SelectedCityCode");
        } else {
            stringExtra = (String) nt0.n8.b().q().l(12324, null);
            stringExtra2 = (String) nt0.n8.b().q().l(12325, null);
            stringExtra3 = (String) nt0.n8.b().q().l(12326, null);
        }
        this.f196883t = getIntent().getBooleanExtra("ShowSelectedLocation", true);
        if (getIntent().getBooleanExtra("NeedUnshowItem", false)) {
            ZonePreference zonePreference = new ZonePreference(this, null);
            RegionCodeDecoder$Region regionCodeDecoder$Region4 = new RegionCodeDecoder$Region();
            regionCodeDecoder$Region4.setName(getString(R.string.f4f));
            regionCodeDecoder$Region4.setHasChildren(false);
            regionCodeDecoder$Region4.setCountry(false);
            regionCodeDecoder$Region4.setCode("unshow");
            zonePreference.V(regionCodeDecoder$Region4);
            ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference, -1);
            if ("unshow".equals(stringExtra)) {
                zonePreference.O(R.string.iop);
            }
        }
        int i17 = 0;
        while (true) {
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArr = this.f196880q;
            if (i17 >= regionCodeDecoder$RegionArr.length) {
                break;
            }
            RegionCodeDecoder$Region regionCodeDecoder$Region5 = regionCodeDecoder$RegionArr[i17];
            if (regionCodeDecoder$Region5 != null && !com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region5.getCode()) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f196880q[i17].getName())) {
                ZonePreference zonePreference2 = new ZonePreference(this, null);
                zonePreference2.V(this.f196880q[i17]);
                if (!this.f196883t) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference2, -1);
                } else if (this.f196879p == 0 && this.f196880q[i17].getCode().equalsIgnoreCase(stringExtra)) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference2, 0);
                    zonePreference2.O(R.string.ioq);
                } else if (this.f196879p == 1 && this.f196880q[i17].getCode().equalsIgnoreCase(stringExtra2)) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference2, 0);
                    zonePreference2.O(R.string.ioq);
                } else if (this.f196879p == 2 && this.f196880q[i17].getCode().equalsIgnoreCase(stringExtra3)) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference2, 0);
                    zonePreference2.O(R.string.ioq);
                } else {
                    ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zonePreference2, -1);
                }
            }
            i17++;
        }
        if (this.f196879p == 3) {
            ZoneSelectOtherCountryPreference zoneSelectOtherCountryPreference = new ZoneSelectOtherCountryPreference(this, null);
            zoneSelectOtherCountryPreference.K = getString(R.string.iol);
            zoneSelectOtherCountryPreference.L = new z5(this);
            ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(zoneSelectOtherCountryPreference, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(new PreferenceCategory(getContext()), -1);
        int i18 = this.f196879p;
        if (i18 == 0 || i18 == 3) {
            if (this.f196882s) {
                PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(this, null);
                preferenceTitleCategory.R(R.string.ioj);
                ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(preferenceTitleCategory, 0);
                ZoneRecommandPreference zoneRecommandPreference = new ZoneRecommandPreference(this, null);
                this.f196888y = zoneRecommandPreference;
                zoneRecommandPreference.J("current_location");
                ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(this.f196888y, 1);
            }
            PreferenceTitleCategory preferenceTitleCategory2 = new PreferenceTitleCategory(this, null);
            preferenceTitleCategory2.R(R.string.ioi);
            if (this.f196882s) {
                ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(preferenceTitleCategory2, 2);
            } else {
                ((com.tencent.mm.ui.base.preference.h0) this.f196871e).d(preferenceTitleCategory2, 0);
            }
        }
    }

    public final void N6() {
        nt0.na naVarA = nt0.na.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "oplog: " + naVarA, null);
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(1, nt0.na.e(naVarA)));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.da8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.h5u);
        setBackBtn(new d6(this));
        this.f196881r = getIntent().getBooleanExtra("GetAddress", false);
        this.f196872f = getIntent().getStringExtra("Country");
        this.f196873g = getIntent().getStringExtra("Provice");
        this.f196875i = getIntent().getStringExtra("CountryName");
        this.f196876m = getIntent().getStringExtra("ProviceName");
        this.f196882s = getIntent().getBooleanExtra("IsAutoPosition", !com.tencent.mm.sdk.platformtools.x8.P0(this));
        this.f196878o = getIntent().getBooleanExtra("IsRealNameVerifyScene", false);
        this.f196884u = getIntent().getBooleanExtra("IsSelectNonChinaCountry", false);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("BlockedCountries");
        this.D = stringArrayListExtra;
        if (stringArrayListExtra == null) {
            this.D = new ArrayList();
        }
        this.f196885v = getIntent().getBooleanExtra("IsNeedShowSearchBar", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", " country = " + this.f196872f + " province =" + this.f196873g + " city = " + this.f196874h + " " + this.f196875i + " " + this.f196876m + " " + this.f196878o + " " + this.f196884u, null);
        if (this.f196878o) {
            this.f196879p = 3;
        } else if (this.f196872f == null) {
            this.f196879p = 0;
            this.f196873g = null;
            this.f196874h = null;
        } else if (this.f196873g == null) {
            this.f196879p = 1;
            this.f196874h = null;
        } else {
            this.f196879p = 2;
        }
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i16 = this.f196879p;
        if (i16 == 0) {
            this.f196872f = null;
        } else if (i16 == 1) {
            this.f196873g = null;
        } else if (i16 == 2) {
            this.f196874h = null;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[SYNTHETIC] */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.MultiStageCitySelectUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        nt0.n8.e().s(665, this);
        ru0.e eVar = this.f196889z;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.E);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        if (!(preference instanceof ZonePreference)) {
            if (!preference.f186190q.equals("current_location")) {
                return false;
            }
            ZoneRecommandPreference zoneRecommandPreference = this.f196888y;
            if (!(zoneRecommandPreference.N == 1)) {
                return false;
            }
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArr = {zoneRecommandPreference.K, zoneRecommandPreference.L, zoneRecommandPreference.M};
            if (!this.f196881r) {
                com.tencent.mm.storage.r2 r2VarQ = nt0.n8.b().q();
                RegionCodeDecoder$Region regionCodeDecoder$Region = regionCodeDecoder$RegionArr[0];
                r2VarQ.w(12324, regionCodeDecoder$Region == null ? null : regionCodeDecoder$Region.getCode());
                com.tencent.mm.storage.r2 r2VarQ2 = nt0.n8.b().q();
                RegionCodeDecoder$Region regionCodeDecoder$Region2 = regionCodeDecoder$RegionArr[1];
                r2VarQ2.w(12325, regionCodeDecoder$Region2 == null ? null : regionCodeDecoder$Region2.getCode());
                com.tencent.mm.storage.r2 r2VarQ3 = nt0.n8.b().q();
                RegionCodeDecoder$Region regionCodeDecoder$Region3 = regionCodeDecoder$RegionArr[2];
                r2VarQ3.w(12326, regionCodeDecoder$Region3 == null ? null : regionCodeDecoder$Region3.getCode());
                com.tencent.mm.plugin.report.service.c1.e(4, 5);
                N6();
            }
            RegionCodeDecoder$Region regionCodeDecoder$Region4 = regionCodeDecoder$RegionArr[0];
            String code = regionCodeDecoder$Region4 == null ? null : regionCodeDecoder$Region4.getCode();
            RegionCodeDecoder$Region regionCodeDecoder$Region5 = regionCodeDecoder$RegionArr[0];
            String name = regionCodeDecoder$Region5 == null ? null : regionCodeDecoder$Region5.getName();
            RegionCodeDecoder$Region regionCodeDecoder$Region6 = regionCodeDecoder$RegionArr[1];
            String code2 = regionCodeDecoder$Region6 == null ? null : regionCodeDecoder$Region6.getCode();
            RegionCodeDecoder$Region regionCodeDecoder$Region7 = regionCodeDecoder$RegionArr[1];
            String name2 = regionCodeDecoder$Region7 == null ? null : regionCodeDecoder$Region7.getName();
            if ("CN".equalsIgnoreCase(code) || "HK".equalsIgnoreCase(code) || "MO".equalsIgnoreCase(code) || "TW".equalsIgnoreCase(code)) {
                name = null;
            } else {
                name2 = null;
            }
            Intent intent = new Intent();
            intent.putExtra("CountryName", name);
            intent.putExtra("ProviceName", name2);
            RegionCodeDecoder$Region regionCodeDecoder$Region8 = regionCodeDecoder$RegionArr[2];
            intent.putExtra("CityName", regionCodeDecoder$Region8 == null ? null : regionCodeDecoder$Region8.getName());
            intent.putExtra("Country", code);
            intent.putExtra("Contact_Province", code2);
            RegionCodeDecoder$Region regionCodeDecoder$Region9 = regionCodeDecoder$RegionArr[2];
            intent.putExtra("Contact_City", regionCodeDecoder$Region9 == null ? null : regionCodeDecoder$Region9.getCode());
            hideVKB();
            setResult(-1, intent);
            finish();
            return false;
        }
        RegionCodeDecoder$Region regionCodeDecoder$Region10 = ((ZonePreference) preference).K;
        if (regionCodeDecoder$Region10 == null || com.tencent.mm.sdk.platformtools.x8.K0(regionCodeDecoder$Region10.getCode())) {
            StringBuilder sb6 = new StringBuilder("onPreferenceTreeClick error item, code:");
            sb6.append(regionCodeDecoder$Region10 == null ? -1 : regionCodeDecoder$Region10.getCode());
            sb6.append(" ,name:");
            sb6.append(regionCodeDecoder$Region10 == null ? "null" : regionCodeDecoder$Region10.getName());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiStageCitySelectUI", sb6.toString(), null);
            return false;
        }
        if (this.f196879p == 3) {
            this.f196872f = "CN";
            this.f196873g = regionCodeDecoder$Region10.getCode();
            this.f196876m = regionCodeDecoder$Region10.getName();
        }
        int i16 = this.f196879p;
        if (i16 == 0) {
            this.f196872f = regionCodeDecoder$Region10.getCode();
            this.f196875i = regionCodeDecoder$Region10.getName();
        } else if (i16 == 1) {
            this.f196873g = regionCodeDecoder$Region10.getCode();
            this.f196876m = regionCodeDecoder$Region10.getName();
        } else if (i16 == 2) {
            this.f196874h = regionCodeDecoder$Region10.getCode();
            this.f196877n = regionCodeDecoder$Region10.getName();
            if ("CN".equalsIgnoreCase(this.f196872f) || "HK".equalsIgnoreCase(this.f196872f) || "MO".equalsIgnoreCase(this.f196872f) || "TW".equalsIgnoreCase(this.f196872f)) {
                this.f196875i = null;
            } else {
                this.f196876m = null;
            }
        } else if (i16 == 4) {
            if (regionCodeDecoder$Region10.getParent() != null && !regionCodeDecoder$Region10.hasChildren()) {
                this.f196874h = regionCodeDecoder$Region10.getCode();
                this.f196877n = regionCodeDecoder$Region10.getName();
                this.f196873g = regionCodeDecoder$Region10.getParent().getCode();
                this.f196876m = regionCodeDecoder$Region10.getParent().getName();
                this.f196872f = regionCodeDecoder$Region10.getCountryCode();
                this.f196875i = null;
            } else if (!regionCodeDecoder$Region10.hasChildren() || regionCodeDecoder$Region10.getParent() == null) {
                this.f196872f = regionCodeDecoder$Region10.getCode();
                this.f196875i = regionCodeDecoder$Region10.getName();
                this.f196873g = null;
                this.f196876m = null;
                this.f196874h = null;
                this.f196877n = null;
            } else {
                this.f196873g = regionCodeDecoder$Region10.getCode();
                this.f196876m = regionCodeDecoder$Region10.getName();
                this.f196872f = regionCodeDecoder$Region10.getCountryCode();
                this.f196875i = null;
            }
        }
        if (regionCodeDecoder$Region10.hasChildren()) {
            Intent intent2 = new Intent(this, (Class<?>) MultiStageCitySelectUI.class);
            Bundle bundle = new Bundle();
            bundle.putString("Country", this.f196872f);
            bundle.putString("Provice", this.f196873g);
            bundle.putString("CountryName", this.f196875i);
            bundle.putString("ProviceName", this.f196876m);
            bundle.putBoolean("GetAddress", this.f196881r);
            bundle.putBoolean("ShowSelectedLocation", this.f196883t);
            bundle.putString("SelectedCountryCode", getIntent().getStringExtra("SelectedCountryCode"));
            bundle.putString("SelectedProvinceCode", getIntent().getStringExtra("SelectedProvinceCode"));
            bundle.putString("SelectedCityCode", getIntent().getStringExtra("SelectedCityCode"));
            bundle.putBoolean("IsAutoPosition", false);
            if (this.f196878o) {
                String countryCode = regionCodeDecoder$Region10.getCountryCode();
                if (com.tencent.mm.sdk.platformtools.x8.K0(countryCode)) {
                    countryCode = this.f196872f;
                }
                if ("CN".equalsIgnoreCase(countryCode) || "HK".equalsIgnoreCase(countryCode) || "MO".equalsIgnoreCase(countryCode) || "TW".equalsIgnoreCase(countryCode)) {
                    bundle.putBoolean("IsNeedShowSearchBar", true);
                }
                String code3 = regionCodeDecoder$Region10.getCode();
                if ("HK".equalsIgnoreCase(code3) || "MO".equalsIgnoreCase(code3) || "TW".equalsIgnoreCase(code3)) {
                    bundle.putString("Country", code3);
                    bundle.putString("CountryName", regionCodeDecoder$Region10.getName());
                    bundle.remove("Provice");
                }
            }
            intent2.putExtras(bundle);
            hideVKB();
            startActivityForResult(intent2, 1);
        } else {
            if (!this.f196881r) {
                nt0.n8.b().q().w(12324, this.f196872f);
                nt0.n8.b().q().w(12325, this.f196873g);
                nt0.n8.b().q().w(12326, this.f196874h);
                com.tencent.mm.plugin.report.service.c1.e(4, 5);
                N6();
            }
            Intent intent3 = new Intent();
            intent3.putExtra("CountryName", this.f196875i);
            intent3.putExtra("ProviceName", this.f196876m);
            intent3.putExtra("CityName", this.f196877n);
            intent3.putExtra("Country", this.f196872f);
            intent3.putExtra("Contact_Province", this.f196873g);
            intent3.putExtra("Contact_City", this.f196874h);
            hideVKB();
            setResult(-1, intent3);
            finish();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (iArr.length == 0 || i16 != 64 || iArr[0] == 0) {
            return;
        }
        ZoneRecommandPreference zoneRecommandPreference = this.f196888y;
        if (zoneRecommandPreference != null) {
            zoneRecommandPreference.N = 2;
            zoneRecommandPreference.T();
        }
        this.f196887x = false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f196887x && this.f196882s) {
            boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 64, null, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "settings district,checkPermission checkLocation[%b]", Boolean.valueOf(zGa));
            if (zGa) {
                if (this.f196889z == null) {
                    ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                    this.f196889z = ru0.p.d();
                }
                if (this.f196882s) {
                    if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.LOCAION, new a6(this))) {
                        return;
                    }
                    ((ru0.p) this.f196889z).j(this.E, true, false, false);
                }
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        RegionCodeDecoder$Region regionCodeDecoder$Region;
        RegionCodeDecoder$Region regionCodeDecoder$Region2;
        if (i16 != 0 || i17 != 0) {
            ZoneRecommandPreference zoneRecommandPreference = this.f196888y;
            if (zoneRecommandPreference != null) {
                zoneRecommandPreference.N = 2;
                zoneRecommandPreference.T();
                return;
            }
            return;
        }
        if (n1Var.getType() == 665) {
            x03.y yVar = (x03.y) n1Var;
            String str2 = yVar.f419310f;
            String str3 = yVar.f419311g;
            String str4 = yVar.f419312h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "current location country %s, province %s, city %s", str2, str3, str4);
            RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrG = com.tencent.mm.storage.e9.k().g();
            RegionCodeDecoder$Region regionCodeDecoder$Region3 = null;
            if (regionCodeDecoder$RegionArrG != null) {
                int i18 = 0;
                for (RegionCodeDecoder$Region regionCodeDecoder$Region4 : regionCodeDecoder$RegionArrG) {
                    if (regionCodeDecoder$Region4.getCode().equalsIgnoreCase(str2)) {
                        RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrN = com.tencent.mm.storage.e9.k().n(regionCodeDecoder$Region4.getCode());
                        int length = regionCodeDecoder$RegionArrN.length;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= length) {
                                regionCodeDecoder$Region2 = null;
                                break;
                            }
                            regionCodeDecoder$Region2 = regionCodeDecoder$RegionArrN[i19];
                            if (regionCodeDecoder$Region2.getCode().equalsIgnoreCase(str3)) {
                                RegionCodeDecoder$Region[] regionCodeDecoder$RegionArrE = com.tencent.mm.storage.e9.k().e(regionCodeDecoder$Region4.getCode(), regionCodeDecoder$Region2.getCode());
                                int length2 = regionCodeDecoder$RegionArrE.length;
                                while (true) {
                                    if (i18 >= length2) {
                                        break;
                                    }
                                    RegionCodeDecoder$Region regionCodeDecoder$Region5 = regionCodeDecoder$RegionArrE[i18];
                                    if (regionCodeDecoder$Region5.getCode().equalsIgnoreCase(str4)) {
                                        regionCodeDecoder$Region3 = regionCodeDecoder$Region5;
                                        break;
                                    }
                                    i18++;
                                }
                            } else {
                                i19++;
                            }
                        }
                        regionCodeDecoder$Region = regionCodeDecoder$Region3;
                        regionCodeDecoder$Region3 = regionCodeDecoder$Region4;
                    }
                }
                regionCodeDecoder$Region = null;
                regionCodeDecoder$Region2 = null;
            } else {
                regionCodeDecoder$Region = null;
                regionCodeDecoder$Region2 = null;
            }
            if (regionCodeDecoder$Region3 == null && regionCodeDecoder$Region2 == null && regionCodeDecoder$Region == null) {
                ZoneRecommandPreference zoneRecommandPreference2 = this.f196888y;
                if (zoneRecommandPreference2 != null) {
                    zoneRecommandPreference2.N = 2;
                    zoneRecommandPreference2.T();
                    return;
                }
                return;
            }
            ZoneRecommandPreference zoneRecommandPreference3 = this.f196888y;
            if (zoneRecommandPreference3 != null) {
                zoneRecommandPreference3.N = 1;
                zoneRecommandPreference3.K = regionCodeDecoder$Region3;
                zoneRecommandPreference3.L = regionCodeDecoder$Region2;
                zoneRecommandPreference3.M = regionCodeDecoder$Region;
                zoneRecommandPreference3.T();
            }
        }
    }
}
