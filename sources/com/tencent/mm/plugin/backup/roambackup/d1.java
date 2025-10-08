package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f87160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f87161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f87162f;

    public d1(String str, o1 o1Var, String str2) {
        this.f87160d = str;
        this.f87161e = o1Var;
        this.f87162f = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = this.f87160d;
            switch (str.hashCode()) {
                case -1371794205:
                    if (!str.equals("roamLiteStartRestore")) {
                        break;
                    } else {
                        m2.j(this.f87161e.f87245d, "roamLiteStartRestore notify from pc", null);
                        long jOptLong = new JSONObject(this.f87162f).optLong("packageId", -1L);
                        if (!this.f87161e.ya()) {
                            o1.aa(this.f87161e, jOptLong, false);
                            break;
                        } else {
                            Map mapK = ph5.c1.k(new oh5.l("packageId", Long.valueOf(jOptLong)));
                            o1 o1Var = this.f87161e;
                            Context context = a3.f181960a;
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            o1Var.Fa(context, mapK, tt.a0.f366866h);
                            break;
                        }
                    }
                case -1337781043:
                    if (!str.equals("roamLiteStartBackup")) {
                        break;
                    } else {
                        m2.j(this.f87161e.f87245d, "roamLiteStartBackup notify from pc", null);
                        long jOptLong2 = new JSONObject(this.f87162f).optLong("packageId", -1L);
                        if (!this.f87161e.ya()) {
                            o1.aa(this.f87161e, jOptLong2, true);
                            break;
                        } else {
                            Map mapK2 = ph5.c1.k(new oh5.l("packageId", Long.valueOf(jOptLong2)), new oh5.l("start", 1));
                            o1 o1Var2 = this.f87161e;
                            Context context2 = a3.f181960a;
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            o1Var2.Fa(context2, mapK2, tt.a0.f366865g);
                            break;
                        }
                    }
                case -1010292387:
                    if (!str.equals("roamLiteNewPackage")) {
                        break;
                    } else {
                        JSONObject jSONObject = new JSONObject(this.f87162f);
                        String strOptString = jSONObject.optString("deviceId");
                        String strOptString2 = jSONObject.optString("deviceName");
                        int iOptInt = jSONObject.optInt("deviceType", ih1.g.f270035g.h());
                        String strOptString3 = jSONObject.optString("sessionId", "");
                        if (!this.f87161e.ya()) {
                            c1 c1Var = new c1(this.f87161e, strOptString3);
                            kotlin.jvm.internal.o.d(strOptString);
                            if (!(strOptString.length() == 0)) {
                                kotlin.jvm.internal.o.d(strOptString2);
                                if (!(strOptString2.length() == 0)) {
                                    ih1.g gVarA = ih1.g.f270032d.a(iOptInt);
                                    if (gVarA != ih1.g.f270037i) {
                                        Intent intent = new Intent(a3.f181960a, (Class<?>) CreateRoamLitePkgUI.class);
                                        intent.addFlags(268435456);
                                        String string = new JSONObject().put("deviceId", strOptString).put("deviceType", gVarA.h()).put("deviceNickname", strOptString2).put("deviceRemark", "").put("devicePath", "").put("deviceUUID", "").put("uriPath", "").toString();
                                        kotlin.jvm.internal.o.f(string, "toString(...)");
                                        intent.putExtra("deviceInfo", string);
                                        intent.putExtra("sessionId", strOptString3);
                                        Context context3 = a3.f181960a;
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(intent);
                                        Collections.reverse(arrayList);
                                        ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService$handleStatusNotify$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                        context3.startActivity((Intent) arrayList.get(0));
                                        ie0.a.f(context3, "com/tencent/mm/plugin/backup/roambackup/RoamBackupFeatureService$handleStatusNotify$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                        break;
                                    } else {
                                        m2.s(this.f87161e.f87245d, "Unsupported deviceType=" + iOptInt, null);
                                        c1Var.invoke();
                                        break;
                                    }
                                }
                            }
                            m2.s(this.f87161e.f87245d, "Fail to get device info from args=" + this.f87162f, null);
                            c1Var.invoke();
                            break;
                        } else {
                            Map mapK3 = ph5.c1.k(new oh5.l("deviceName", strOptString2), new oh5.l("deviceType", Integer.valueOf(iOptInt)), new oh5.l("deviceId", strOptString), new oh5.l("sessionId", strOptString3));
                            o1 o1Var3 = this.f87161e;
                            Context context4 = a3.f181960a;
                            kotlin.jvm.internal.o.f(context4, "getContext(...)");
                            o1Var3.Fa(context4, mapK3, tt.a0.f366864f);
                            break;
                        }
                    }
                case 641948856:
                    if (str.equals("PCNetworkResult") && this.f87161e.ya()) {
                        m2.j(this.f87161e.f87245d, "receive PCNetworkResult: " + this.f87162f, null);
                        JSONObject jSONObject2 = new JSONObject(this.f87162f);
                        o1 o1Var4 = this.f87161e;
                        String strOptString4 = jSONObject2.optString("wifiName");
                        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                        o1Var4.f87250i = strOptString4;
                        break;
                    }
                    break;
                case 1274520009:
                    if (str.equals("autoBindResult") && this.f87161e.ya()) {
                        JSONObject jSONObject3 = new JSONObject(this.f87162f);
                        oh5.l lVar = (oh5.l) this.f87161e.f87246e.remove(jSONObject3.optString("bindId", ""));
                        if (lVar != null) {
                            ue.e.e(new y0(lVar, jSONObject3));
                            break;
                        }
                    }
                    break;
                case 2029468804:
                    if (!str.equals("roamLiteStopAllBackupRestore")) {
                        break;
                    } else {
                        m2.j(this.f87161e.f87245d, "roamLiteStopAllBackupRestore notify from pc", null);
                        if (!this.f87161e.ya()) {
                            WeakReference weakReference = CreateRoamLitePkgUI.f87270t;
                            WeakReference weakReference2 = CreateRoamLitePkgUI.f87270t;
                            CreateRoamLitePkgUI createRoamLitePkgUI = weakReference2 != null ? (CreateRoamLitePkgUI) weakReference2.get() : null;
                            if (createRoamLitePkgUI != null) {
                                createRoamLitePkgUI.finish();
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int iB = jh1.i1.f279987a.b(new b1(arrayList2));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((jh1.f0) it.next()).stop();
                            }
                            m2.j(this.f87161e.f87245d, "[handleStatusNotify] enterRunningCount=" + iB, null);
                            if (iB == 0) {
                                WeakReference weakReference3 = RoamLiteTaskDetailUI.f87286p;
                                RoamLiteTaskDetailUI roamLiteTaskDetailUI = weakReference3 != null ? (RoamLiteTaskDetailUI) weakReference3.get() : null;
                                if (roamLiteTaskDetailUI != null) {
                                    roamLiteTaskDetailUI.finish();
                                    break;
                                }
                            }
                        } else {
                            ((rd5.t0) rd5.t0.f344539d).B(a1.f87144d);
                            break;
                        }
                    }
                    break;
            }
        } catch (JSONException e16) {
            m2.n(this.f87161e.f87245d, e16, "Fail to parse JsonObj from args=" + this.f87162f + '.', new Object[0]);
        }
    }
}
