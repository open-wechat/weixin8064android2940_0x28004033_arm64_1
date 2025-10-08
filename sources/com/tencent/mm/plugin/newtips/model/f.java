package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static Map f143539a;

    /* renamed from: b, reason: collision with root package name */
    public static Map f143540b;

    /* renamed from: c, reason: collision with root package name */
    public static f f143541c;

    public f() {
        f143539a = new HashMap();
        f143540b = new HashMap();
    }

    public static j a(int i16) {
        if (f143541c == null) {
            f143541c = new f();
        }
        f143541c.getClass();
        j bVar = (j) ((HashMap) f143539a).get(Integer.valueOf(i16));
        if (bVar == null) {
            bVar = i16 != 70001003 ? null : new lc3.b();
            if (bVar != null) {
                ((HashMap) f143539a).put(Integer.valueOf(i16), bVar);
            } else {
                m2.j("MicroMsg.NewTips.NewTipsFilterPool", "Invalid tipsId:%s", Integer.valueOf(i16));
            }
        }
        return bVar;
    }
}
