package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandNotifyMessageStatusChangedEvent;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;
import com.tencent.mm.plugin.appbrand.ui.privacy.AppBrandPrivacyPageContainerUI;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.plugin.appbrand.ui.privacy.use_record.AppBrandPrivacyUseRecordPage;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.g27;
import wq4.hj3;
import wq4.ij3;
import wq4.k37;
import wq4.pq5;
import wq4.qq5;
import wq4.ri6;
import wq4.s17;
import wq4.si6;
import wq4.t17;
import wq4.yz6;
import wq4.zz6;

/* loaded from: classes13.dex */
public class AppBrandAuthorizeUI extends MMPreference {
    public static final String[] Y = {"preference_key_subscribe_msg", "scope.userInfo", "scope.userProfileChange", "scope.userLocation", "scope.userFuzzyLocation", "scope.bluetooth", "preference_key_employee_relation_info"};
    public static final String[] Z = {"scope.receiptQrCode", "scope.personalC2CPay"};
    public com.tencent.mm.ui.widget.dialog.r3 F;
    public Preference G;
    public wq4.ya H;
    public wq4.ya I;
    public SubscribeMsgSettingData N;
    public MMUserAvatarInfo P;
    public MMUserAvatarInfo Q;
    public a1 R;
    public boolean S;
    public boolean T;

    /* renamed from: g */
    public String f84081g;

    /* renamed from: h */
    public int f84082h;

    /* renamed from: i */
    public String f84083i;

    /* renamed from: m */
    public WxaProfileAttributes f84084m;

    /* renamed from: n */
    public com.tencent.mm.ui.base.preference.r f84085n;

    /* renamed from: o */
    public Preference f84086o;

    /* renamed from: p */
    public Preference f84087p;

    /* renamed from: q */
    public IconPreference f84088q;

    /* renamed from: r */
    public IconPreference f84089r;

    /* renamed from: s */
    public wq4.ya f84090s;

    /* renamed from: t */
    public wq4.ya f84091t;

    /* renamed from: u */
    public wq4.ya f84092u;

    /* renamed from: v */
    public wq4.ya f84093v;

    /* renamed from: w */
    public wq4.ya f84094w;

    /* renamed from: x */
    public int f84095x;

    /* renamed from: y */
    public int f84096y;

    /* renamed from: e */
    public List f84079e = new ArrayList();

    /* renamed from: f */
    public k37 f84080f = null;

    /* renamed from: z */
    public boolean f84097z = false;
    public boolean A = true;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;

    /* renamed from: J */
    public boolean f84078J = false;
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public boolean U = false;
    public boolean V = true;
    public final LinkedList W = new LinkedList();
    public final IListener X = new IListener<AppBrandNotifyMessageStatusChangedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1390647424;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandNotifyMessageStatusChangedEvent appBrandNotifyMessageStatusChangedEvent = (AppBrandNotifyMessageStatusChangedEvent) iEvent;
            AppBrandAuthorizeUI appBrandAuthorizeUI = AppBrandAuthorizeUI.this;
            com.tencent.mm.ui.base.preference.r rVar = appBrandAuthorizeUI.f84085n;
            if (rVar == null || ((com.tencent.mm.ui.base.preference.h0) rVar).h("preference_key_notify_msg") == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "change notify preferent status by event", null);
            ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).h("preference_key_notify_msg")).W(appBrandNotifyMessageStatusChangedEvent.f51328g.f214308b);
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI$1 */
    /* loaded from: classes7.dex */
    public class AnonymousClass1 extends IListener<AppBrandNotifyMessageStatusChangedEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1390647424;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandNotifyMessageStatusChangedEvent appBrandNotifyMessageStatusChangedEvent = (AppBrandNotifyMessageStatusChangedEvent) iEvent;
            AppBrandAuthorizeUI appBrandAuthorizeUI = AppBrandAuthorizeUI.this;
            com.tencent.mm.ui.base.preference.r rVar = appBrandAuthorizeUI.f84085n;
            if (rVar == null || ((com.tencent.mm.ui.base.preference.h0) rVar).h("preference_key_notify_msg") == null) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "change notify preferent status by event", null);
            ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).h("preference_key_notify_msg")).W(appBrandNotifyMessageStatusChangedEvent.f51328g.f214308b);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M6(com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI r5, java.util.List r6, com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData r7, wq4.k37 r8) {
        /*
            boolean r0 = r5.L
            if (r0 == 0) goto La6
            boolean r0 = r5.M
            if (r0 == 0) goto La6
            boolean r0 = r5.e7()
            if (r0 == 0) goto L12
            boolean r0 = r5.U
            if (r0 == 0) goto La6
        L12:
            java.lang.String r0 = r5.f84081g
            boolean r0 = U6(r0, r6)
            r5.D = r0
            java.lang.String r0 = r5.f84081g
            boolean r0 = T6(r0, r6)
            r5.f84078J = r0
            r5.e7()
            boolean r0 = r5.D
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L59
            java.util.Iterator r0 = r6.iterator()
        L35:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L56
            java.lang.Object r3 = r0.next()
            wq4.ya r3 = (wq4.ya) r3
            java.lang.String r4 = r3.f415023d
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L35
            java.lang.String r3 = r3.f415023d
            java.lang.String r4 = "scope.userLocation"
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L35
            r0 = r2
            goto L57
        L56:
            r0 = r1
        L57:
            if (r0 != 0) goto L5f
        L59:
            r5.Y6()
            r5.X6()
        L5f:
            boolean r0 = r5.f84078J
            if (r0 == 0) goto L96
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L90
            java.util.Iterator r0 = r6.iterator()
        L6d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8d
            java.lang.Object r3 = r0.next()
            wq4.ya r3 = (wq4.ya) r3
            java.lang.String r4 = r3.f415023d
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L6d
            java.lang.String r3 = r3.f415023d
            java.lang.String r4 = "scope.bluetooth"
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L6d
            goto L8e
        L8d:
            r2 = r1
        L8e:
            if (r2 != 0) goto L96
        L90:
            r5.W6()
            r5.V6()
        L96:
            com.tencent.mm.plugin.appbrand.ui.u r0 = new com.tencent.mm.plugin.appbrand.ui.u
            r0.<init>(r5, r1)
            r5.runOnUiThread(r0)
            com.tencent.mm.plugin.appbrand.ui.v r0 = new com.tencent.mm.plugin.appbrand.ui.v
            r0.<init>(r5, r6, r7, r8)
            r5.runOnUiThread(r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI.M6(com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI, java.util.List, com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData, wq4.k37):void");
    }

    public static void N6(AppBrandAuthorizeUI appBrandAuthorizeUI, boolean z16, boolean z17, Preference preference, com.tencent.mm.ui.base.preference.r rVar, wq4.ya yaVar) {
        appBrandAuthorizeUI.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new r0(appBrandAuthorizeUI, z16, preference, z17, yaVar, rVar));
    }

    public static void O6(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        appBrandAuthorizeUI.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new o(appBrandAuthorizeUI));
    }

    public static void P6(AppBrandAuthorizeUI appBrandAuthorizeUI, int i16) {
        appBrandAuthorizeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "updateLocationAuthState, state:%d", Integer.valueOf(i16));
        appBrandAuthorizeUI.Y6();
        appBrandAuthorizeUI.X6();
        if (i16 == 2) {
            wq4.ya yaVar = appBrandAuthorizeUI.f84091t;
            if (yaVar != null) {
                yaVar.f415025f = 1;
            }
            wq4.ya yaVar2 = appBrandAuthorizeUI.f84090s;
            if (yaVar2 != null) {
                yaVar2.f415025f = 1;
                return;
            }
            return;
        }
        if (i16 == 1) {
            wq4.ya yaVar3 = appBrandAuthorizeUI.f84090s;
            if (yaVar3 != null) {
                yaVar3.f415025f = 1;
            }
            wq4.ya yaVar4 = appBrandAuthorizeUI.f84091t;
            if (yaVar4 != null) {
                yaVar4.f415025f = 2;
                return;
            }
            return;
        }
        wq4.ya yaVar5 = appBrandAuthorizeUI.f84090s;
        if (yaVar5 != null) {
            yaVar5.f415025f = 2;
        }
        wq4.ya yaVar6 = appBrandAuthorizeUI.f84091t;
        if (yaVar6 != null) {
            yaVar6.f415025f = 2;
        }
    }

    public static void Q6(AppBrandAuthorizeUI appBrandAuthorizeUI, int i16) {
        appBrandAuthorizeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "updateFyzzyLocationAuthState, state:%d", Integer.valueOf(i16));
        if (appBrandAuthorizeUI.f84092u == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "create AuthItemLocation", null);
            wq4.ya yaVar = new wq4.ya();
            appBrandAuthorizeUI.f84092u = yaVar;
            yaVar.f415025f = 2;
            yaVar.f415023d = "scope.userFuzzyLocation";
            yaVar.f415024e = appBrandAuthorizeUI.getString(R.string.jp);
            appBrandAuthorizeUI.f84079e.add(appBrandAuthorizeUI.f84090s);
        }
        if (i16 == 2) {
            appBrandAuthorizeUI.f84092u.f415025f = 1;
        } else if (i16 == 1) {
            appBrandAuthorizeUI.f84092u.f415025f = 1;
        } else {
            appBrandAuthorizeUI.f84092u.f415025f = 2;
        }
    }

    public static boolean R6(List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wq4.ya yaVar = (wq4.ya) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.bluetoothBackground")) {
                return true;
            }
        }
        return false;
    }

    public static boolean S6(List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wq4.ya yaVar = (wq4.ya) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userLocationBackground")) {
                return true;
            }
        }
        return false;
    }

    public static boolean T6(String str, List list) {
        return (com.tencent.mm.sdk.platformtools.x8.K0(str) ? false : com.tencent.mm.sdk.platformtools.r4.H("appbrand_background_config").i(String.format("%s_bluetooth_background_required", str), false)) || R6(list);
    }

    public static boolean U6(String str, List list) {
        boolean z16;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wq4.ya yaVar = (wq4.ya) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(yaVar.f415023d) && yaVar.f415023d.equalsIgnoreCase("scope.userFuzzyLocation")) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            return false;
        }
        return (com.tencent.mm.sdk.platformtools.x8.K0(str) ? false : com.tencent.mm.sdk.platformtools.r4.H("appbrand_background_config").i(String.format("%s_location_background_required", str), false)) || S6(list);
    }

    public final void V6() {
        if (this.I == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "create AuthItemBluetoothBackground", null);
            wq4.ya yaVar = new wq4.ya();
            this.I = yaVar;
            yaVar.f415025f = 2;
            yaVar.f415023d = "scope.bluetoothBackground";
            yaVar.f415024e = getString(R.string.jj);
            this.f84079e.add(this.I);
        }
    }

    public final void W6() {
        if (this.H == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "create AuthItemBluetooth", null);
            wq4.ya yaVar = new wq4.ya();
            this.H = yaVar;
            yaVar.f415025f = 2;
            yaVar.f415023d = "scope.bluetooth";
            yaVar.f415024e = getString(R.string.jj);
            this.f84079e.add(this.H);
        }
    }

    public final void X6() {
        if (this.f84091t == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "create AuthItemLocationBackground", null);
            wq4.ya yaVar = new wq4.ya();
            this.f84091t = yaVar;
            yaVar.f415025f = 2;
            yaVar.f415023d = "scope.userLocationBackground";
            yaVar.f415024e = getString(R.string.jp);
            this.f84079e.add(this.f84091t);
        }
    }

    public final void Y6() {
        if (this.f84090s == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "create AuthItemLocation", null);
            wq4.ya yaVar = new wq4.ya();
            this.f84090s = yaVar;
            yaVar.f415025f = 2;
            yaVar.f415023d = "scope.userLocation";
            yaVar.f415024e = getString(R.string.jp);
            this.f84079e.add(this.f84090s);
        }
    }

    public final void Z6() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hj3();
        lVar.f66575b = new ij3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getwxamsgconfig";
        lVar.f66577d = 357;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.c3.e(lVar.a(), new r(this), true, this);
    }

    public final int a7() {
        wq4.ya yaVar = this.H;
        if (((yaVar == null || yaVar.f415025f != 1) ? (char) 2 : (char) 1) == 2) {
            return 0;
        }
        wq4.ya yaVar2 = this.I;
        return ((yaVar2 == null || yaVar2.f415025f != 1) ? (char) 2 : (char) 1) == 2 ? 1 : 2;
    }

    public final int b7() {
        wq4.ya yaVar = this.f84090s;
        if (((yaVar == null || yaVar.f415025f != 1) ? (char) 2 : (char) 1) == 2) {
            return 0;
        }
        wq4.ya yaVar2 = this.f84091t;
        return ((yaVar2 == null || yaVar2.f415025f != 1) ? (char) 2 : (char) 1) == 2 ? 1 : 2;
    }

    public final void c7(List list, z0 z0Var) {
        if (com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.x3.h(new k(this, list, z0Var));
            return;
        }
        tw4.u7.makeText(this, getString(R.string.wu), 1).show();
        if (z0Var != null) {
            z0Var.a(false);
        }
    }

    public final void d7() throws JSONException {
        int i16;
        if (this.B) {
            JSONArray jSONArray = new JSONArray();
            for (wq4.ya yaVar : this.f84079e) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("scope", yaVar.f415023d);
                    jSONObject.put("state", yaVar.f415025f);
                    jSONObject.put("desc", yaVar.f415024e);
                    jSONArray.put(jSONObject);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandAuthorizeUI", e16, "", new Object[0]);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            SubscribeMsgSettingData subscribeMsgSettingData = this.N;
            if (subscribeMsgSettingData != null) {
                try {
                    jSONObject2.put("mainSwitch", subscribeMsgSettingData.f67715e);
                    JSONArray jSONArray2 = new JSONArray();
                    for (SubscribeMsgTmpItem subscribeMsgTmpItem : this.N.f67716f) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, subscribeMsgTmpItem.f67682e);
                        jSONObject3.put("templateId", subscribeMsgTmpItem.f67683f);
                        jSONObject3.put("templateType", subscribeMsgTmpItem.f67684g);
                        if (subscribeMsgTmpItem.f67692r) {
                            i16 = -1;
                        } else {
                            int i17 = subscribeMsgTmpItem.f67687m;
                            i16 = 1;
                            if (i17 != 1 && i17 == 0) {
                                i16 = 0;
                            }
                        }
                        jSONObject3.put("status", i16);
                        jSONObject3.put("acceptAudio", subscribeMsgTmpItem.f67695u);
                        jSONObject3.put("isAudioTemplate", subscribeMsgTmpItem.f67694t);
                        jSONObject3.put("tid", subscribeMsgTmpItem.f67693s);
                        jSONArray2.put(jSONObject3);
                    }
                    jSONObject2.put("templatesInfo", jSONArray2);
                } catch (JSONException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandAuthorizeUI", e17, "", new Object[0]);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "setResData, authInfo:%s", jSONArray);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "setResData, subscriptionsSetting:%s", jSONObject2);
            Intent intent = new Intent();
            intent.putExtra("key_app_authorize_state", jSONArray.toString());
            intent.putExtra("key_app_subscriptions_setting", jSONObject2.toString());
            setResult(-1, intent);
        }
    }

    public final boolean e7() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_notify_msg_enable, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "showNotifyMsgPreference, isABtestEnable: %b, isStarApp: %b", Boolean.valueOf(zNa), Boolean.valueOf(this.S));
        return this.S && zNa;
    }

    public final void f7() {
        if (this.G == null) {
            return;
        }
        int iA7 = a7();
        if (iA7 == 1) {
            this.G.O(R.string.jt);
        } else if (iA7 != 2) {
            this.G.O(R.string.ju);
        } else {
            this.G.O(R.string.jl);
        }
    }

    public final void g7(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "updateBluetoothAuthState, state:%d", Integer.valueOf(i16));
        W6();
        V6();
        if (i16 == 2) {
            wq4.ya yaVar = this.I;
            if (yaVar != null) {
                yaVar.f415025f = 1;
            }
            wq4.ya yaVar2 = this.H;
            if (yaVar2 != null) {
                yaVar2.f415025f = 1;
                return;
            }
            return;
        }
        if (i16 == 1) {
            wq4.ya yaVar3 = this.H;
            if (yaVar3 != null) {
                yaVar3.f415025f = 1;
            }
            wq4.ya yaVar4 = this.I;
            if (yaVar4 != null) {
                yaVar4.f415025f = 2;
                return;
            }
            return;
        }
        wq4.ya yaVar5 = this.H;
        if (yaVar5 != null) {
            yaVar5.f415025f = 2;
        }
        wq4.ya yaVar6 = this.I;
        if (yaVar6 != null) {
            yaVar6.f415025f = 2;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.d;
    }

    public final void h7() {
        if (this.f84086o == null) {
            return;
        }
        int iB7 = b7();
        if (iB7 == 1) {
            this.f84086o.O(R.string.jt);
        } else if (iB7 != 2) {
            this.f84086o.O(R.string.ju);
        } else {
            this.f84086o.O(R.string.js);
        }
    }

    public final void i7(IconPreference iconPreference, wq4.ya yaVar) {
        this.f84093v = yaVar;
        ri6 ri6Var = yaVar.f415026g;
        if (ri6Var == null) {
            return;
        }
        this.f84095x = ri6Var.f409087g;
        iconPreference.f0(is4.a.b(getContext(), 40), is4.a.b(getContext(), 40));
        iconPreference.f186195v = false;
        iconPreference.J(this.f84093v.f415023d);
        iconPreference.S(this.f84093v.f415024e);
        wq4.ya yaVar2 = this.f84093v;
        this.P = new MMUserAvatarInfo(yaVar2.f415026g, yaVar2.f415031o, yaVar2.f415030n, yaVar2.f415032p);
        if (this.f84093v.f415025f == 2) {
            iconPreference.O(R.string.ju);
            iconPreference.Y(null);
            iconPreference.a0(8);
            return;
        }
        iconPreference.P("");
        iconPreference.Z(R.drawable.cbh);
        iconPreference.a0(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo default_avatar_id = " + this.f84093v.f415026g.f409087g, null);
        Iterator it = this.f84093v.f415026g.f409084d.iterator();
        while (it.hasNext()) {
            si6 si6Var = (si6) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo list avatar id = " + si6Var.f409891d, null);
            if (this.f84093v.f415026g.f409087g == si6Var.f409891d) {
                wt0.d0.f417016a.m(new a0(this, iconPreference), si6Var.f409893f, new b0(this));
                return;
            }
        }
    }

    public final void j7(IconPreference iconPreference, wq4.ya yaVar) {
        this.f84094w = yaVar;
        ri6 ri6Var = yaVar.f415026g;
        if (ri6Var == null) {
            return;
        }
        this.f84096y = ri6Var.f409087g;
        iconPreference.f186195v = false;
        iconPreference.J(yaVar.f415023d);
        iconPreference.S(this.f84094w.f415024e);
        wq4.ya yaVar2 = this.f84094w;
        this.Q = new MMUserAvatarInfo(yaVar2.f415026g, yaVar2.f415031o, yaVar2.f415030n, yaVar2.f415032p);
        if (this.f84094w.f415025f == 2) {
            iconPreference.O(R.string.ju);
            iconPreference.Y(null);
            iconPreference.a0(8);
            iconPreference.d0(8);
            return;
        }
        iconPreference.P("");
        iconPreference.Z(R.drawable.cbh);
        iconPreference.a0(0);
        iconPreference.d0(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo default_avatar_id = " + this.f84094w.f415026g.f409087g, null);
        Iterator it = this.f84094w.f415026g.f409084d.iterator();
        while (it.hasNext()) {
            si6 si6Var = (si6) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo list avatar id = " + si6Var.f409891d, null);
            if (this.f84094w.f415026g.f409087g == si6Var.f409891d) {
                iconPreference.P(si6Var.f409892e);
                wt0.d0.f417016a.m(new d0(this, iconPreference), si6Var.f409893f, new e0(this));
                return;
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int i18;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 100 && intent != null) {
            SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) intent.getParcelableExtra("key_biz_data");
            if (subscribeMsgSettingData != null) {
                q50.e eVar = (q50.e) bv4.n0.c(q50.e.class);
                String userName = this.f84083i;
                y yVar = new y(this);
                ((p50.h) eVar).getClass();
                kotlin.jvm.internal.o.g(userName, "userName");
                ww0.m.f417756a.a(userName, subscribeMsgSettingData, this, yVar);
                com.tencent.mm.sdk.platformtools.x3.h(new n(this));
                return;
            }
            return;
        }
        if (i16 == 2 && intent != null) {
            i18 = intent.getBooleanExtra("key_result_is_open", true) ? 1 : 2;
            int intExtra = intent.getIntExtra("key_result_selected_user_id", 0);
            boolean booleanExtra = intent.getBooleanExtra("key_result_user_info_list_been_modified", false);
            wq4.ya yaVar = this.f84093v;
            if (yaVar != null) {
                if (this.f84095x == intExtra && yaVar.f415025f == i18 && !booleanExtra) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.x3.h(new n(this));
                this.f84097z = true;
                this.f84095x = intExtra;
                this.f84093v.f415025f = i18;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo select id" + this.f84095x, null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo main switch state" + this.f84093v.f415025f, null);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add("scope.userInfo");
                c7(arrayList, new w(this));
                return;
            }
            return;
        }
        if (i16 != 3 || intent == null) {
            return;
        }
        i18 = intent.getBooleanExtra("key_result_is_open", true) ? 1 : 2;
        int intExtra2 = intent.getIntExtra("key_result_selected_user_id", 0);
        boolean booleanExtra2 = intent.getBooleanExtra("key_result_user_info_list_been_modified", false);
        wq4.ya yaVar2 = this.f84094w;
        if (yaVar2 != null) {
            if (this.f84096y == intExtra2 && yaVar2.f415025f == i18 && !booleanExtra2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new n(this));
            this.f84097z = true;
            this.f84096y = intExtra2;
            this.f84094w.f415025f = i18;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo select id" + this.f84096y, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "userinfo main switch state" + this.f84094w.f415025f, null);
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add("scope.userProfileChange");
            c7(arrayList2, new x(this));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        d7();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        this.R = new a1(this);
        String stringExtra = getIntent().getStringExtra("key_username");
        this.f84083i = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "username is null", null);
            finish();
            return;
        }
        WxaProfileAttributes wxaProfileAttributesA = h21.q3.a(this.f84083i, false);
        this.f84084m = wxaProfileAttributesA;
        if (wxaProfileAttributesA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "attrs is null", null);
            finish();
            return;
        }
        this.B = getIntent().getBooleanExtra("key_app_authorize_jsapi", false);
        this.C = getIntent().getBooleanExtra("key_app_authorize_profile", false);
        setMMTitle(R.string.jr);
        setBackBtn(new l0(this));
        this.f84085n = getPreferenceScreen();
        WxaProfileAttributes wxaProfileAttributes = this.f84084m;
        this.f84081g = wxaProfileAttributes.f73076e;
        this.f84082h = wxaProfileAttributes.f73081m;
        this.S = com.tencent.mm.plugin.appbrand.app.h9.Ka().G0(this.f84083i, this.f84082h);
        String str = this.f84081g;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yz6();
        lVar.f66575b = new zz6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_getauthinfo";
        lVar.f66577d = 1115;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        yz6 yz6Var = new yz6();
        yz6Var.f415665d = str;
        yz6Var.f415666e = h21.m2.f258245a.a(str);
        lVar.f66574a = yz6Var;
        com.tencent.mm.modelbase.c3.e(lVar.a(), new l(this), true, this);
        String str2 = this.f84081g;
        rc1.b.f344143a.clear();
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new s17();
        lVar2.f66575b = new t17();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_getvoipdevicelist";
        lVar2.f66577d = 4892;
        lVar2.f66578e = 0;
        lVar2.f66579f = 0;
        s17 s17Var = new s17();
        s17Var.f409518d = str2;
        lVar2.f66574a = s17Var;
        com.tencent.mm.modelbase.c3.e(lVar2.a(), new p0(this), true, this);
        String str3 = this.B ? "1" : this.C ? "3" : "2";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "report enter authorize page:%s", str3);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v.a(this.f84081g, this.f84082h, System.currentTimeMillis(), 1, str3, 0);
        String userName = this.f84083i;
        q50.e eVar = (q50.e) bv4.n0.c(q50.e.class);
        q0 q0Var = new q0(this);
        ((p50.h) eVar).getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        ww0.k kVar = new ww0.k(userName, q0Var);
        ww0.j jVar = new ww0.j();
        jVar.f417751d = kVar;
        keep(jVar);
        nw0.f fVar = new nw0.f(userName, 3);
        fVar.f314853f = jVar;
        fVar.a(nw0.b.f314845a);
        if (e7()) {
            Z6();
        }
        this.X.alive();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.X.dead();
        tc1.n0 n0Var = tc1.n0.f363535a;
        String str = this.f84081g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.UserInfoRevokeRepository", "invalidateCachedUsageInfo, appId: " + str, null);
        if (str == null) {
            return;
        }
        ((HashMap) tc1.n0.f363536b).remove(str);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws ClassNotFoundException {
        boolean z16;
        Object[] objArr;
        String str = preference.f186190q;
        ArrayList arrayList = null;
        if (this.f84079e == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandAuthorizeUI", "onPreferenceTreeClick, authItem is null", null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "onPreferenceTreeClick, key is null", null);
            return false;
        }
        if (str.equalsIgnoreCase("preference_key_employee_relation_info")) {
            com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
            if (b5Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "onPreferenceTreeClick, appLauncher is null", null);
            } else {
                j11.w0 w0Var = new j11.w0();
                w0Var.f275971o = new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI$$a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        String[] strArr = AppBrandAuthorizeUI.Y;
                        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84098a;
                        appBrandAuthorizeUI.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "handleUnBind " + str2, null);
                        try {
                            if ("unbind".equals(new JSONObject(str2).optString("operationResult"))) {
                                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).w("preference_key_employee_relation_info");
                                SubscribeMsgSettingData subscribeMsgSettingData = appBrandAuthorizeUI.N;
                                if (subscribeMsgSettingData != null) {
                                    for (int size = subscribeMsgSettingData.f67716f.size() - 1; size > -1; size--) {
                                        if (((SubscribeMsgTmpItem) appBrandAuthorizeUI.N.f67716f.get(size)).f67700z == 1) {
                                            appBrandAuthorizeUI.N.f67716f.remove(size);
                                        }
                                    }
                                }
                                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
                            }
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "handleUnBind error ", e16);
                        }
                    }
                };
                w0Var.f275952b = "wx6bd2fb149a93a9c5";
                w0Var.f275956d = 0;
                w0Var.f275960f = "/packages/b2c-bind/pages/unbind-employee/unbind-employee.html";
                w0Var.f275967k = 1247;
                String str2 = this.f84081g;
                WxaProfileAttributes wxaProfileAttributes = this.f84084m;
                String str3 = wxaProfileAttributes.f73079h;
                String str4 = wxaProfileAttributes.f73077f;
                SubscribeMsgSettingData subscribeMsgSettingData = this.N;
                if (subscribeMsgSettingData != null && !subscribeMsgSettingData.f67716f.isEmpty()) {
                    List<SubscribeMsgTmpItem> list = this.N.f67716f;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (SubscribeMsgTmpItem subscribeMsgTmpItem : list) {
                        if (subscribeMsgTmpItem.f67700z == 1) {
                            arrayList2.add(subscribeMsgTmpItem.f67682e);
                        }
                    }
                    arrayList = arrayList2;
                }
                w0Var.f275965i = new e4(str2, str3, str4, arrayList);
                String str5 = this.f84081g;
                WxaProfileAttributes wxaProfileAttributes2 = this.f84084m;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickEmployRelation, appId=%s, username=%s, iconUrl=%s", str5, wxaProfileAttributes2.f73077f, wxaProfileAttributes2.f73079h);
                ((com.tencent.mm.plugin.appbrand.launching.oc) b5Var).Ia(this, w0Var);
            }
            return false;
        }
        if (str.equalsIgnoreCase("scope.userLocation")) {
            if (this.f84090s == null || this.f84084m == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, auth item location or attrs is null", null);
                return false;
            }
            int iB7 = b7();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, current location state:%s", Integer.valueOf(iB7));
            mmSetOnActivityResultCallback(new h0(this, iB7));
            Intent intent = new Intent(this, (Class<?>) AppBrandAuthorizeDetailUI.class);
            intent.putExtra("key_title", this.f84090s.f415024e);
            intent.putExtra("key_desc", getString(R.string.jy));
            intent.putExtra("key_desc_oversea", getString(R.string.jz));
            intent.putExtra("key_desc_oversea_for_location", nt0.b2.X());
            intent.putExtra("key_has_prefix", false);
            intent.putExtra("key_state", iB7);
            intent.putExtra("key_three_state", this.D);
            oq4.l.n(this, "appbrand", ".ui.AppBrandAuthorizeDetailUI", intent, 1);
            String str6 = this.D ? "1" : "2";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "report click location auth item:%s", str6);
            com.tencent.mm.plugin.appbrand.backgroundrunning.v.a(this.f84081g, this.f84082h, System.currentTimeMillis(), 2, str6, 0);
            return false;
        }
        if (str.equalsIgnoreCase("scope.userFuzzyLocation")) {
            wq4.ya yaVar = this.f84092u;
            if (yaVar == null) {
                z16 = false;
                objArr = null;
            } else {
                if (this.f84084m != null) {
                    int i16 = yaVar.f415025f;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, current location state:%s", Integer.valueOf(i16));
                    mmSetOnActivityResultCallback(new k0(this, i16));
                    Intent intent2 = new Intent(this, (Class<?>) AppBrandAuthorizeDetailUI.class);
                    intent2.putExtra("key_title", this.f84092u.f415024e);
                    intent2.putExtra("key_desc", getString(R.string.jw));
                    intent2.putExtra("key_desc_oversea", getString(R.string.jx));
                    intent2.putExtra("key_desc_oversea_for_location", nt0.b2.X());
                    z16 = false;
                    intent2.putExtra("key_has_prefix", false);
                    intent2.putExtra("key_state", i16 == 1 ? 1 : 0);
                    intent2.putExtra("key_three_state", false);
                    oq4.l.n(this, "appbrand", ".ui.AppBrandAuthorizeDetailUI", intent2, 5);
                    return z16;
                }
                objArr = null;
                z16 = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickLocationPreference, auth item location or attrs is null", objArr);
            return z16;
        }
        if (str.equalsIgnoreCase("scope.bluetooth")) {
            if (this.H == null || this.f84084m == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickBluetoothPreference, auth item bluetooth or attrs is null", null);
                return false;
            }
            final int iA7 = a7();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickBluetoothPreference, current bluetooth state:%s", Integer.valueOf(iA7));
            mmSetOnActivityResultCallback(new com.tencent.mm.ui.v9() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI$$b
                @Override // com.tencent.mm.ui.qc
                public final void mmOnActivityResult(int i17, int i18, Intent intent3) {
                    int i19;
                    int intExtra;
                    String[] strArr = AppBrandAuthorizeUI.Y;
                    AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84099d;
                    appBrandAuthorizeUI.getClass();
                    if (i17 == 4 && i18 == -1 && intent3 != null && intent3.hasExtra("key_result_state") && (intExtra = intent3.getIntExtra("key_result_state", (i19 = iA7))) != i19) {
                        appBrandAuthorizeUI.f84097z = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "onClickBluetoothPreference, change bluetooth state to:%s", Integer.valueOf(intExtra));
                        appBrandAuthorizeUI.g7(intExtra);
                        ArrayList arrayList3 = new ArrayList(2);
                        arrayList3.add("scope.bluetooth");
                        arrayList3.add("scope.bluetoothBackground");
                        appBrandAuthorizeUI.c7(arrayList3, new n0(appBrandAuthorizeUI, intExtra, i19));
                    }
                }
            });
            Intent intent3 = new Intent(this, (Class<?>) AppBrandAuthorizeDetailUI.class);
            intent3.putExtra("key_title", this.H.f415024e);
            intent3.putExtra("key_desc", this.H.f415027h);
            intent3.putExtra("key_state", iA7);
            intent3.putExtra("key_three_state", this.f84078J);
            intent3.putExtra("key_override_authorize_usage_desc", this.H.f415027h);
            intent3.putExtra("key_override_authorize_both_desc", getString(R.string.jl));
            intent3.putExtra("key_override_authorize_option_order", new int[]{1, 2, 0});
            oq4.l.n(this, "appbrand", ".ui.AppBrandAuthorizeDetailUI", intent3, 4);
            return false;
        }
        if (str.equalsIgnoreCase("scope.userInfo")) {
            if (this.f84093v == null) {
                return true;
            }
            Intent intent4 = new Intent(this, (Class<?>) AppBrandUserInfoAuthorizeUI.class);
            intent4.putExtra("key_app_id", this.f84081g);
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str7 = this.f84083i;
            ((o53.a) u0Var).getClass();
            intent4.putExtra("key_nickname", nt0.x1.c(str7));
            intent4.putExtra("key_user_info", this.P);
            intent4.putExtra("key_is_state_open", this.f84093v.f415025f == 1);
            startActivityForResult(intent4, 2);
            return true;
        }
        if ("scope.userProfileChange".equals(str)) {
            if (this.f84094w == null) {
                return true;
            }
            Intent intent5 = new Intent(this, (Class<?>) AppBrandUserProfileAuthorizeUI.class);
            intent5.putExtra("key_app_id", this.f84081g);
            p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str8 = this.f84083i;
            ((o53.a) u0Var2).getClass();
            intent5.putExtra("key_nickname", nt0.x1.c(str8));
            intent5.putExtra("key_user_info", this.Q);
            intent5.putExtra("key_is_state_open", this.f84094w.f415025f == 1);
            startActivityForResult(intent5, 3);
            return true;
        }
        if ("preference_key_subscribe_msg".equals(str)) {
            Intent intent6 = new Intent();
            intent6.setClassName(this, "com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI");
            intent6.putExtra("key_biz_username", this.f84083i);
            ((p50.h) ((q50.e) bv4.n0.c(q50.e.class))).getClass();
            intent6.putExtra("key_biz_presenter_class", qw0.i.class.getName());
            p53.u0 u0Var3 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str9 = this.f84083i;
            ((o53.a) u0Var3).getClass();
            intent6.putExtra("key_biz_nickname", nt0.x1.c(str9));
            intent6.putExtra("key_enter_scene", 1);
            intent6.putExtra("key_biz_data", this.N);
            startActivityForResult(intent6, 100);
            return true;
        }
        if ("preference_key_notify_msg".equals(str)) {
            String str10 = this.f84081g;
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
            LinkedList linkedList = new LinkedList();
            g27 g27Var = new g27();
            g27Var.f399580d = str10;
            g27Var.f399581e = !checkBoxPreference.V() ? 1 : 0;
            linkedList.add(g27Var);
            pq5 pq5Var = new pq5();
            pq5Var.f407575d = linkedList;
            pq5Var.f407576e = 2;
            com.tencent.mm.sdk.platformtools.x3.h(new n(this));
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66575b = new qq5();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/setwxamsgconfig";
            lVar.f66577d = 3872;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            lVar.f66574a = pq5Var;
            com.tencent.mm.modelbase.c3.e(lVar.a(), new q(this, checkBoxPreference, linkedList, str10), true, this);
            return true;
        }
        if ("preference_key_user_info".equals(str)) {
            String str11 = this.f84081g;
            int i17 = AppBrandUserInfoRevokePage.f84715g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUserInfoRevokePage", "start, appId: " + str11, null);
            if (str11 == null) {
                return true;
            }
            kotlinx.coroutines.l.d(androidx.lifecycle.z.a(this), null, null, new tc1.b(str11, null), 3, null);
            Intent intent7 = new Intent(this, (Class<?>) AppBrandPrivacyPageContainerUI.class);
            rc1.c.c(intent7, AppBrandUserInfoRevokePage.class);
            intent7.putExtra("appId", str11);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent7);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/revoke/AppBrandUserInfoRevokePage$Companion", "start", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ui/privacy/revoke/AppBrandUserInfoRevokePage$Companion", "start", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("preference_key_privacy_use_record".equals(str)) {
            String str12 = this.f84083i;
            int i18 = AppBrandPrivacyUseRecordPage.f84719e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrivacyUseRecordPage", "start, username: " + str12, null);
            if (str12 == null) {
                return true;
            }
            Intent intent8 = new Intent(this, (Class<?>) AppBrandPrivacyPageContainerUI.class);
            rc1.c.c(intent8, AppBrandPrivacyUseRecordPage.class);
            intent8.putExtra(gl.d4.COL_USERNAME, str12);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent8);
            Collections.reverse(arrayList4);
            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/AppBrandPrivacyUseRecordPage$Companion", "start", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList4.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/AppBrandPrivacyUseRecordPage$Companion", "start", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/Class;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("preference_key_voip_device_list".equals(str)) {
            Intent intent9 = new Intent(this, (Class<?>) AppBrandVoIPDeviceListAuthorizeUI.class);
            intent9.putExtra("key_title", preference.z());
            intent9.putExtra("appid", this.f84081g);
            oq4.l.j(this, "appbrand", ".ui.AppBrandVoIPDeviceListAuthorizeUI", intent9, null);
            return true;
        }
        if ("scope.devicePanel".equals(str)) {
            com.tencent.mm.plugin.appbrand.service.b5 b5Var2 = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
            if (b5Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "onPreferenceTreeClick, appLauncher is null", null);
                return true;
            }
            j11.w0 w0Var2 = new j11.w0();
            w0Var2.f275952b = "wxb6d22f922f37b35a";
            w0Var2.f275956d = 0;
            w0Var2.f275960f = String.format(Locale.US, "/packages/settings/pages/device/device.html?appid=%s", this.f84081g);
            w0Var2.f275967k = 1247;
            ((com.tencent.mm.plugin.appbrand.launching.oc) b5Var2).Ia(this, w0Var2);
            return true;
        }
        for (wq4.ya yaVar2 : this.f84079e) {
            String str13 = yaVar2.f415023d;
            if (str13 == null) {
                str13 = "";
            }
            if (str.equals(str13)) {
                this.f84097z = true;
                if (((CheckBoxPreference) preference).V()) {
                    yaVar2.f415025f = 1;
                    ArrayList arrayList5 = new ArrayList(1);
                    arrayList5.add(str);
                    c7(arrayList5, new s0(this, preference, rVar, yaVar2));
                } else if (this.A) {
                    this.A = false;
                    mc1.b.f303835a.a(this, new u0(this, yaVar2, str, preference, rVar), new v0(this, yaVar2, preference, rVar), new w0(this, yaVar2, preference, rVar), this.f84081g);
                } else {
                    yaVar2.f415025f = 2;
                    ArrayList arrayList6 = new ArrayList(1);
                    arrayList6.add(str);
                    c7(arrayList6, new x0(this, preference, rVar, yaVar2));
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.ui.base.preference.r rVar;
        com.tencent.mm.ui.base.preference.r rVar2;
        super.onResume();
        if (this.V) {
            this.V = false;
            return;
        }
        this.S = com.tencent.mm.plugin.appbrand.app.h9.Ka().G0(this.f84083i, this.f84082h);
        if (!e7() && (rVar2 = this.f84085n) != null && ((com.tencent.mm.ui.base.preference.h0) rVar2).h("preference_key_notify_msg") != null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f84085n).w("preference_key_notify_msg");
        } else if (e7() && (rVar = this.f84085n) != null && ((com.tencent.mm.ui.base.preference.h0) rVar).h("preference_key_notify_msg") == null) {
            Z6();
        }
    }

    /* loaded from: classes8.dex */
    public static final class AuthStateChangedByUserEvent implements Parcelable {
        public static final Parcelable.Creator<AuthStateChangedByUserEvent> CREATOR = new y0();

        /* renamed from: d */
        public boolean f84102d;

        /* renamed from: e */
        public boolean f84103e;

        /* renamed from: f */
        public boolean f84104f;

        /* renamed from: g */
        public boolean f84105g;

        public AuthStateChangedByUserEvent() {
            this.f84102d = false;
            this.f84103e = false;
            this.f84104f = false;
            this.f84105g = false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeByte(this.f84102d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f84103e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f84104f ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f84105g ? (byte) 1 : (byte) 0);
        }

        public AuthStateChangedByUserEvent(Parcel parcel) {
            this.f84102d = parcel.readByte() != 0;
            this.f84103e = parcel.readByte() != 0;
            this.f84104f = parcel.readByte() != 0;
            this.f84105g = parcel.readByte() != 0;
        }
    }
}
