package nf5;

import java.util.Map;
import kotlin.coroutines.Continuation;
import of5.s;
import oh5.f0;
import oh5.l;
import ph5.c1;

/* loaded from: classes14.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(nf5.d r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof nf5.b
            if (r0 == 0) goto L13
            r0 = r7
            nf5.b r0 = (nf5.b) r0
            int r1 = r0.f310966e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f310966e = r1
            goto L18
        L13:
            nf5.b r0 = new nf5.b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f310965d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f310966e
            java.lang.String r3 = "appId"
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            oh5.l r7 = new oh5.l
            r7.<init>(r3, r6)
            java.util.Map r6 = ph5.b1.d(r7)
            r0.f310966e = r4
            of5.s r5 = (of5.s) r5
            java.lang.String r7 = "getAppInfo"
            java.lang.Object r7 = r5.j(r7, r6, r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            java.util.Map r7 = (java.util.Map) r7
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>"
            kotlin.jvm.internal.o.e(r7, r5)
            nf5.e r5 = new nf5.e
            java.lang.Object r6 = r7.get(r3)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = ""
            if (r6 != 0) goto L5e
            r6 = r0
        L5e:
            java.lang.String r1 = "UUID"
            java.lang.Object r1 = r7.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L69
            r1 = r0
        L69:
            java.lang.String r2 = "versionCode"
            java.lang.Object r2 = r7.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L78
            int r2 = r2.intValue()
            goto L79
        L78:
            r2 = 0
        L79:
            java.lang.String r3 = "versionName"
            java.lang.Object r7 = r7.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L84
            goto L85
        L84:
            r0 = r7
        L85:
            r5.<init>(r6, r1, r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nf5.a.a(nf5.d, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object b(nf5.d r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof nf5.c
            if (r0 == 0) goto L13
            r0 = r11
            nf5.c r0 = (nf5.c) r0
            int r1 = r0.f310968e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f310968e = r1
            goto L18
        L13:
            nf5.c r0 = new nf5.c
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f310967d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f310968e
            java.lang.String r3 = "appId"
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L32
            if (r2 != r5) goto L2a
            kotlin.ResultKt.throwOnFailure(r11)
            goto L71
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 4
            oh5.l[] r11 = new oh5.l[r11]
            oh5.l r2 = new oh5.l
            r2.<init>(r3, r7)
            r11[r4] = r2
            oh5.l r7 = new oh5.l
            java.lang.String r2 = "pkgPath"
            r7.<init>(r2, r8)
            r11[r5] = r7
            oh5.l r7 = new oh5.l
            java.lang.String r8 = "pkgHash"
            r7.<init>(r8, r9)
            r8 = 2
            r11[r8] = r7
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r10)
            oh5.l r8 = new oh5.l
            java.lang.String r9 = "forceUpdate"
            r8.<init>(r9, r7)
            r7 = 3
            r11[r7] = r8
            java.util.Map r7 = ph5.c1.j(r11)
            r0.f310968e = r5
            of5.s r6 = (of5.s) r6
            java.lang.String r8 = "installApp"
            java.lang.Object r11 = r6.j(r8, r7, r0)
            if (r11 != r1) goto L71
            return r1
        L71:
            java.util.Map r11 = (java.util.Map) r11
            java.lang.String r6 = "map"
            kotlin.jvm.internal.o.g(r11, r6)
            nf5.e r6 = new nf5.e
            java.lang.Object r7 = r11.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = ""
            if (r7 != 0) goto L85
            r7 = r8
        L85:
            java.lang.String r9 = "UUID"
            java.lang.Object r9 = r11.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L90
            r9 = r8
        L90:
            java.lang.String r10 = "versionCode"
            java.lang.Object r10 = r11.get(r10)
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto L9e
            int r4 = r10.intValue()
        L9e:
            java.lang.String r10 = "versionName"
            java.lang.Object r10 = r11.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto La9
            goto Laa
        La9:
            r8 = r10
        Laa:
            r6.<init>(r7, r9, r4, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nf5.a.b(nf5.d, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object c(d dVar, String str, String str2, Integer num, String str3, Map map, boolean z16, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchApp");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        if ((i16 & 4) != 0) {
            num = null;
        }
        if ((i16 & 8) != 0) {
            str3 = null;
        }
        if ((i16 & 16) != 0) {
            map = null;
        }
        if ((i16 & 32) != 0) {
            z16 = false;
        }
        s sVar = (s) dVar;
        sVar.getClass();
        Object objJ = sVar.j("launchApp", c1.j(new l("appId", str), new l("component", str2), new l("orientation", num), new l("pkgPath", str3), new l("extParams", map), new l("runInBackground", Boolean.valueOf(z16))), continuation);
        return objJ == uh5.a.f373049d ? objJ : f0.f319900a;
    }
}
