package com.tencent.xweb;

import android.content.Context;
import android.content.SharedPreferences;
import gg5.w3;
import gg5.x3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public Context f204589a;

    /* renamed from: b, reason: collision with root package name */
    public f1 f204590b = f1.WV_KIND_NONE;

    public boolean a() {
        return x3.f().getBoolean("bEnableLocalDebug", false);
    }

    public m b(String str) {
        m mVar = m.none;
        try {
            SharedPreferences sharedPreferencesF = x3.f();
            if (sharedPreferencesF == null) {
                return mVar;
            }
            String string = sharedPreferencesF.getString("force_use_office_reader_" + str.toLowerCase(), "");
            if (string == null) {
                return mVar;
            }
            if (string.isEmpty()) {
                return mVar;
            }
            try {
                return m.valueOf(string);
            } catch (Throwable unused) {
                return mVar;
            }
        } catch (Throwable th6) {
            w3.d("WebDebugCfg", "getForceUseOfficeReader error", th6);
            return mVar;
        }
    }

    public f1 c(String str) {
        SharedPreferences sharedPreferencesF;
        f1 f1Var = f1.WV_KIND_NONE;
        if (str == null || str.isEmpty() || this.f204589a == null || (sharedPreferencesF = x3.f()) == null) {
            return f1Var;
        }
        String string = sharedPreferencesF.getString("HardCodeWebView".concat(str), "");
        if (string != null && !string.isEmpty()) {
            w3.f("WebDebugCfg", "has hardcode type:".concat(string));
        }
        if ((string == null || string.isEmpty() || string.equals("WV_KIND_NONE")) && (string = sharedPreferencesF.getString("ABTestWebView".concat(str), "")) != null && !string.isEmpty()) {
            w3.f("WebDebugCfg", "has abtest type:".concat(string));
        }
        if (string == null || string.isEmpty()) {
            this.f204590b = f1Var;
        } else {
            try {
                this.f204590b = f1.valueOf(string);
            } catch (Throwable unused) {
                this.f204590b = f1Var;
            }
        }
        return this.f204590b;
    }

    public f1 d(String str, boolean z16) {
        SharedPreferences sharedPreferencesF;
        f1 f1Var = f1.WV_KIND_NONE;
        if (str == null || str.isEmpty() || this.f204589a == null || (sharedPreferencesF = x3.f()) == null) {
            return f1Var;
        }
        String string = z16 ? sharedPreferencesF.getString("ABTestWebView".concat(str), "") : sharedPreferencesF.getString("HardCodeWebView".concat(str), "");
        if (string == null || string.isEmpty()) {
            this.f204590b = f1Var;
        } else {
            try {
                this.f204590b = f1.valueOf(string);
            } catch (Throwable unused) {
                this.f204590b = f1Var;
            }
        }
        return this.f204590b;
    }

    public synchronized void e(Context context) {
        if (this.f204589a != null) {
            return;
        }
        w3.g("WebDebugCfg", "load start");
        Context contextB = XWalkEnvironment.b(context);
        this.f204589a = contextB;
        x3.i(contextB);
        w3.g("WebDebugCfg", "load end");
    }

    public void f(String str, f1 f1Var) {
        if (this.f204589a == null || str == null || str.isEmpty()) {
            return;
        }
        w3.f("WebDebugCfg", "setABTestWebViewKind, module:" + str + ", kind:" + f1Var.toString());
        if (f1Var == f1.WV_KIND_NONE) {
            x3.f().edit().remove("ABTestWebView".concat(str)).commit();
        } else {
            x3.f().edit().putString("ABTestWebView".concat(str), f1Var.toString()).commit();
        }
    }

    public void g(boolean z16) {
        x3.f().edit().putBoolean("bEnableCheckStorage", z16).commit();
    }

    public void h(boolean z16) {
        x3.f().edit().putBoolean("bEnableCheckThread", z16).commit();
    }

    public void i(boolean z16) {
        x3.f().edit().putBoolean("bEnableLocalDebug", z16).commit();
    }

    public String j(String[] strArr, m mVar) {
        SharedPreferences sharedPreferencesF;
        SharedPreferences.Editor editorEdit;
        if (strArr == null || strArr.length == 0 || (sharedPreferencesF = x3.f()) == null || (editorEdit = sharedPreferencesF.edit()) == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArr) {
            String[] strArr2 = n.f204329c;
            for (int i16 = 0; i16 < 9; i16++) {
                String str2 = strArr2[i16];
                if (str2.equalsIgnoreCase(str)) {
                    editorEdit.putString("force_use_office_reader_" + str.toLowerCase(), mVar.toString());
                    sb6.append(str2);
                    sb6.append(",");
                }
            }
        }
        if (editorEdit.commit()) {
            return sb6.toString();
        }
        return "";
    }

    public void k(String str, f1 f1Var) {
        if (this.f204589a == null || str == null || str.isEmpty()) {
            return;
        }
        w3.f("WebDebugCfg", "setHardCodeWebViewKind, module:" + str + ", kind:" + f1Var.toString());
        if (f1Var == f1.WV_KIND_NONE) {
            x3.f().edit().remove("HardCodeWebView".concat(str)).commit();
        } else {
            x3.f().edit().putString("HardCodeWebView".concat(str), f1Var.toString()).commit();
        }
    }

    public void l(boolean z16) {
        x3.f().edit().putBoolean("bRemoteDebugStarted", z16).commit();
    }

    public void m(String str) {
        if (str == null) {
            x3.f().edit().remove("bRemoteDebugToken").commit();
        } else {
            x3.f().edit().putString("bRemoteDebugToken", str).commit();
        }
    }
}
