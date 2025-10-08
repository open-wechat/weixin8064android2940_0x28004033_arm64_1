package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import j23.f0;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a */
    public static final k f139248a = new k();

    /* renamed from: b */
    public static final HashMap f139249b = new HashMap();

    /* renamed from: c */
    public static final HashMap f139250c = new HashMap();

    static {
        m2.j("MicroMsg.MagicBrushFileSystemFactory", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    public static /* synthetic */ f0 b(k kVar, String str, String str2, String str3, t1 t1Var, List list, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            list = null;
        }
        return kVar.a(str, str2, str3, t1Var, list);
    }

    public final f0 a(String instanceName, String str, String str2, t1 t1Var, List list) {
        f0 eVar;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        HashMap map = f139249b;
        if (map.containsKey(lowerCase)) {
            eVar = (f0) map.get(lowerCase);
            if (eVar == null) {
                synchronized (this) {
                    map.remove(lowerCase);
                }
                eVar = new e(lowerCase, str, str2, t1Var, list);
                synchronized (this) {
                    map.put(lowerCase, eVar);
                }
            } else {
                eVar.z(lowerCase, str, str2, t1Var, list);
            }
        } else {
            eVar = new e(lowerCase, str, str2, t1Var, list);
            synchronized (this) {
                map.put(lowerCase, eVar);
            }
        }
        return eVar;
    }
}
