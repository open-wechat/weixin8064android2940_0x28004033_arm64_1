package tc1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.coroutines.Continuation;
import wq4.ae4;
import wq4.k37;
import wq4.l37;
import wq4.wi5;

/* loaded from: classes4.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f363535a = new n0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f363536b = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r7, kotlin.coroutines.Continuation r8) throws java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof tc1.m0
            if (r0 == 0) goto L13
            r0 = r8
            tc1.m0 r0 = (tc1.m0) r0
            int r1 = r0.f363533g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f363533g = r1
            goto L18
        L13:
            tc1.m0 r0 = new tc1.m0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f363531e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f363533g
            java.util.Map r3 = tc1.n0.f363536b
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r7 = r0.f363530d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto La3
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "getUsageInfo, appId: "
            r8.<init>(r2)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "MicroMsg.AppBrand.UserInfoRevokeRepository"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r5)
            r8 = r3
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.Object r8 = r8.get(r7)
            wq4.k37 r8 = (wq4.k37) r8
            if (r8 == 0) goto L5d
            java.lang.String r7 = "getUsageInfo, cache hit"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r5)
            return r8
        L5d:
            r0.f363530d = r7
            r0.f363533g = r4
            th5.n r8 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r8.<init>(r0)
            com.tencent.mm.modelbase.l r0 = new com.tencent.mm.modelbase.l
            r0.<init>()
            java.lang.String r2 = "/cgi-bin/mmbiz-bin/wxaapp_getauthinfo"
            r0.f66576c = r2
            r2 = 1115(0x45b, float:1.562E-42)
            r0.f66577d = r2
            wq4.yz6 r2 = new wq4.yz6
            r2.<init>()
            r2.f415665d = r7
            h21.m2 r4 = h21.m2.f258245a
            int r4 = r4.a(r7)
            r2.f415666e = r4
            r0.f66574a = r2
            wq4.zz6 r2 = new wq4.zz6
            r2.<init>()
            r0.f66575b = r2
            com.tencent.mm.modelbase.o r0 = r0.a()
            tc1.i r2 = new tc1.i
            r2.<init>(r8)
            r4 = 0
            com.tencent.mm.modelbase.c3.d(r0, r2, r4)
            java.lang.Object r8 = r8.a()
            if (r8 != r1) goto La3
            return r1
        La3:
            wq4.zz6 r8 = (wq4.zz6) r8
            wq4.k37 r8 = r8.f416532f
            if (r8 == 0) goto Laf
            java.util.HashMap r3 = (java.util.HashMap) r3
            r3.put(r7, r8)
            return r8
        Laf:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "use_user_info is null"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tc1.n0.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b(wi5 wi5Var) {
        if (wi5Var == null) {
            return false;
        }
        String str = wi5Var.f413455d;
        if (str == null || str.length() == 0) {
            return false;
        }
        int i16 = wi5Var.f413457f;
        return i16 == 0 || 1 == i16 || 7 == i16;
    }

    public final Object c(String str, String str2, Continuation continuation) {
        m2.j("MicroMsg.AppBrand.UserInfoRevokeRepository", "revokeAppUseUserInfo, appId: " + str + ", scope: " + str2, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (str != null && str2 != null) {
            k kVar = k.f363518a;
            ae4 ae4Var = new ae4();
            ae4Var.f394703d = str;
            ae4Var.f394704e = null;
            ae4Var.f394705f = str2;
            ae4Var.f394706g = 7;
            Object objA = kVar.a(ae4Var, continuation);
            uh5.a aVar = uh5.a.f373049d;
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return objA;
            }
        }
        return f0Var;
    }

    public final Object d(String str, String str2, String str3, Continuation continuation) {
        m2.j("MicroMsg.AppBrand.UserInfoRevokeRepository", "revokePluginUseUserInfo, appId: " + str + ", pluginAppId: " + str2 + ", scope: " + str3, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (str != null && str2 != null && str3 != null) {
            k kVar = k.f363518a;
            ae4 ae4Var = new ae4();
            ae4Var.f394703d = str;
            ae4Var.f394704e = str2;
            ae4Var.f394705f = str3;
            ae4Var.f394706g = 7;
            Object objA = kVar.a(ae4Var, continuation);
            uh5.a aVar = uh5.a.f373049d;
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return objA;
            }
        }
        return f0Var;
    }

    public final boolean e(k37 k37Var) {
        boolean z16;
        boolean z17;
        LinkedList linkedList;
        LinkedList linkedList2;
        boolean z18;
        LinkedList linkedList3;
        LinkedList linkedList4;
        if (k37Var == null) {
            return false;
        }
        l37 l37Var = k37Var.f402865d;
        if (l37Var == null) {
            z16 = false;
        } else {
            String str = l37Var.f403726d;
            z16 = !(str == null || str.length() == 0);
        }
        if (!z16) {
            return false;
        }
        l37 l37Var2 = k37Var.f402865d;
        n0 n0Var = f363535a;
        if (l37Var2 != null && (linkedList4 = l37Var2.f403729g) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList4) {
                if (n0Var.b((wi5) obj)) {
                    arrayList.add(obj);
                }
            }
            linkedList4.clear();
            linkedList4.addAll(arrayList);
        }
        l37 l37Var3 = k37Var.f402865d;
        boolean z19 = (l37Var3 == null || (linkedList3 = l37Var3.f403729g) == null || linkedList3.isEmpty()) ? false : true;
        LinkedList<l37> linkedList5 = k37Var.f402866e;
        if (!((linkedList5 == null || linkedList5.isEmpty()) ? false : true) || linkedList5 == null) {
            z17 = false;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : linkedList5) {
                l37 l37Var4 = (l37) obj2;
                if (l37Var4 == null) {
                    z18 = false;
                } else {
                    String str2 = l37Var4.f403726d;
                    z18 = !(str2 == null || str2.length() == 0);
                }
                if (z18) {
                    arrayList2.add(obj2);
                }
            }
            linkedList5.clear();
            linkedList5.addAll(arrayList2);
            z17 = false;
            for (l37 l37Var5 : linkedList5) {
                if (l37Var5 != null && (linkedList2 = l37Var5.f403729g) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : linkedList2) {
                        if (n0Var.b((wi5) obj3)) {
                            arrayList3.add(obj3);
                        }
                    }
                    linkedList2.clear();
                    linkedList2.addAll(arrayList3);
                }
                if ((l37Var5 == null || (linkedList = l37Var5.f403729g) == null || linkedList.isEmpty()) ? false : true) {
                    z17 = true;
                }
            }
        }
        return z19 || z17;
    }
}
