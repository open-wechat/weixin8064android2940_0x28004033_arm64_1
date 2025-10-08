package of5;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.shadow.core.common.AppEventListener;
import com.tencent.shadow.core.common.HostConstants;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.dynamic.host.DynamicPluginManager;
import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.wva.hostsdk.WVAException;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.h2;
import oh5.f0;
import ph5.c1;

/* loaded from: classes14.dex */
public final class s implements nf5.d {

    /* renamed from: b */
    public static final s f319413b;

    /* renamed from: c */
    public static final oh5.g f319414c;

    /* renamed from: d */
    public static volatile Context f319415d;

    /* renamed from: e */
    public static volatile File f319416e;

    /* renamed from: f */
    public static File f319417f;

    /* renamed from: g */
    public static File f319418g;

    /* renamed from: h */
    public static volatile DynamicPluginManager f319419h;

    /* renamed from: i */
    public static v f319420i;

    /* renamed from: j */
    public static final v f319421j;

    /* renamed from: k */
    public static volatile t f319422k;

    /* renamed from: l */
    public static final Map f319423l;

    static {
        v vVar;
        s sVar = new s();
        f319413b = sVar;
        f319414c = oh5.h.a(l.f319392d);
        synchronized (sVar) {
            if (f319420i == null) {
                f319420i = new v();
            }
            vVar = f319420i;
        }
        kotlin.jvm.internal.o.d(vVar);
        f319421j = vVar;
        f319422k = t.f319424d;
        f319423l = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(of5.s r13, java.util.Map r14, kotlin.coroutines.Continuation r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: of5.s.a(of5.s, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(of5.s r4, java.util.Map r5, kotlin.coroutines.Continuation r6) throws java.lang.Exception {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof of5.p
            if (r0 == 0) goto L16
            r0 = r6
            of5.p r0 = (of5.p) r0
            int r1 = r0.f319406g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f319406g = r1
            goto L1b
        L16:
            of5.p r0 = new of5.p
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.f319404e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f319406g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f319403d
            of5.s r4 = (of5.s) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = "pkgPath"
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L45
            java.lang.String r5 = ""
        L45:
            int r6 = r5.length()
            if (r6 <= 0) goto L4d
            r6 = r3
            goto L4e
        L4d:
            r6 = 0
        L4e:
            if (r6 == 0) goto Lad
            r0.f319403d = r4
            r0.f319406g = r3
            java.lang.Object r6 = r4.d(r5, r0)
            if (r6 != r1) goto L5b
            goto Laf
        L5b:
            nf5.e r6 = (nf5.e) r6
            com.tencent.shadow.core.common.Logger r4 = r4.g()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "[autolaunch] loadFramework done.("
            r5.<init>(r0)
            r5.append(r6)
            r0 = 41
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.info(r5)
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.o.g(r6, r4)
            oh5.l r4 = new oh5.l
            java.lang.String r5 = "appId"
            java.lang.String r0 = r6.f310970a
            r4.<init>(r5, r0)
            oh5.l r5 = new oh5.l
            java.lang.String r0 = "UUID"
            java.lang.String r1 = r6.f310971b
            r5.<init>(r0, r1)
            int r0 = r6.f310972c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oh5.l r1 = new oh5.l
            java.lang.String r2 = "versionCode"
            r1.<init>(r2, r0)
            oh5.l r0 = new oh5.l
            java.lang.String r2 = "versionName"
            java.lang.String r6 = r6.f310973d
            r0.<init>(r2, r6)
            oh5.l[] r4 = new oh5.l[]{r4, r5, r1, r0}
            java.util.Map r1 = ph5.c1.j(r4)
            goto Laf
        Lad:
            ph5.q0 r1 = ph5.q0.f327432d
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: of5.s.b(of5.s, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0244 A[Catch: WVAException -> 0x0320, TRY_ENTER, TRY_LEAVE, TryCatch #3 {WVAException -> 0x0320, blocks: (B:187:0x01ce, B:188:0x01ec, B:196:0x01fc, B:202:0x0244, B:184:0x01b1), top: B:243:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0314 A[Catch: WVAException -> 0x004c, TryCatch #0 {WVAException -> 0x004c, blocks: (B:137:0x0047, B:230:0x02fb, B:219:0x02ba, B:226:0x02c9, B:206:0x0264, B:209:0x0285, B:215:0x0293, B:232:0x0314, B:233:0x031f, B:200:0x0228), top: B:238:0x0034 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(java.lang.String r19, boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24, java.lang.String r25, java.lang.Integer r26, java.util.Map r27, kotlin.coroutines.Continuation r28) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: of5.s.c(java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.Integer, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.String r7, kotlin.coroutines.Continuation r8) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r8 instanceof of5.i
            if (r0 == 0) goto L13
            r0 = r8
            of5.i r0 = (of5.i) r0
            int r1 = r0.f319387g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f319387g = r1
            goto L18
        L13:
            of5.i r0 = new of5.i
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f319385e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f319387g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L36
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2e:
            java.lang.Object r7 = r0.f319384d
            java.lang.Exception r7 = (java.lang.Exception) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L36:
            java.lang.Object r7 = r0.f319384d
            of5.s r7 = (of5.s) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L3e
            goto L5d
        L3e:
            r8 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
            goto L62
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            r6.e()
            r0.f319384d = r6     // Catch: java.lang.Exception -> L60
            r0.f319387g = r4     // Catch: java.lang.Exception -> L60
            of5.j r8 = new of5.j     // Catch: java.lang.Exception -> L60
            r2 = 0
            r8.<init>(r7, r2)     // Catch: java.lang.Exception -> L60
            of5.v r7 = of5.s.f319421j     // Catch: java.lang.Exception -> L60
            java.lang.Object r8 = kotlinx.coroutines.l.g(r7, r8, r0)     // Catch: java.lang.Exception -> L60
            if (r8 != r1) goto L5c
            return r1
        L5c:
            r7 = r6
        L5d:
            nf5.e r8 = (nf5.e) r8     // Catch: java.lang.Exception -> L3e
            return r8
        L60:
            r7 = move-exception
            r8 = r6
        L62:
            r0.f319384d = r7
            r0.f319387g = r3
            java.lang.Object r8 = r8.f(r0)
            if (r8 != r1) goto L6d
            return r1
        L6d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: of5.s.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            return;
        }
        ErrorInfo errorInfo = nf5.f.f310974a;
        throw new WVAException(nf5.f.f310982i, "SDK_INT: " + i16);
    }

    public Object f(Continuation continuation) {
        Object objG = kotlinx.coroutines.l.g(f319421j, new k(null), continuation);
        return objG == uh5.a.f373049d ? objG : f0.f319900a;
    }

    public final Logger g() {
        Object value = ((oh5.n) f319414c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (Logger) value;
    }

    public boolean h() {
        DynamicPluginManager dynamicPluginManager = f319419h;
        if (dynamicPluginManager != null && dynamicPluginManager.isValid()) {
            return f319422k == t.f319426f;
        }
        f319422k = t.f319424d;
        return false;
    }

    public void i(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        f319415d = context.getApplicationContext();
        if (f319416e == null) {
            f319416e = new File(context.getFilesDir(), HostConstants.FRAMEWORK_APPID);
        }
        if (LoggerFactory.getILoggerFactory() == null) {
            LoggerFactory.setILoggerFactory(b.f319366b);
        }
    }

    public Object j(String str, Map map, Continuation continuation) {
        return kotlinx.coroutines.l.g(f319421j, new n(str, map, null), continuation);
    }

    public Object k(String str, String str2, Integer num, String str3, Map map, Continuation continuation) {
        Object objJ = j("preloadApp", c1.j(new oh5.l("appId", str), new oh5.l("component", str2), new oh5.l("orientation", num), new oh5.l("pkgPath", str3), new oh5.l("extParams", map)), continuation);
        return objJ == uh5.a.f373049d ? objJ : f0.f319900a;
    }

    public Object l(String str, AppEventListener appEventListener, Continuation continuation) {
        Object objJ = f319413b.j("setAppEventListener", c1.j(new oh5.l("appId", str), new oh5.l(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, appEventListener)), continuation);
        return objJ == uh5.a.f373049d ? objJ : f0.f319900a;
    }

    public final void m(String str, Object obj) {
        g().info("setDelegate(" + str + ", " + obj + ')');
        f319423l.put(str, obj);
        kotlinx.coroutines.l.d(h2.f293122d, f319421j, null, new q(str, obj, null), 2, null);
    }
}
