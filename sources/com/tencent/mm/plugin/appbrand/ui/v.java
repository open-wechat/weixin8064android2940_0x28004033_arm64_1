package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.ui.base.preference.RightBelowPreference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import wq4.k37;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f85026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgSettingData f85027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k37 f85028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f85029g;

    public v(AppBrandAuthorizeUI appBrandAuthorizeUI, List list, SubscribeMsgSettingData subscribeMsgSettingData, k37 k37Var) {
        this.f85029g = appBrandAuthorizeUI;
        this.f85026d = list;
        this.f85027e = subscribeMsgSettingData;
        this.f85028f = k37Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        String[] strArr2;
        String[] strArr3 = AppBrandAuthorizeUI.Y;
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f85029g;
        appBrandAuthorizeUI.getClass();
        List list = this.f85026d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "updatePreferencesInternal, authItems size = %d", Integer.valueOf(list.size()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SubscribeMsgSettingData subscribeMsgSettingData = this.f85027e;
        if (subscribeMsgSettingData != null && subscribeMsgSettingData.f67714d) {
            Preference preference = new Preference(appBrandAuthorizeUI);
            preference.f186195v = false;
            preference.J("preference_key_subscribe_msg");
            preference.S(appBrandAuthorizeUI.getContext().getString(R.string.a57));
            preference.P(subscribeMsgSettingData.f67715e ? "" : appBrandAuthorizeUI.getContext().getString(R.string.a58));
            linkedHashMap.put(preference.f186190q, preference);
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            wq4.ya yaVar = (wq4.ya) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "updatePreferencesInternal, find scope:%s, state:%d", yaVar.f415023d, Integer.valueOf(yaVar.f415025f));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userLocationBackground")) {
                appBrandAuthorizeUI.f84091t = yaVar;
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userLocation")) {
                appBrandAuthorizeUI.f84090s = yaVar;
                Preference preference2 = new Preference(appBrandAuthorizeUI);
                appBrandAuthorizeUI.f84086o = preference2;
                preference2.f186195v = false;
                preference2.J(yaVar.f415023d);
                appBrandAuthorizeUI.f84086o.P(yaVar.f415027h);
                appBrandAuthorizeUI.f84086o.S(yaVar.f415024e);
                Preference preference3 = appBrandAuthorizeUI.f84086o;
                linkedHashMap.put(preference3.f186190q, preference3);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userFuzzyLocation")) {
                appBrandAuthorizeUI.f84092u = yaVar;
                Preference preference4 = new Preference(appBrandAuthorizeUI);
                appBrandAuthorizeUI.f84087p = preference4;
                preference4.f186195v = false;
                preference4.J(yaVar.f415023d);
                appBrandAuthorizeUI.f84087p.P(yaVar.f415027h);
                appBrandAuthorizeUI.f84087p.S(yaVar.f415024e);
                Preference preference5 = appBrandAuthorizeUI.f84087p;
                linkedHashMap.put(preference5.f186190q, preference5);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.bluetoothBackground")) {
                appBrandAuthorizeUI.I = yaVar;
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.bluetooth")) {
                appBrandAuthorizeUI.H = yaVar;
                Preference preference6 = new Preference(appBrandAuthorizeUI);
                appBrandAuthorizeUI.G = preference6;
                preference6.f186195v = false;
                preference6.J(yaVar.f415023d);
                appBrandAuthorizeUI.G.P(yaVar.f415027h);
                appBrandAuthorizeUI.G.S(yaVar.f415024e);
                Preference preference7 = appBrandAuthorizeUI.G;
                linkedHashMap.put(preference7.f186190q, preference7);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userInfo")) {
                if (appBrandAuthorizeUI.f84088q == null) {
                    appBrandAuthorizeUI.f84088q = new IconPreference(appBrandAuthorizeUI);
                }
                if (yaVar.f415026g == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "scope userinfo's UserAvatarInfo is null, can not be add into Preference", null);
                } else {
                    IconPreference iconPreference = appBrandAuthorizeUI.f84088q;
                    iconPreference.f186195v = false;
                    appBrandAuthorizeUI.i7(iconPreference, yaVar);
                    IconPreference iconPreference2 = appBrandAuthorizeUI.f84088q;
                    linkedHashMap.put(iconPreference2.f186190q, iconPreference2);
                }
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userProfileChange")) {
                IconPreference iconPreference3 = new IconPreference(appBrandAuthorizeUI);
                appBrandAuthorizeUI.f84089r = iconPreference3;
                if (yaVar.f415026g == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "scope userinfo's UserAvatarInfo is null, can not be add into Preference", null);
                } else {
                    iconPreference3.f186195v = false;
                    appBrandAuthorizeUI.j7(iconPreference3, yaVar);
                    IconPreference iconPreference4 = appBrandAuthorizeUI.f84089r;
                    linkedHashMap.put(iconPreference4.f186190q, iconPreference4);
                }
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.devicePanel")) {
                RightBelowPreference rightBelowPreference = new RightBelowPreference(appBrandAuthorizeUI);
                rightBelowPreference.f186195v = false;
                rightBelowPreference.J(yaVar.f415023d);
                rightBelowPreference.S(yaVar.f415024e);
                rightBelowPreference.P(yaVar.f415027h);
                rightBelowPreference.L = yaVar.f415025f == 1 ? appBrandAuthorizeUI.getString(R.string.f46032jq) : appBrandAuthorizeUI.getString(R.string.f46026jk);
                linkedHashMap.put(rightBelowPreference.f186190q, rightBelowPreference);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) || !yaVar.f415023d.equalsIgnoreCase("scope.EmployeeRelation")) {
                CheckBoxPreference checkBoxPreference = new CheckBoxPreference(appBrandAuthorizeUI);
                checkBoxPreference.f186195v = false;
                checkBoxPreference.J(yaVar.f415023d);
                checkBoxPreference.S(yaVar.f415024e);
                checkBoxPreference.P(yaVar.f415027h);
                checkBoxPreference.K = yaVar.f415025f == 1;
                linkedHashMap.put(checkBoxPreference.f186190q, checkBoxPreference);
            } else {
                Preference preference8 = new Preference(appBrandAuthorizeUI);
                preference8.f186195v = false;
                preference8.J("preference_key_employee_relation_info");
                preference8.S(yaVar.f415024e);
                preference8.P(yaVar.f415029m);
                linkedHashMap.put(preference8.f186190q, preference8);
            }
        }
        Preference preference9 = new Preference(appBrandAuthorizeUI);
        preference9.f186195v = false;
        preference9.J("preference_key_voip_device_list");
        preference9.S(appBrandAuthorizeUI.getContext().getString(R.string.a5k));
        linkedHashMap.put(preference9.f186190q, preference9);
        if (appBrandAuthorizeUI.e7()) {
            CheckBoxPreference checkBoxPreference2 = new CheckBoxPreference(appBrandAuthorizeUI);
            checkBoxPreference2.f186195v = false;
            checkBoxPreference2.J("preference_key_notify_msg");
            checkBoxPreference2.K = appBrandAuthorizeUI.T;
            checkBoxPreference2.S(appBrandAuthorizeUI.getContext().getString(R.string.f46614a35));
            linkedHashMap.put(checkBoxPreference2.f186190q, checkBoxPreference2);
        }
        if (tc1.n0.f363535a.e(this.f85028f)) {
            Preference preference10 = new Preference(appBrandAuthorizeUI);
            preference10.f186195v = false;
            preference10.J("preference_key_user_info");
            preference10.S(appBrandAuthorizeUI.getContext().getString(R.string.a09));
            linkedHashMap.put(preference10.f186190q, preference10);
        }
        Preference preference11 = new Preference(appBrandAuthorizeUI);
        preference11.f186195v = false;
        preference11.J("preference_key_privacy_use_record");
        preference11.S(appBrandAuthorizeUI.getContext().getString(R.string.a4_));
        linkedHashMap.put(preference11.f186190q, preference11);
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap map2 = new HashMap();
        Iterator it5 = linkedHashMap.values().iterator();
        Preference preference12 = null;
        Preference preference13 = null;
        Preference preference14 = null;
        while (true) {
            boolean zHasNext = it5.hasNext();
            strArr = AppBrandAuthorizeUI.Z;
            strArr2 = AppBrandAuthorizeUI.Y;
            if (!zHasNext) {
                break;
            }
            Preference preference15 = (Preference) it5.next();
            if (Arrays.asList(strArr).contains(preference15.f186190q)) {
                map2.put(preference15.f186190q, preference15);
            } else if (Arrays.asList(strArr2).contains(preference15.f186190q)) {
                map.put(preference15.f186190q, preference15);
            } else if ("scope.devicePanel".equals(preference15.f186190q)) {
                preference12 = preference15;
            } else if ("preference_key_user_info".equals(preference15.f186190q)) {
                preference13 = preference15;
            } else if ("preference_key_privacy_use_record".equals(preference15.f186190q)) {
                preference14 = preference15;
            } else {
                linkedHashMap2.put(preference15.f186190q, preference15);
            }
        }
        for (int i16 = 0; i16 < 7; i16++) {
            Preference preference16 = (Preference) map.get(strArr2[i16]);
            if (preference16 != null) {
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference16, -1);
            }
        }
        Iterator it6 = linkedHashMap2.values().iterator();
        while (it6.hasNext()) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d((Preference) it6.next(), -1);
        }
        if (map2.size() > 0) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(new PreferenceSmallCategory(appBrandAuthorizeUI.getContext(), null), -1);
        }
        for (int i17 = 0; i17 < 2; i17++) {
            Preference preference17 = (Preference) map2.get(strArr[i17]);
            if (preference17 != null) {
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference17, -1);
            }
        }
        if (preference12 != null) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(new PreferenceSmallCategory(appBrandAuthorizeUI.getContext(), null), -1);
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference12, -1);
        }
        if (preference13 != null) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(new PreferenceSmallCategory(appBrandAuthorizeUI.getContext(), null), -1);
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference13, -1);
        }
        if (preference14 != null) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(new PreferenceSmallCategory(appBrandAuthorizeUI.getContext(), null), -1);
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).d(preference14, -1);
        }
        appBrandAuthorizeUI.h7();
        appBrandAuthorizeUI.f7();
        Preference preference18 = appBrandAuthorizeUI.f84087p;
        if (preference18 != null) {
            if (appBrandAuthorizeUI.f84092u.f415025f != 1) {
                preference18.O(R.string.f46036ju);
            } else {
                preference18.O(R.string.f46035jt);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
        if (appBrandAuthorizeUI.W.size() == 0) {
            ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).m("preference_key_voip_device_list", true);
        }
    }
}
