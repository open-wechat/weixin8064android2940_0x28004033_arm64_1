package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public abstract class p1 {

    /* renamed from: a */
    public static final HashMap f131450a = new HashMap();

    /* renamed from: b */
    public static final LinkedList f131451b;

    static {
        new HashMap();
        f131451b = new LinkedList();
    }

    public static void a(String str, m1 m1Var) {
        if (h()) {
            if (m1Var != null) {
                m1Var.a(c(str) != null, d(str));
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("action_id", 3);
            bundle.putString("preload_url", str);
            p.a(bundle, o1.class, new l1(m1Var));
        }
    }

    public static void b() {
        if (!h()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action_id", 2);
            p.a(bundle, o1.class, null);
            return;
        }
        HashMap map = f131450a;
        for (zc.o0 o0Var : map.values()) {
            o0Var.k();
            we.b bVar = o0Var.f443429i;
            if (bVar != null) {
                bVar.destroy();
            }
        }
        map.clear();
    }

    public static zc.o0 c(String str) {
        return (zc.o0) f131450a.get(str);
    }

    public static boolean d(String str) {
        zc.o0 o0Var = (zc.o0) f131450a.get(str);
        if (o0Var != null && o0Var.h() != null) {
            com.tencent.mm.plugin.game.luggage.page.b0 b0Var = (com.tencent.mm.plugin.game.luggage.page.b0) o0Var.h();
            if (b0Var.U && !b0Var.f131456l1) {
                return true;
            }
        }
        return false;
    }

    public static void e(Class cls, String str, e20.e eVar) {
        if (!h()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action_id", 1);
            bundle.putString("preload_url", str);
            bundle.putSerializable("webcore_impl_class", cls);
            p.a(bundle, o1.class, new j1(eVar));
            return;
        }
        if (f131450a.containsKey(str)) {
            m2.j("MicroMsg.PreloadGameWebCoreHelp", "preload page[%s] exists, return", str);
            eVar.a();
            return;
        }
        LinkedList linkedList = f131451b;
        if (linkedList.contains(str)) {
            m2.j("MicroMsg.PreloadGameWebCoreHelp", "preload ing, return", null);
            eVar.a();
        } else {
            linkedList.add(str);
            com.tencent.mm.ipcinvoker.w0.c(true, new k1(cls, str, eVar));
        }
    }

    public static void f(String str) {
        if (!h()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action_id", 2);
            bundle.putString("preload_url", str);
            p.a(bundle, o1.class, null);
            return;
        }
        zc.o0 o0Var = (zc.o0) f131450a.remove(str);
        if (o0Var != null) {
            o0Var.k();
            we.b bVar = o0Var.f443429i;
            if (bVar != null) {
                bVar.destroy();
            }
        }
    }

    public static zc.o0 g(Context context, String str) {
        zc.o0 o0Var = (zc.o0) f131450a.remove(str);
        if (o0Var != null) {
            o0Var.l(context);
            o0Var.k();
        }
        return o0Var;
    }

    public static boolean h() {
        return t3.a() || a3.v();
    }
}
