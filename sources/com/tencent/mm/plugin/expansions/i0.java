package com.tencent.mm.plugin.expansions;

import android.content.res.AssetManager;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public abstract class i0 {

    /* renamed from: a */
    public static final byte[] f94206a = new byte[0];

    /* renamed from: b */
    public static volatile sv4.c f94207b;

    /* renamed from: c */
    public static volatile rv4.a f94208c;

    /* renamed from: d */
    public static final CopyOnWriteArrayList f94209d;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f94209d = new CopyOnWriteArrayList();
        f94207b = new d0();
        h0 h0VarC = h0.c();
        f94208c = new rv4.a(h0VarC, new g0(h0VarC));
    }

    public static void a() {
        Delivery.dumpAppClassLoader();
    }

    public static Future b(lz.a aVar) {
        if (Delivery.isEnabled()) {
            return Delivery.getAssets(aVar);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (aVar != null) {
            AssetManager assetManager = f94207b.getAssets();
            kotlin.jvm.internal.o.g(assetManager, "assetManager");
            di5.l lVar = ((u) aVar).f94230a.f94232a;
            if (lVar != null) {
                lVar.invoke(assetManager);
            }
        }
        return f94208c.f350229a;
    }

    public static Future c(lz.g gVar) {
        if (Delivery.isEnabled()) {
            return Delivery.install(gVar);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (gVar != null) {
            gVar.a(f94207b);
        }
        return f94208c.f350229a;
    }

    public static boolean d() {
        if (Delivery.isEnabled()) {
            return Delivery.isInstalled();
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return true;
    }

    public static Future e(boolean z16) {
        if (Delivery.isEnabled()) {
            return Delivery.request();
        }
        StringBuilder sb6 = new StringBuilder("request expansions, isInstalling = true, isForce = ");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        sb6.append(z16);
        m2.j("MicroMsg.exp.Expansions", sb6.toString(), null);
        return f94208c.f350229a;
    }

    public static boolean f(boolean z16) {
        if (Delivery.isEnabled()) {
            return Delivery.requestSync(z16);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return true;
    }

    public static boolean g(String str) {
        if (Delivery.isEnabled()) {
            if (Delivery.tryLoadLibrary(str, false)) {
                return true;
            }
            m2.s("MicroMsg.exp.Expansions", "tryLoadLibrary with delivery fail, fallback to legacy!", null);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f94209d;
        if (copyOnWriteArrayList.contains(str)) {
            return true;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/expansions/JExpansions", "tryLoadLibrary", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/plugin/expansions/JExpansions", "tryLoadLibrary", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            copyOnWriteArrayList.add(str);
            return true;
        } catch (Throwable th6) {
            m2.s("MicroMsg.exp.Expansions", "tryLoadLibrary fail, error = " + th6.getMessage(), null);
            return false;
        }
    }

    public static void h(String str) {
        if (Delivery.isEnabled()) {
            Delivery.updateLang(str);
        }
    }
}
