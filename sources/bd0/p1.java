package bd0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.pigeon.mm_foundation.FlutterNavigatorCallback;
import dz0.z8;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class p1 {

    /* renamed from: a */
    public final q f14375a;

    /* renamed from: b */
    public final String f14376b;

    /* renamed from: c */
    public final List f14377c;

    /* renamed from: d */
    public String f14378d;

    /* renamed from: e */
    public FlutterEngine f14379e;

    /* renamed from: f */
    public boolean f14380f;

    /* renamed from: g */
    public boolean f14381g;

    /* renamed from: h */
    public long f14382h;

    /* renamed from: i */
    public String f14383i;

    /* renamed from: j */
    public k0 f14384j;

    /* renamed from: k */
    public final HashSet f14385k;

    /* renamed from: l */
    public b1 f14386l;

    /* renamed from: m */
    public List f14387m;

    /* renamed from: n */
    public List f14388n;

    /* renamed from: o */
    public cd0.h f14389o;

    /* renamed from: p */
    public kotlinx.coroutines.b0 f14390p;

    public p1(q engineGroup, String plugin, List list) {
        kotlin.jvm.internal.o.g(engineGroup, "engineGroup");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f14375a = engineGroup;
        this.f14376b = plugin;
        this.f14377c = list;
        this.f14378d = "";
        this.f14381g = true;
        this.f14383i = "";
        this.f14385k = new HashSet();
        Log.i(k(), "init with plugin:" + plugin);
        engineGroup.a(this);
    }

    public static Object m(p1 p1Var, Context context, FlutterPageStyle flutterPageStyle, Class cls, Long l16, Bundle bundle, Continuation continuation, int i16, Object obj) {
        return p1Var.d(context, flutterPageStyle, (i16 & 4) != 0 ? null : cls, (i16 & 8) != 0 ? null : l16, (i16 & 16) != 0 ? null : bundle, continuation);
    }

    public static /* synthetic */ Object u(p1 p1Var, Context context, FlutterPageStyle flutterPageStyle, Class cls, Long l16, Bundle bundle, Continuation continuation, int i16, Object obj) {
        return p1Var.t(context, flutterPageStyle, (i16 & 4) != 0 ? null : cls, (i16 & 8) != 0 ? null : l16, (i16 & 16) != 0 ? null : bundle, continuation);
    }

    public final void a(List plugins) {
        PluginRegistry plugins2;
        kotlin.jvm.internal.o.g(plugins, "plugins");
        if (this.f14388n == null) {
            this.f14388n = new ArrayList();
        }
        List list = this.f14388n;
        if (list != null) {
            list.addAll(plugins);
        }
        FlutterEngine flutterEngine = this.f14379e;
        if (flutterEngine != null) {
            if (flutterEngine == null || (plugins2 = flutterEngine.getPlugins()) == null) {
                return;
            }
            plugins2.add(ph5.n0.V0(plugins));
            return;
        }
        List list2 = this.f14387m;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(plugins);
            arrayList.addAll(list2);
            plugins = arrayList;
        }
        this.f14387m = plugins;
    }

    public final void b(Object host) {
        kotlin.jvm.internal.o.g(host, "host");
        Log.i(k(), "attach to host " + host);
        this.f14385k.add(host);
        if (host instanceof b1) {
            b1 b1Var = this.f14386l;
            if (b1Var != null) {
                b1Var.Y3((b1) host);
            }
            this.f14386l = (b1) host;
            z8 z8Var = (z8) j(z8.class);
            if (z8Var != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Log.i("MicroMsg.FlutterAPMPlugin", "setBindFlutterInstanceMills:" + jCurrentTimeMillis);
                z8Var.f217555i = jCurrentTimeMillis;
            }
        }
    }

    public final boolean c(Context context, Class cls, Intent intent, t tVar) {
        if (tVar == null) {
            return false;
        }
        Activity activity = tVar.f14432d;
        Class<?> cls2 = activity != null ? activity.getClass() : null;
        if (cls2 == null || cls == null || !kotlin.jvm.internal.o.b(cls2, cls)) {
            return false;
        }
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        if ((resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo : null) == null) {
            return false;
        }
        int i16 = resolveInfoResolveActivity.activityInfo.launchMode;
        if (i16 == 3) {
            Log.i(k(), "single instance, will start the same activity");
            return true;
        }
        if (i16 != 2) {
            return false;
        }
        Log.i(k(), "single task, will start the same activity");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Context r10, com.tencent.mm.flutter.ui.FlutterPageStyle r11, java.lang.Class r12, java.lang.Long r13, android.os.Bundle r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.d(android.content.Context, com.tencent.mm.flutter.ui.FlutterPageStyle, java.lang.Class, java.lang.Long, android.os.Bundle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r19, java.util.Map r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.e(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r19, java.util.Map r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.f(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0017  */
    /* JADX WARN: Type inference failed for: r4v11, types: [io.flutter.embedding.engine.FlutterEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [io.flutter.embedding.engine.FlutterEngine] */
    /* JADX WARN: Type inference failed for: r4v2, types: [io.flutter.embedding.engine.FlutterEngine] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v5, types: [bd0.y0] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object h(Object obj, Continuation continuation) {
        HashSet hashSet = this.f14385k;
        if (obj == null || hashSet.contains(obj)) {
            Log.i(k(), "detach from host " + obj);
        } else {
            Log.w(k(), "detach from an unknown host " + obj);
        }
        kotlin.jvm.internal.m0.a(hashSet).remove(obj);
        if (kotlin.jvm.internal.o.b(this.f14386l, obj)) {
            this.f14386l = null;
        }
        boolean zIsEmpty = hashSet.isEmpty();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zIsEmpty) {
            Object objG = g(continuation);
            return objG == uh5.a.f373049d ? objG : f0Var;
        }
        Log.i(k(), "attached hosts: [" + ph5.n0.e0(hashSet, null, null, null, 0, null, null, 63, null) + ']');
        return f0Var;
    }

    public final void i() {
        for (Object obj : this.f14385k) {
            if (obj instanceof b1) {
                ((b1) obj).Y3(c1.f14237d);
            }
        }
    }

    public final FlutterPlugin j(Class clazz) {
        PluginRegistry plugins;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        FlutterEngine flutterEngine = this.f14379e;
        FlutterPlugin flutterPlugin = (flutterEngine == null || (plugins = flutterEngine.getPlugins()) == null) ? null : plugins.get(clazz);
        if (flutterPlugin instanceof FlutterPlugin) {
            return flutterPlugin;
        }
        return null;
    }

    public final String k() {
        return "MMFlutterInstance#" + this.f14378d;
    }

    public final void l(String routeName, Map map) throws JSONException {
        String strB;
        String plugin = this.f14376b;
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(routeName, "routeName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = new HashMap();
        q1 q1Var = new q1(plugin, "home", routeName, map2);
        r.f14420a.b(q1Var);
        Log.i("MicroMsg.FlutterRouteCreator", "setupRouteInfo, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (map != null) {
            map2.putAll(map);
        }
        q1Var.f14419h = true;
        q0 q0Var = d0.f14241a;
        if (q0Var == null || (strB = q0Var.b()) == null) {
            strB = "";
        }
        q1Var.f14416e = strB;
        HashMap params = q1Var.f14417f;
        kotlin.jvm.internal.o.f(params, "params");
        q0 q0Var2 = d0.f14241a;
        if (q0Var2 != null) {
            q0Var2.a(strB, params);
        }
        FlutterEngine flutterEngine = this.f14379e;
        kotlin.jvm.internal.o.d(flutterEngine);
        FlutterPlugin flutterPlugin = flutterEngine.getPlugins().get(cd0.c.class);
        kotlin.jvm.internal.o.e(flutterPlugin, "null cannot be cast to non-null type com.tencent.mm.flutter.base.navigator.FlutterNavigatorPlugin");
        cd0.c cVar = (cd0.c) flutterPlugin;
        String strB2 = q1Var.b();
        kotlin.jvm.internal.o.f(strB2, "toJsonString(...)");
        Log.i("MicroMsg.FlutterNavigatorPlugin", "onNewRoute: ".concat(strB2));
        FlutterNavigatorCallback flutterNavigatorCallback = cVar.f22940e;
        if (flutterNavigatorCallback != null) {
            flutterNavigatorCallback.onNewRoute(strB2, new cd0.a(cVar, strB2));
        }
    }

    public final Object n(String str, Map map, Continuation continuation) throws Throwable {
        boolean z16 = this.f14381g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            return f0Var;
        }
        if (this.f14379e == null) {
            Object objE = e(str, map, continuation);
            return objE == uh5.a.f373049d ? objE : f0Var;
        }
        l(str, map);
        return f0Var;
    }

    public final void o() {
        cd0.c cVar = (cd0.c) j(cd0.c.class);
        if (cVar == null) {
            cVar = new cd0.c();
            a(ph5.b0.c(cVar));
        }
        q engineGroup = this.f14375a;
        kotlin.jvm.internal.o.g(engineGroup, "engineGroup");
        cVar.f22945m = engineGroup;
        cVar.f22944i = this.f14388n;
    }

    public final void p(cd0.h hVar) {
        if (this.f14379e == null) {
            this.f14389o = hVar;
            return;
        }
        cd0.c cVar = (cd0.c) j(cd0.c.class);
        if (cVar == null) {
            cVar = new cd0.c();
            a(ph5.b0.c(cVar));
        }
        cVar.f22942g = hVar;
    }

    public final boolean q(Context context, Intent intent, Class cls) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (cls == null) {
            cls = r.f14420a.d();
        }
        t tVar = (t) j(t.class);
        if (tVar == null || !c(context, cls, intent, tVar)) {
            return true;
        }
        return !(tVar.f14432d instanceof AppCompatActivity ? ((AppCompatActivity) r3).getLifecycle().b().a(androidx.lifecycle.n.RESUMED) : false);
    }

    public final Object r(Context context, FlutterPageStyle flutterPageStyle, Class cls, Long l16, Continuation continuation) {
        Object objU = u(this, context, flutterPageStyle, cls, l16, null, continuation, 16, null);
        return objU == uh5.a.f373049d ? objU : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(android.content.Context r10, com.tencent.mm.flutter.ui.FlutterPageStyle r11, java.lang.Class r12, java.lang.Long r13, android.os.Bundle r14, kotlin.coroutines.Continuation r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof bd0.k1
            if (r0 == 0) goto L13
            r0 = r15
            bd0.k1 r0 = (bd0.k1) r0
            int r1 = r0.f14327h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14327h = r1
            goto L18
        L13:
            bd0.k1 r0 = new bd0.k1
            r0.<init>(r9, r15)
        L18:
            r7 = r0
            java.lang.Object r15 = r7.f14325f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f14327h
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r10 = r7.f14324e
            android.content.Context r10 = (android.content.Context) r10
            java.lang.Object r11 = r7.f14323d
            bd0.p1 r11 = (bd0.p1) r11
            kotlin.ResultKt.throwOnFailure(r15)
            goto L4f
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            kotlin.ResultKt.throwOnFailure(r15)
            r7.f14323d = r9
            r7.f14324e = r10
            r7.f14327h = r2
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            java.lang.Object r15 = r1.d(r2, r3, r4, r5, r6, r7)
            if (r15 != r0) goto L4e
            return r0
        L4e:
            r11 = r9
        L4f:
            android.content.Intent r15 = (android.content.Intent) r15
            java.lang.String r11 = r11.k()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "startActivity "
            r12.<init>(r13)
            r12.append(r15)
            java.lang.String r12 = r12.toString()
            io.flutter.Log.i(r11, r12)
            if (r15 == 0) goto La1
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r11.add(r15)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/flutter/base/MMFlutterInstance"
            java.lang.String r4 = "showAsActivity"
            java.lang.String r5 = "(Landroid/content/Context;Lcom/tencent/mm/flutter/ui/FlutterPageStyle;Ljava/lang/Class;Ljava/lang/Long;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r6 = "Undefined"
            java.lang.String r7 = "startActivity"
            java.lang.String r8 = "(Landroid/content/Intent;)V"
            r1 = r10
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            r12 = 0
            java.lang.Object r11 = r11.get(r12)
            android.content.Intent r11 = (android.content.Intent) r11
            r10.startActivity(r11)
            java.lang.String r2 = "com/tencent/mm/flutter/base/MMFlutterInstance"
            java.lang.String r3 = "showAsActivity"
            java.lang.String r4 = "(Landroid/content/Context;Lcom/tencent/mm/flutter/ui/FlutterPageStyle;Ljava/lang/Class;Ljava/lang/Long;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "startActivity"
            java.lang.String r7 = "(Landroid/content/Intent;)V"
            r1 = r10
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
        La1:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.t(android.content.Context, com.tencent.mm.flutter.ui.FlutterPageStyle, java.lang.Class, java.lang.Long, android.os.Bundle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(android.content.Context r18, com.tencent.mm.flutter.ui.FlutterPageStyle r19, java.lang.Class r20, java.lang.Long r21, android.os.Bundle r22, int r23, kotlin.coroutines.Continuation r24) {
        /*
            r17 = this;
            r7 = r17
            r0 = r24
            boolean r1 = r0 instanceof bd0.l1
            if (r1 == 0) goto L17
            r1 = r0
            bd0.l1 r1 = (bd0.l1) r1
            int r2 = r1.f14335i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f14335i = r2
            goto L1c
        L17:
            bd0.l1 r1 = new bd0.l1
            r1.<init>(r7, r0)
        L1c:
            r6 = r1
            java.lang.Object r0 = r6.f14333g
            uh5.a r8 = uh5.a.f373049d
            int r1 = r6.f14335i
            r2 = 1
            if (r1 == 0) goto L3f
            if (r1 != r2) goto L37
            int r1 = r6.f14332f
            java.lang.Object r2 = r6.f14331e
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r6.f14330d
            bd0.p1 r3 = (bd0.p1) r3
            kotlin.ResultKt.throwOnFailure(r0)
            r10 = r1
            goto L63
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r0)
            r6.f14330d = r7
            r9 = r18
            r6.f14331e = r9
            r10 = r23
            r6.f14332f = r10
            r6.f14335i = r2
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto L61
            return r8
        L61:
            r3 = r7
            r2 = r9
        L63:
            android.content.Intent r0 = (android.content.Intent) r0
            if (r0 == 0) goto L6a
            r0.addFlags(r10)
        L6a:
            java.lang.String r1 = r3.k()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "startActivity "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            io.flutter.Log.i(r1, r3)
            if (r0 == 0) goto Lc7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            java.util.Collections.reverse(r1)
            java.lang.Object[] r10 = r1.toArray()
            java.lang.String r11 = "com/tencent/mm/flutter/base/MMFlutterInstance"
            java.lang.String r12 = "showAsActivityWithIntentFlag"
            java.lang.String r13 = "(Landroid/content/Context;Lcom/tencent/mm/flutter/ui/FlutterPageStyle;Ljava/lang/Class;Ljava/lang/Long;Landroid/os/Bundle;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r14 = "Undefined"
            java.lang.String r15 = "startActivity"
            java.lang.String r16 = "(Landroid/content/Intent;)V"
            r9 = r2
            ie0.a.d(r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            android.content.Intent r0 = (android.content.Intent) r0
            r2.startActivity(r0)
            java.lang.String r0 = "com/tencent/mm/flutter/base/MMFlutterInstance"
            java.lang.String r1 = "showAsActivityWithIntentFlag"
            java.lang.String r3 = "(Landroid/content/Context;Lcom/tencent/mm/flutter/ui/FlutterPageStyle;Ljava/lang/Class;Ljava/lang/Long;Landroid/os/Bundle;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            r18 = r2
            r19 = r0
            r20 = r1
            r21 = r3
            r22 = r4
            r23 = r5
            r24 = r6
            ie0.a.f(r18, r19, r20, r21, r22, r23, r24)
        Lc7:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.v(android.content.Context, com.tencent.mm.flutter.ui.FlutterPageStyle, java.lang.Class, java.lang.Long, android.os.Bundle, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w(android.view.ViewGroup r22, androidx.lifecycle.o r23, com.tencent.mm.flutter.ui.FlutterPageStyle r24, androidx.appcompat.app.AppCompatActivity r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.p1.w(android.view.ViewGroup, androidx.lifecycle.o, com.tencent.mm.flutter.ui.FlutterPageStyle, androidx.appcompat.app.AppCompatActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
