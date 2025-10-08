package vj;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f383013a = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public static final List a(String str) {
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmotionSafeStrategyManager", "getEmotionList() called with: path = null", null);
        } else {
            ?? r36 = (List) ((LinkedHashMap) f383013a).get(str);
            if (r36 != 0) {
                p0Var = r36;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmotionSafeStrategyManager", "getEmotionList() called with: path = " + str + ", list.size = " + p0Var.size(), null);
        }
        return p0Var;
    }

    public static final void b(String str, List list) {
        kotlin.jvm.internal.o.g(list, "list");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmotionSafeStrategyManager", "putEmotionList() called with: path = " + str + ", list.size = " + list.size(), null);
        if (str == null) {
            return;
        }
        f383013a.put(str, list);
    }
}
