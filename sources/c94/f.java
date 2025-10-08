package c94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gf5.ru;
import gf5.su;
import gf5.tu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import ph5.p0;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f21046a = new f();

    public static final ru a(Map args) {
        kotlin.jvm.internal.o.g(args, "args");
        ru ruVar = new ru();
        for (Map.Entry entry : args.entrySet()) {
            if (entry.getKey() instanceof String) {
                su suVarB = f21046a.b(entry.getValue());
                LinkedList linkedList = ruVar.f244095d;
                Object key = entry.getKey();
                kotlin.jvm.internal.o.e(key, "null cannot be cast to non-null type kotlin.String");
                linkedList.add((String) key);
                ruVar.f244096e.add(suVarB);
            } else {
                m2.e("MicroMsg.HybridRouterMapHelper", "parseFromMap: key is not string", null);
            }
        }
        return ruVar;
    }

    public static final Map c(ru pb6) {
        kotlin.jvm.internal.o.g(pb6, "pb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedList linkedList = pb6.f244095d;
        int size = linkedList.size();
        for (int i16 = 0; i16 < size; i16++) {
            f fVar = f21046a;
            Object obj = pb6.f244096e.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            Object objD = fVar.d((su) obj);
            if (objD != null) {
                Object obj2 = linkedList.get(i16);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                linkedHashMap.put(obj2, objD);
            }
        }
        return linkedHashMap;
    }

    public final su b(Object obj) {
        long jLongValue;
        int iIntValue;
        su suVar = new su();
        boolean z16 = obj instanceof Short;
        boolean z17 = z16 ? true : obj instanceof Integer ? true : obj instanceof Long;
        boolean[] zArr = suVar.f244406o;
        if (z17) {
            suVar.c(tu.intType);
            if (z16) {
                iIntValue = ((Number) obj).shortValue();
            } else if (obj instanceof Integer) {
                iIntValue = ((Number) obj).intValue();
            } else {
                jLongValue = obj instanceof Long ? ((Number) obj).longValue() : 0L;
                suVar.f244399e = jLongValue;
                zArr[2] = true;
            }
            jLongValue = iIntValue;
            suVar.f244399e = jLongValue;
            zArr[2] = true;
        } else {
            boolean z18 = obj instanceof Float;
            if (z18 ? true : obj instanceof Double) {
                suVar.c(tu.floatType);
                suVar.f244400f = z18 ? ((Number) obj).floatValue() : obj instanceof Double ? (float) ((Number) obj).doubleValue() : 0.0f;
                zArr[3] = true;
            } else if (obj instanceof Boolean) {
                suVar.c(tu.boolType);
                suVar.f244401g = ((Boolean) obj).booleanValue();
                zArr[4] = true;
            } else if (obj instanceof String) {
                suVar.c(tu.stringType);
                suVar.f244402h = (String) obj;
                zArr[5] = true;
            } else {
                boolean z19 = obj instanceof com.tencent.mm.protobuf.g;
                if (z19 ? true : obj instanceof byte[]) {
                    suVar.c(tu.bytesType);
                    suVar.f244403i = z19 ? (com.tencent.mm.protobuf.g) obj : obj instanceof byte[] ? new com.tencent.mm.protobuf.g((byte[]) obj) : com.tencent.mm.protobuf.g.c("");
                    zArr[6] = true;
                } else if (obj instanceof Map) {
                    suVar.c(tu.mapType);
                    suVar.f244404m = a((Map) obj);
                    zArr[7] = true;
                } else {
                    boolean z26 = obj instanceof List;
                    if (z26 ? true : obj instanceof Object[]) {
                        suVar.c(tu.listType);
                        List listF = z26 ? (List) obj : obj instanceof Object[] ? ph5.v.f((Object[]) obj) : p0.f327427d;
                        LinkedList linkedList = new LinkedList();
                        Iterator it = listF.iterator();
                        while (it.hasNext()) {
                            linkedList.add(f21046a.b(it.next()));
                        }
                        suVar.f244405n = linkedList;
                        zArr[8] = true;
                    } else if (obj == null) {
                        suVar.c(tu.nullType);
                    } else {
                        m2.e("MicroMsg.HybridRouterMapHelper", "parseFromMapInner unknown type " + obj.getClass(), null);
                        String str = z.f182616a;
                    }
                }
            }
        }
        return suVar;
    }

    public final Object d(su suVar) {
        Object obj;
        tu tuVar = suVar.f244406o[1] ? suVar.f244398d : tu.nullType;
        int i16 = tuVar == null ? -1 : e.f21045a[tuVar.ordinal()];
        boolean[] zArr = suVar.f244406o;
        switch (i16) {
            case 1:
            default:
                return null;
            case 2:
                return Long.valueOf(suVar.f244399e);
            case 3:
                return Float.valueOf(suVar.f244400f);
            case 4:
                return Boolean.valueOf(suVar.f244401g);
            case 5:
                if (!zArr[5]) {
                    obj = "";
                    break;
                } else {
                    obj = suVar.f244402h;
                    break;
                }
            case 6:
                if (!zArr[6]) {
                    obj = com.tencent.mm.protobuf.g.f181695b;
                    break;
                } else {
                    obj = suVar.f244403i;
                    break;
                }
            case 7:
                ru ruVar = zArr[7] ? suVar.f244404m : new ru();
                kotlin.jvm.internal.o.f(ruVar, "getMapValue(...)");
                return c(ruVar);
            case 8:
                ArrayList arrayList = new ArrayList();
                Iterator it = suVar.f244405n.iterator();
                while (it.hasNext()) {
                    su suVar2 = (su) it.next();
                    kotlin.jvm.internal.o.d(suVar2);
                    arrayList.add(d(suVar2));
                }
                return arrayList;
        }
        return obj;
    }
}
