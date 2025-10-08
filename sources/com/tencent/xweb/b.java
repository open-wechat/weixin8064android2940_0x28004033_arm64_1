package com.tencent.xweb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.xwebsdk.BuildConfig;
import gg5.w3;
import gg5.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: b */
    public static String f204200b = "";

    /* renamed from: c */
    public static b f204201c;

    /* renamed from: a */
    public Map f204202a = new HashMap();

    public static synchronized b m() {
        if (f204201c == null) {
            b bVar = new b();
            f204201c = bVar;
            bVar.q();
        }
        return f204201c;
    }

    public boolean a(gg5.i iVar, Map map, String[] strArr) {
        String str = iVar.f246946b;
        String str2 = iVar.f246947c;
        if (str.equals("executeCommand")) {
            String[] strArrS = s(iVar.f246947c);
            if (strArrS == null || strArrS.length < 2) {
                return false;
            }
            str = strArrS[0];
            str2 = strArrS[1];
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map mapK = k(str, map);
        if (mapK == null || mapK.isEmpty()) {
            mapK = new HashMap();
            map.put(str, mapK);
        }
        boolean z16 = false;
        for (String str3 : strArr) {
            String strTrim = str3.trim();
            if (strTrim != null && !strTrim.isEmpty() && !mapK.containsKey(strTrim)) {
                mapK.put(strTrim, str2);
                z16 = true;
            }
        }
        return z16;
    }

    public synchronized void b(gg5.i[] iVarArr, String str, boolean z16) {
        String str2;
        if (str == null) {
            w3.f(n(), "applyCommandInternal, invalid configVersion");
            return;
        }
        w3.f(n(), "applyCommandInternal, configVersion:" + str + ", isRecheck:" + z16);
        e();
        HashMap map = new HashMap();
        if (iVarArr != null && iVarArr.length != 0) {
            for (int i16 = 0; i16 < iVarArr.length; i16++) {
                gg5.i iVar = iVarArr[i16];
                if (iVar != null && (!z16 || !"revertToVersion".equals(iVar.f246946b))) {
                    w3.f(n(), ">>> applyCommand, command[" + i16 + "]:" + iVarArr[i16]);
                    if (!iVarArr[i16].f246945a.a(false, false, "CommandCfg")) {
                        w3.g(n(), "<<< applyCommand, command[" + i16 + "] not match");
                    } else if (gg5.g.a(iVarArr[i16]).f204193a) {
                        w3.f(n(), "<<< applyCommand, command[" + i16 + "] handled");
                    } else {
                        gg5.i iVar2 = iVarArr[i16];
                        if (iVar2.f246947c != null && (str2 = iVar2.f246948d) != null && !str2.isEmpty()) {
                            boolean zA = a(iVarArr[i16], map, iVarArr[i16].f246948d.split(","));
                            w3.g(n(), "<<< applyCommand, apply command[" + i16 + "]:" + zA);
                        }
                    }
                }
            }
            t(str, map);
            return;
        }
        w3.g(n(), "applyCommandInternal, empty new command configs");
        t(str, map);
    }

    public synchronized void c(Map map, SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && all.size() != 0) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                if (!"cStrTAGConfigVer".equalsIgnoreCase(str) && !"cStrTAGConfigSdkVer".equalsIgnoreCase(str) && !"cStrSpKeyConfigsReady".equalsIgnoreCase(str) && !map.containsKey(str)) {
                    editorEdit.remove(str);
                }
            }
            editorEdit.commit();
            w3.f(n(), "clearOldCommandConfigs, remained section B size:" + sharedPreferences.getAll().size());
        }
    }

    public synchronized String d() {
        StringBuilder sb6;
        sb6 = new StringBuilder(512);
        Set<String> setKeySet = this.f204202a.keySet();
        sb6.append(" config version = " + f204200b + "\n");
        sb6.append(" config sdk version = 0\n");
        if (setKeySet == null) {
            return sb6.toString();
        }
        for (String str : setKeySet) {
            if (!TextUtils.isEmpty(str)) {
                synchronized (this) {
                }
            }
        }
        return sb6.toString();
        String strU = u(k(str, this.f204202a));
        if (strU == null) {
            strU = "";
        }
        sb6.append(" [" + str + "] = ");
        sb6.append(strU);
        sb6.append("\n");
    }

    public synchronized void e() {
        if (!r(p())) {
            w3.f(n(), "forkSectionBToSectionAIfNeed, section B not ready, ignore");
            return;
        }
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putString("cStrSpKeyConfigsReady", "false");
        editorEdit.commit();
        SharedPreferences sharedPreferencesP = p();
        Map<String, ?> all = sharedPreferencesP.getAll();
        if (all == null || all.size() == 0) {
            w3.f(n(), "forkSectionBToSectionAIfNeed, empty command configs");
        } else {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                String string = sharedPreferencesP.getString(key, "");
                if (key != null && !key.equalsIgnoreCase("cStrSpKeyConfigsReady")) {
                    editorEdit.putString(key, String.valueOf(string));
                }
            }
        }
        editorEdit.putString("cStrSpKeyConfigsReady", "true");
        editorEdit.commit();
        w3.f(n(), "forkSectionBToSectionAIfNeed, forked section A size:" + o().getAll().size());
    }

    public synchronized String f(String str) {
        String moduleName;
        moduleName = WebView.getModuleName();
        if (TextUtils.isEmpty(moduleName)) {
            moduleName = "tools";
        }
        return g(str, moduleName);
    }

    public synchronized String g(String str, String str2) {
        return j(str, str2);
    }

    public synchronized boolean h(String str, String str2, boolean z16) {
        String strJ = j(str, str2);
        if (TextUtils.isEmpty(strJ)) {
            return z16;
        }
        if ("true".equalsIgnoreCase(strJ)) {
            return true;
        }
        if ("false".equalsIgnoreCase(strJ)) {
            return false;
        }
        return z16;
    }

    public synchronized int i(String str, String str2, int i16) {
        String strJ = j(str, str2);
        if (TextUtils.isEmpty(strJ)) {
            return i16;
        }
        gg5.a0 a0VarE = gg5.b0.e(strJ);
        if (!a0VarE.f246893a) {
            return i16;
        }
        return a0VarE.b();
    }

    public synchronized String j(String str, String str2) {
        Map mapK;
        synchronized (this) {
            mapK = k(str, this.f204202a);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = WebView.getModuleName();
            if (TextUtils.isEmpty(str2)) {
                str2 = "tools";
            }
        }
        if (mapK != null && str2 != null) {
            String str3 = (String) mapK.get(str2);
            if (TextUtils.isEmpty(str3) || !str3.contains("[") || !str3.contains("]")) {
                return str3;
            }
            return gg5.q0.a(str3);
        }
        return "";
    }

    public synchronized Map k(String str, Map map) {
        if (str != null) {
            if (!str.isEmpty()) {
                Object obj = map.get(str);
                if (obj instanceof HashMap) {
                    return (Map) obj;
                }
                return new HashMap();
            }
        }
        return new HashMap();
    }

    public c1 l(String str) {
        String strG = g("setfullscreenvideo", str);
        c1 c1Var = c1.HOOK_EVALUTE_JS;
        if (strG == null || strG.isEmpty()) {
            return c1Var;
        }
        try {
            return c1.valueOf(strG);
        } catch (Throwable th6) {
            w3.d(n(), "convertFullscreenVideo error", th6);
            return c1Var;
        }
    }

    public String n() {
        return "CommandCfg";
    }

    public SharedPreferences o() {
        return x3.a("XWEB.CMDCFG", true);
    }

    public SharedPreferences p() {
        return x3.a("XWEB.CMDCFG.LATEST", true);
    }

    public synchronized void q() {
        String str;
        String str2;
        w3.f(n(), "initCommandConfigs start");
        this.f204202a.clear();
        SharedPreferences sharedPreferencesP = p();
        if (r(sharedPreferencesP)) {
            w3.f(n(), "initCommandConfigs, section B is ready");
            gg5.t0.e(1749L, 48L, 1L);
        } else {
            sharedPreferencesP = o();
            if (r(sharedPreferencesP)) {
                w3.f(n(), "initCommandConfigs, section A is ready");
                gg5.t0.e(1749L, 47L, 1L);
            } else {
                w3.g(n(), "initCommandConfigs, section A and B both not ready!!!");
                gg5.t0.e(1749L, 46L, 1L);
            }
        }
        f204200b = sharedPreferencesP.getString("cStrTAGConfigVer", "");
        Map<String, ?> all = sharedPreferencesP.getAll();
        if (all != null && all.size() != 0) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                String string = sharedPreferencesP.getString(key, "");
                if (key != null && string != null) {
                    HashMap map = new HashMap();
                    if (!string.isEmpty()) {
                        for (String str3 : string.split("~~~")) {
                            if (str3 != null && !str3.isEmpty()) {
                                String[] strArrSplit = str3.split("```");
                                if (strArrSplit.length == 2 && (str = strArrSplit[0]) != null && (str2 = strArrSplit[1]) != null) {
                                    map.put(str, str2);
                                }
                            }
                        }
                    }
                    if (map.size() == 0) {
                        this.f204202a.put(key, string);
                    } else {
                        this.f204202a.put(key, map);
                    }
                }
            }
            w3.f(n(), "initCommandConfigs end, config version:" + f204200b + ", config map size:" + this.f204202a.size());
            return;
        }
        w3.f(n(), "initCommandConfigs end, empty command configs");
    }

    public final boolean r(SharedPreferences sharedPreferences) {
        String string;
        return sharedPreferences != null && sharedPreferences.contains("cStrSpKeyConfigsReady") && (string = sharedPreferences.getString("cStrSpKeyConfigsReady", "")) != null && string.equalsIgnoreCase("true");
    }

    public String[] s(String str) {
        String[] strArr = new String[2];
        if (str == null || !str.contains(":")) {
            return null;
        }
        int iIndexOf = str.indexOf(58);
        strArr[0] = str.substring(0, iIndexOf);
        if (str.length() - 1 <= iIndexOf) {
            strArr[1] = "";
        } else {
            strArr[1] = str.substring(iIndexOf + 1);
        }
        return strArr;
    }

    public synchronized void t(String str, Map map) {
        Object value;
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putString("cStrSpKeyConfigsReady", "false");
        editorEdit.commit();
        c(map, p());
        editorEdit.putString("cStrTAGConfigVer", str);
        editorEdit.putString("cStrTAGConfigSdkVer", String.valueOf(BuildConfig.SDK_VERSION_CODE));
        if (map != null && map.isEmpty()) {
            w3.g(n(), "saveCommandConfigs, new command configs is empty");
        }
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && !((String) entry.getKey()).isEmpty() && (value = entry.getValue()) != null) {
                if (value instanceof Map) {
                    try {
                        Map map2 = (Map) value;
                        if (map2 != null) {
                            editorEdit.putString((String) entry.getKey(), u(map2));
                        }
                    } catch (Throwable unused) {
                        editorEdit.putString((String) entry.getKey(), value.toString());
                        w3.f(n(), "saveCommandConfigs error, command:" + ((String) entry.getKey()) + ", map:" + value);
                    }
                } else {
                    editorEdit.putString((String) entry.getKey(), value.toString());
                }
            }
        }
        editorEdit.putString("cStrSpKeyConfigsReady", "true");
        boolean zCommit = editorEdit.commit();
        if (zCommit) {
            f204200b = str;
            this.f204202a = map;
        }
        w3.f(n(), "saveCommandConfigs, result:" + zCommit + ", sp size:" + p().getAll().size());
    }

    public String u(Map map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(128);
        for (Map.Entry entry : map.entrySet()) {
            if (sb6.length() != 0) {
                sb6.append("~~~");
            }
            sb6.append((String) entry.getKey());
            sb6.append("```");
            sb6.append((String) entry.getValue());
        }
        return sb6.toString();
    }
}
