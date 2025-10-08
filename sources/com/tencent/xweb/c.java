package com.tencent.xweb;

import android.content.SharedPreferences;
import gg5.w3;
import gg5.x3;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class c extends b {

    /* renamed from: d */
    public static c f204205d;

    public static synchronized c z() {
        if (f204205d == null) {
            c cVar = new c();
            f204205d = cVar;
            cVar.q();
        }
        return f204205d;
    }

    public final String A() {
        if ("appbrand".equalsIgnoreCase(XWalkEnvironment.m("tools"))) {
            w3.f("CommandCfgPlugin", "getSafeModuleForFileReader, use module appbrand");
            return "appbrand";
        }
        w3.f("CommandCfgPlugin", "getSafeModuleForFileReader, use module tools");
        return "tools";
    }

    @Override // com.tencent.xweb.b
    public void b(gg5.i[] iVarArr, String str, boolean z16) {
        String str2;
        if (str == null) {
            w3.f("CommandCfgPlugin", "applyCommandInternal, invalid configVersion");
            return;
        }
        w3.f("CommandCfgPlugin", "applyCommandInternal, configVersion:" + str + ", isRecheck:" + z16);
        e();
        HashMap map = new HashMap();
        if (iVarArr == null || iVarArr.length == 0) {
            w3.g("CommandCfgPlugin", "applyCommandInternal, empty new command configs");
            t(str, map);
            return;
        }
        for (int i16 = 0; i16 < iVarArr.length; i16++) {
            gg5.i iVar = iVarArr[i16];
            if (iVar != null && (!z16 || !"revertToVersion".equals(iVar.f246946b))) {
                w3.f("CommandCfgPlugin", ">>> applyCommand, command[" + i16 + "]:" + iVarArr[i16]);
                if (!iVarArr[i16].f246945a.a(false, false, "CommandCfgPlugin")) {
                    w3.g("CommandCfgPlugin", "<<< applyCommand, command[" + i16 + "] not match");
                } else if (gg5.g.a(iVarArr[i16]).f204193a) {
                    w3.f("CommandCfgPlugin", "<<< applyCommand, command[" + i16 + "] handled");
                } else {
                    gg5.i iVar2 = iVarArr[i16];
                    if (iVar2.f246947c != null && (str2 = iVar2.f246948d) != null && !str2.isEmpty()) {
                        w3.g("CommandCfgPlugin", "<<< applyCommand, apply command[" + i16 + "]:" + a(iVarArr[i16], map, iVarArr[i16].f246948d.split(",")));
                    }
                }
            }
        }
        t(str, map);
    }

    @Override // com.tencent.xweb.b
    public String n() {
        return "CommandCfgPlugin";
    }

    @Override // com.tencent.xweb.b
    public SharedPreferences o() {
        return x3.a("XWEB.CMDCFG.PLUGIN", false);
    }

    @Override // com.tencent.xweb.b
    public SharedPreferences p() {
        return x3.a("XWEB.CMDCFG.PLUGIN.LATEST", false);
    }

    public boolean v(boolean z16) {
        try {
            String strG = g("download_when_not_install", A());
            if (strG != null && !strG.isEmpty()) {
                return Boolean.parseBoolean(strG);
            }
            w3.f("CommandCfgPlugin", "canDownloadWhenNotInstall cmd is empty, return defValue = " + z16);
            return z16;
        } catch (Throwable th6) {
            w3.c("CommandCfgPlugin", "canDownloadWhenNotInstall error, return defValue = " + z16 + ", errorMsg = " + th6.getMessage());
            return z16;
        }
    }

    public i w(String str) {
        i iVar = i.auto;
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    String strG = g("audio_player_strategy_" + str.toLowerCase(), A());
                    if (strG != null && !strG.isEmpty()) {
                        return i.valueOf(strG);
                    }
                    return iVar;
                }
            } catch (Throwable th6) {
                w3.c("CommandCfgPlugin", "getAudioPlayerStrategy error:" + th6.getMessage());
            }
        }
        return iVar;
    }

    public m x(String str, String str2) {
        String strG = g("use_office_reader_" + str.toLowerCase(), str2);
        m mVar = m.none;
        if (strG == null || strG.isEmpty()) {
            return mVar;
        }
        try {
            return m.valueOf(strG);
        } catch (Throwable unused) {
            return mVar;
        }
    }

    public k y(String str, String str2) {
        String strG = g("fr_" + str.toLowerCase(), str2);
        k kVar = k.NONE;
        if (strG == null || strG.isEmpty()) {
            return kVar;
        }
        try {
            return k.valueOf(strG);
        } catch (Throwable unused) {
            return kVar;
        }
    }
}
