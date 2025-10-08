package b10;

import bd0.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import wq4.av2;
import wq4.xu2;
import wq4.yu2;
import wq4.zu2;

/* loaded from: classes8.dex */
public final class v implements a0, q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v f10892a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f10893b;

    static {
        v vVar = new v();
        f10892a = vVar;
        f10893b = new HashMap();
        bd0.d0.f14241a = vVar;
    }

    @Override // bd0.q0
    public void a(String paramsKey, HashMap map) {
        kotlin.jvm.internal.o.g(paramsKey, "paramsKey");
        kotlin.jvm.internal.o.g(map, "map");
        av2 av2Var = new av2();
        yu2 yu2Var = new yu2();
        e(yu2Var, map);
        av2Var.f395120d = yu2Var;
        f10893b.put(paramsKey, av2Var);
    }

    @Override // bd0.q0
    public String b() {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // b10.a0
    public com.tencent.mm.protobuf.f c(byte[] bArr, String engineId) {
        kotlin.jvm.internal.o.g(engineId, "engineId");
        zu2 zu2Var = new zu2();
        if (bArr != null) {
            try {
                zu2Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        String paramsKey = zu2Var.f416393d;
        kotlin.jvm.internal.o.f(paramsKey, "paramsKey");
        HashMap map = f10893b;
        av2 av2Var = (av2) map.get(paramsKey);
        map.remove(paramsKey);
        return av2Var;
    }

    public final void d(xu2 xu2Var, Object obj) {
        if (obj instanceof String) {
            xu2Var.f414640d = 1;
            xu2Var.f414641e = (String) obj;
            return;
        }
        if (obj instanceof Short) {
            xu2Var.f414640d = 2;
            xu2Var.f414642f = ((Number) obj).shortValue();
            return;
        }
        if (obj instanceof Integer) {
            xu2Var.f414640d = 2;
            xu2Var.f414642f = ((Number) obj).intValue();
            return;
        }
        if (obj instanceof Long) {
            xu2Var.f414640d = 2;
            xu2Var.f414642f = ((Number) obj).longValue();
            return;
        }
        if (obj instanceof Float) {
            xu2Var.f414640d = 4;
            xu2Var.f414644h = ((Number) obj).floatValue();
            return;
        }
        if (obj instanceof Boolean) {
            xu2Var.f414640d = 3;
            xu2Var.f414643g = ((Boolean) obj).booleanValue();
            return;
        }
        if (obj instanceof com.tencent.mm.protobuf.g) {
            xu2Var.f414640d = 5;
            xu2Var.f414645i = (com.tencent.mm.protobuf.g) obj;
            return;
        }
        if (obj instanceof byte[]) {
            xu2Var.f414640d = 5;
            xu2Var.f414645i = new com.tencent.mm.protobuf.g((byte[]) obj);
            return;
        }
        if (obj instanceof List) {
            xu2Var.f414640d = 6;
            LinkedList linkedList = new LinkedList();
            xu2Var.f414646m = linkedList;
            for (Object obj2 : (List) obj) {
                if (obj2 != null) {
                    xu2 xu2Var2 = new xu2();
                    d(xu2Var2, obj2);
                    linkedList.add(xu2Var2);
                }
            }
            return;
        }
        if (obj instanceof Map) {
            yu2 yu2Var = new yu2();
            e(yu2Var, (Map) obj);
            xu2Var.f414640d = 7;
            xu2Var.f414647n = yu2Var;
            return;
        }
        m2.s("MicroMsg.FlutterFuncEngineParams", "paramsItemFromValue unknown params type " + obj.getClass(), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final void e(yu2 yu2Var, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() instanceof String) {
                xu2 xu2Var = new xu2();
                Object value = entry.getValue();
                if (value != null) {
                    d(xu2Var, value);
                    LinkedList linkedList = yu2Var.f415536d;
                    Object key = entry.getKey();
                    kotlin.jvm.internal.o.e(key, "null cannot be cast to non-null type kotlin.String");
                    linkedList.add((String) key);
                    yu2Var.f415537e.add(xu2Var);
                }
            } else {
                StringBuilder sb6 = new StringBuilder("paramsMapFromMap unknown params key type ");
                Object key2 = entry.getKey();
                sb6.append(key2 != null ? key2.getClass() : null);
                m2.j("MicroMsg.FlutterFuncEngineParams", sb6.toString(), null);
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        }
    }
}
