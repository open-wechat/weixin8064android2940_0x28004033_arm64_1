package com.tencent.mm.plugin.lite.nfc.hce;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.nfc.cardemulation.HostApduService;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.j;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.m;
import com.tencent.mm.plugin.lite.LiteAppLibPack;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppIsolateTaskUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ic.c;
import ic.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n03.b;
import n03.e;
import n03.f;
import n03.g;
import n03.h;
import n03.k;
import n03.n;
import n03.t;
import n03.u;
import n03.v;
import oh5.l;
import oh5.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import ph5.c1;
import ph5.d0;
import ph5.n0;
import ph5.p1;
import rg0.j1;
import wk5.i0;
import wk5.q0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001eB\u0007\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007J\u0012\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007J\u0012\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007J\u0012\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007J\u0012\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0007R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/lite/nfc/hce/LiteAppNFCModule;", "Lic/c;", "Lic/d;", "callback", "", "checkHceRegister", "", "output", "Lorg/json/JSONObject;", "jsonObject", "Loh5/f0;", "readByteArrayFromJsonObject", "option", "registerHCE", "unregisterHCE", "getHCERegistration", j.NAME, "getSystemInfo", m.NAME, "requestPermission", "onStoreReady", "setTaskLabel", "loadElf", "Ln03/g;", "registManager", "Ln03/g;", "<init>", "()V", "Companion", "n03/h", "n03/i", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class LiteAppNFCModule extends c {
    public static final h Companion = new h(null);
    private static final String TAG = "LiteAppNFCModule";
    private g registManager;

    private final boolean checkHceRegister(d callback) {
        e eVar;
        String str;
        String strOptString;
        g gVar = this.registManager;
        o.d(gVar);
        try {
            eVar = g.f307927g;
            str = gVar.f307931b;
            strOptString = gVar.f307930a.optString("storeAppId");
            o.f(strOptString, "optString(...)");
        } catch (JSONException unused) {
        }
        boolean z16 = eVar.c(eVar.b(str, strOptString), "{}").length() > 0;
        if (z16) {
            callback.a(b.c(15004, null, 2, null), false, false);
            return false;
        }
        g gVar2 = this.registManager;
        o.d(gVar2);
        ArrayList arrayList = (ArrayList) gVar2.f307933d;
        arrayList.addAll(g.f307927g.a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (i0.x(((f) next).f307925h, gVar2.f307931b, false, 2, null)) {
                arrayList2.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            f fVar = (f) it5.next();
            List list = fVar.f307918a;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList(d0.q(list, 10));
                Iterator it6 = ((ArrayList) list).iterator();
                while (it6.hasNext()) {
                    arrayList3.add(new l(((String) it6.next()) + '_' + fVar.f307919b, fVar.f307923f));
                }
                c1.m(linkedHashMap, arrayList3);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it7 = ((ArrayList) gVar2.b()).iterator();
        while (it7.hasNext()) {
            String str2 = (String) it7.next();
            String str3 = str2 + '_' + gVar2.f307932c;
            if (linkedHashMap.containsKey(str3)) {
                Object obj = linkedHashMap.get(str3);
                o.d(obj);
                linkedHashMap2.put(str2, obj);
            }
        }
        if (!(!linkedHashMap2.isEmpty())) {
            return true;
        }
        List[] listArr = new List[1];
        ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            arrayList4.add(((String) entry.getKey()) + " -> " + ((String) entry.getValue()));
        }
        listArr[0] = arrayList4;
        callback.a(b.b(15007, "aid conflict with other liteapp: " + p1.c(listArr)), false, false);
        return false;
    }

    public static /* synthetic */ void getHCEState$default(LiteAppNFCModule liteAppNFCModule, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        liteAppNFCModule.getHCEState(jSONObject);
    }

    public static /* synthetic */ void getSystemInfo$default(LiteAppNFCModule liteAppNFCModule, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        liteAppNFCModule.getSystemInfo(jSONObject);
    }

    private final void readByteArrayFromJsonObject(byte[] bArr, JSONObject jSONObject) {
        int length = jSONObject.length();
        for (int i16 = 0; i16 < length; i16++) {
            int iOptInt = jSONObject.optInt(String.valueOf(i16), -1);
            if (!(iOptInt >= 0 && iOptInt <= 255)) {
                throw new IllegalArgumentException(("Invalid byte value at index " + i16).toString());
            }
            bArr[i16] = (byte) iOptInt;
        }
    }

    public static /* synthetic */ void requestPermission$default(LiteAppNFCModule liteAppNFCModule, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        liteAppNFCModule.requestPermission(jSONObject);
    }

    public static /* synthetic */ void unregisterHCE$default(LiteAppNFCModule liteAppNFCModule, JSONObject jSONObject, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        liteAppNFCModule.unregisterHCE(jSONObject);
    }

    @ic.b(uiThread = true)
    public final void getHCERegistration(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "getHCERegistration, data=" + option, null);
        try {
            String strOptString = option.optString("storeAppId");
            if (o.b(strOptString, "")) {
                getCallback().a(b.b(15003, "params storeAppId is required"), true, false);
                return;
            }
            String strJ = j1.b().j();
            e eVar = g.f307927g;
            o.d(strJ);
            o.d(strOptString);
            f fVarD = eVar.d(strJ, strOptString);
            List list = fVarD.f307918a;
            boolean zIsEmpty = ((ArrayList) list).isEmpty();
            JSONObject jSONObject = fVarD.f307926i;
            if (zIsEmpty) {
                getCallback().a(jSONObject, false, false);
                return;
            }
            t tVarA = t.f307946r.a();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aidList", new JSONArray((Collection) list));
            tVarA.g(jSONObject2);
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "getHCERegistration error: " + e16, null);
            getCallback().a(b.b(12000, "getHCERegistration error " + e16.getMessage()), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getHCEState(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "LiteAppNFCModule.getHCEState, data=" + option, null);
        try {
            t tVarA = t.f307946r.a();
            d callback = getCallback();
            o.f(callback, "getCallback(...)");
            z51.b bVar = tVarA.f307960m;
            Context contextE = tVarA.e();
            o.d(contextE);
            ((z51.c) bVar).a(contextE, option, new n03.o(callback));
        } catch (Exception e16) {
            m2.e(TAG, "checkHCESupport error, error=" + e16, null);
            getCallback().a(b.b(12000, "checkHCESupport error, error= " + e16.getMessage()), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getSystemInfo(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "LiteAppNFCModule.getSystemInfo, data=" + option, null);
        try {
            t tVarA = t.f307946r.a();
            d callback = getCallback();
            o.f(callback, "getCallback(...)");
            z51.b bVar = tVarA.f307960m;
            Context contextE = tVarA.e();
            o.d(contextE);
            ((z51.c) bVar).a(contextE, option, new n(callback));
        } catch (Exception e16) {
            m2.e(TAG, "getSystemInfo error, error=" + e16, null);
            getCallback().a(b.b(12000, "getSystemInfo error, error=" + e16.getMessage()), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void loadElf(JSONObject option) throws JSONException {
        String string;
        o.g(option, "option");
        try {
            option.toString();
            Iterator it = c0.d("vmp", "input", "iv", "returnHex", "deviceId", "size").iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (option.optString(str, "").equals("")) {
                    m2.e(TAG, "The parameter {" + str + "} is required", null);
                    getCallback().a(b.c(15003, null, 2, null), false, false);
                    return;
                }
            }
            JSONObject jSONObject = option.getJSONObject("vmp");
            JSONObject jSONObject2 = option.getJSONObject("input");
            JSONObject jSONObject3 = option.getJSONObject("iv");
            boolean zOptBoolean = option.optBoolean("returnHex", false);
            int iOptInt = option.optInt("size", 0);
            String strOptString = option.optString("deviceId", "");
            int length = jSONObject.length();
            byte[] bArr = new byte[length];
            readByteArrayFromJsonObject(bArr, jSONObject);
            byte[] bArr2 = new byte[jSONObject2.length()];
            readByteArrayFromJsonObject(bArr2, jSONObject2);
            byte[] bArr3 = new byte[jSONObject3.length()];
            readByteArrayFromJsonObject(bArr3, jSONObject3);
            o.d(strOptString);
            x xVarD = q0.d(strOptString, 16);
            if (xVarD == null) {
                getCallback().a(b.b(-1, "invalid parameter [deviceId], needs max length of hexString"), false, false);
                return;
            }
            byte[] bArr4 = new byte[2048];
            new LiteAppLibPack().randomBuffer(bArr, length, bArr2, bArr4, jSONObject2.length(), bArr3, xVarD.f319926d);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, 0, iOptInt);
            if (zOptBoolean) {
                o.d(bArrCopyOfRange);
                string = wk5.f.d(bArrCopyOfRange, null, 1, null);
            } else {
                StringBuilder sb6 = new StringBuilder();
                o.d(bArrCopyOfRange);
                for (byte b16 : bArrCopyOfRange) {
                    sb6.append((char) b16);
                }
                string = sb6.toString();
                o.f(string, "toString(...)");
            }
            d callback = getCallback();
            JSONObject jSONObjectD = b.d(null, null, 3, null);
            jSONObjectD.put("output", string);
            callback.a(jSONObjectD, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "loadElf error: ", e16);
            getCallback().a(b.b(-1, "loadElf failed"), false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void onStoreReady(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "onStoreReady, data=" + option, null);
        try {
            t.f307946r.a().f(option);
            getCallback().a(b.d(null, null, 3, null), true, false);
        } catch (Exception e16) {
            m2.e(TAG, "onStoreReady error, error=" + e16, null);
            getCallback().a(b.b(12000, "onStoreReady error, error=" + e16.getMessage()), true, true);
        }
    }

    @ic.b(uiThread = true)
    public final void registerHCE(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "LiteAppNFCModule.registerHCE, data=" + option, null);
        Iterator it = c0.d("aidList", "storeAppId", "storeActionName", "wallet").iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (option.optString(str, "").equals("")) {
                m2.e(TAG, "startHCE required the parameter {" + str + '}', null);
                getCallback().a(b.c(15003, null, 2, null), true, false);
                return;
            }
        }
        u uVar = v.f307965e;
        String strOptString = option.optString("wallet");
        o.f(strOptString, "optString(...)");
        v vVarA = uVar.a(strOptString);
        if (vVarA == null) {
            getCallback().a(b.c(15008, null, 2, null), false, false);
            return;
        }
        try {
            m2.j(TAG, "start register", null);
            if (!j1.a()) {
                getCallback().a(b.c(15006, null, 2, null), false, false);
            }
            String strJ = j1.b().j();
            o.d(strJ);
            this.registManager = new g(option, strJ, vVarA);
            d callback = getCallback();
            o.f(callback, "getCallback(...)");
            if (checkHceRegister(callback)) {
                JSONObject jSONObject = new JSONObject();
                Iterator<String> itKeys = option.keys();
                o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = option.opt(next);
                    boolean z16 = objOpt instanceof JSONObject;
                    ys4.c cVar = ys4.c.f439223a;
                    if (z16) {
                        objOpt = cVar.c((JSONObject) objOpt);
                    } else if (objOpt instanceof JSONArray) {
                        objOpt = cVar.b((JSONArray) objOpt);
                    }
                    jSONObject.put(next, objOpt);
                }
                g gVar = this.registManager;
                o.d(gVar);
                jSONObject.put("aidList", gVar.a());
                t.f307946r.a().h(jSONObject, true, new n03.j(this));
            }
        } catch (Exception e16) {
            m2.e(TAG, "registerHCE error: " + e16, null);
            getCallback().a(b.c(12000, null, 2, null), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void requestPermission(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "requestPermission, data=" + option, null);
        try {
            t tVarA = t.f307946r.a();
            d callback = getCallback();
            o.f(callback, "getCallback(...)");
            tVarA.i(option, callback);
        } catch (Exception e16) {
            m2.e(TAG, "requestPermission error, error=" + e16, null);
            getCallback().a(b.b(12000, "requestPermission error, error=" + e16.getMessage()), true, true);
        }
    }

    @ic.b(uiThread = true)
    public final void sendHCEMessage(JSONObject option) throws JSONException {
        HostApduService hostApduService;
        o.g(option, "option");
        try {
            JSONObject jSONObject = option.getJSONObject(StateEvent.Name.MESSAGE);
            int length = jSONObject.length();
            byte[] bArr = new byte[length];
            for (int i16 = 0; i16 < length; i16++) {
                int iOptInt = jSONObject.optInt(String.valueOf(i16), -1);
                if (!(iOptInt >= 0 && iOptInt <= 255)) {
                    throw new IllegalArgumentException(("Invalid byte value at index " + i16).toString());
                }
                bArr[i16] = (byte) iOptInt;
            }
            if (a61.f.f1387d == null) {
                a61.f.f1387d = new a61.f();
            }
            a61.f fVar = a61.f.f1387d;
            if (fVar != null && (hostApduService = fVar.f1388b) != null) {
                hostApduService.sendResponseApdu(bArr);
            }
            getCallback().a(new JSONObject(), true, false);
        } catch (JSONException e16) {
            m2.e(TAG, "send resp error=" + e16, null);
            getCallback().a(b.b(12000, "send resp error=" + e16.getMessage()), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void setTaskLabel(JSONObject option) {
        o.g(option, "option");
        try {
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
            if (activity == null) {
                m2.e(TAG, "getTopActivity failed", null);
                getCallback().a(b.b(-1, "no available activity"), false, false);
                return;
            }
            if (activity instanceof WxaLiteAppIsolateTaskUI) {
                String strOptString = option.optString("taskLabel", "");
                if (!strOptString.equals("")) {
                    ((WxaLiteAppIsolateTaskUI) activity).setTaskDescription(new ActivityManager.TaskDescription(strOptString));
                    m2.j(TAG, "finish setTaskDescription", null);
                }
            }
            getCallback().a(b.d(null, null, 3, null), false, false);
        } catch (Exception e16) {
            m2.e(TAG, "setTaskLabel error", e16);
            getCallback().a(b.c(-1, null, 2, null), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void unregisterHCE(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "unregisterHCE, data=" + option, null);
        try {
            Iterator it = c0.d("aidList", "appId", "wallet").iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (o.b(option.optString(str, ""), "")) {
                    m2.e(TAG, "unregisterHCE required the parameter {" + str + '}', null);
                    getCallback().a(b.c(15003, null, 2, null), true, false);
                    return;
                }
            }
            u uVar = v.f307965e;
            String strOptString = option.optString("wallet");
            o.f(strOptString, "optString(...)");
            v vVarA = uVar.a(strOptString);
            if (vVarA == null) {
                getCallback().a(b.c(15008, null, 2, null), false, false);
                return;
            }
            String strJ = j1.b().j();
            String strOptString2 = option.optString("appId");
            e eVar = g.f307927g;
            o.d(strJ);
            o.d(strOptString2);
            if (!eVar.e(strJ, strOptString2, vVarA)) {
                m2.e(TAG, "the user has no registeration with current appId", null);
                getCallback().a(b.c(15005, null, 2, null), false, false);
                return;
            }
            f fVarD = eVar.d(strJ, strOptString2);
            String strB = eVar.b(strJ, strOptString2);
            List listA = eVar.a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (!o.b(((f) obj).f307925h, strB)) {
                    arrayList.add(obj);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                linkedHashSet.addAll(((f) it5.next()).f307918a);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("unregisterAids, currentAids=");
            List list = fVarD.f307918a;
            sb6.append(list);
            sb6.append(", allRestAid=");
            sb6.append(linkedHashSet);
            m2.j(TAG, sb6.toString(), null);
            Set setU0 = n0.U0(list);
            setU0.removeAll(linkedHashSet);
            m2.j(TAG, "allRestAid=" + linkedHashSet + ", removeAidSet=" + setU0, null);
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = option.keys();
            o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = option.opt(next);
                boolean z16 = objOpt instanceof JSONObject;
                ys4.c cVar = ys4.c.f439223a;
                if (z16) {
                    objOpt = cVar.c((JSONObject) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    objOpt = cVar.b((JSONArray) objOpt);
                }
                jSONObject.put(next, objOpt);
            }
            jSONObject.put("aidList", new JSONArray((Collection) linkedHashSet));
            jSONObject.put("removeAidList", new JSONArray((Collection) setU0));
            try {
                t.f307946r.a().j(jSONObject, new k(strJ, strOptString2, this));
            } catch (Exception e16) {
                e = e16;
                m2.e(TAG, "unregisterHCE error: " + e, null);
                getCallback().a(b.c(12000, null, 2, null), true, false);
            }
        } catch (Exception e17) {
            e = e17;
        }
    }
}
