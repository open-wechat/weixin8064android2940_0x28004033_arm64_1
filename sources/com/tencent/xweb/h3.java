package com.tencent.xweb;

import android.content.SharedPreferences;
import gg5.w3;
import gg5.x3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class h3 {

    /* renamed from: a, reason: collision with root package name */
    public static y2 f204284a;

    public static synchronized void a(String str, int i16) {
        SharedPreferences sharedPreferencesD;
        if (XWalkEnvironment.l().equalsIgnoreCase(XWalkEnvironment.getProcessName()) && (sharedPreferencesD = x3.d()) != null) {
            w3.f("XWebWebViewMode", "saveWebViewModeIfNeed, key:" + str + ", value:" + i16);
            sharedPreferencesD.edit().putInt(str, i16).apply();
        }
    }
}
