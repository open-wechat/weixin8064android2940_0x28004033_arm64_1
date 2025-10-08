package com.tencent.mm.plugin.appbrand.report;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public final class p0 implements c70.w2 {

    /* renamed from: a */
    public static final p0 f83034a = new p0();

    @Override // c70.w2
    public String a() {
        String str;
        j21.f fVar = j21.f.f276188a;
        LinkedHashMap linkedHashMap = j21.f.f276190c;
        synchronized (linkedHashMap) {
            if (linkedHashMap.size() > 0) {
                Set setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                str = ((j21.c) ph5.n0.f0(setKeySet)).f276181e;
            } else {
                str = "";
            }
        }
        return wk5.i0.r(str, ",", " ", true);
    }

    @Override // c70.w2
    public String b() {
        ICommLibReader iCommLibReader = p7.f71324a;
        String strZ0 = iCommLibReader != null ? iCommLibReader.Z0() : null;
        return strZ0 == null ? Platform.UNKNOWN : strZ0;
    }

    @Override // c70.w2
    public String c() {
        String str;
        j21.f fVar = j21.f.f276188a;
        LinkedHashMap linkedHashMap = j21.f.f276190c;
        synchronized (linkedHashMap) {
            if (linkedHashMap.size() > 0) {
                Set setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                str = ((j21.c) ph5.n0.f0(setKeySet)).f276180d;
            } else {
                str = "";
            }
        }
        return str;
    }

    @Override // c70.w2
    public String d() {
        int i16;
        String strValueOf = String.valueOf(XWalkEnvironment.d());
        j21.f fVar = j21.f.f276188a;
        LinkedHashMap linkedHashMap = j21.f.f276190c;
        synchronized (linkedHashMap) {
            if (linkedHashMap.size() > 0) {
                Set setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                i16 = ((j21.c) ph5.n0.f0(setKeySet)).f276185i;
            } else {
                i16 = 0;
            }
        }
        if (i16 == 0) {
            return strValueOf;
        }
        return strValueOf + "(skyline)";
    }

    @Override // c70.w2
    public String extra() {
        String string;
        j21.f fVar = j21.f.f276188a;
        LinkedHashMap linkedHashMap = j21.f.f276190c;
        synchronized (linkedHashMap) {
            StringBuilder sb6 = new StringBuilder();
            if (linkedHashMap.size() > 0) {
                for (Object obj : linkedHashMap.keySet()) {
                    kotlin.jvm.internal.o.f(obj, "next(...)");
                    sb6.append(((j21.c) obj).f276180d);
                    sb6.append(';');
                }
            }
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        return string;
    }

    @Override // c70.v2
    public Map getExtra() {
        return ph5.c1.j(new oh5.l("CurrentAppIdList", extra()), new oh5.l("XWalkVersion", d()), new oh5.l("WxaRuntimeVersion", b()), new oh5.l("TopAppId", c()), new oh5.l("TopAppName", a()));
    }

    @Override // c70.v2
    public String getTag() {
        return "AppBrand";
    }
}
