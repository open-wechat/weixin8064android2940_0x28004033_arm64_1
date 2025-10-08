package bd0;

import android.content.Context;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.MMFlutterEngineGroup;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: s */
    public static int f14391s;

    /* renamed from: t */
    public static int f14392t;

    /* renamed from: u */
    public static int f14393u;

    /* renamed from: a */
    public final Context f14394a;

    /* renamed from: b */
    public final String[] f14395b;

    /* renamed from: c */
    public final q2 f14396c;

    /* renamed from: d */
    public MMFlutterEngineGroup f14397d;

    /* renamed from: e */
    public FlutterEngine f14398e;

    /* renamed from: f */
    public String f14399f;

    /* renamed from: g */
    public final LinkedList f14400g;

    /* renamed from: h */
    public final LinkedList f14401h;

    /* renamed from: i */
    public final String f14402i;

    /* renamed from: j */
    public final q2 f14403j;

    /* renamed from: k */
    public boolean f14404k;

    /* renamed from: l */
    public final w f14405l;

    /* renamed from: m */
    public final z f14406m;

    /* renamed from: n */
    public final HashSet f14407n;

    /* renamed from: o */
    public a f14408o;

    /* renamed from: p */
    public final long f14409p;

    /* renamed from: q */
    public di5.l f14410q;

    /* renamed from: r */
    public di5.l f14411r;

    public q(Context context, String[] dartVmArgs, q2 q2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dartVmArgs, "dartVmArgs");
        this.f14394a = context;
        this.f14395b = dartVmArgs;
        this.f14396c = q2Var;
        this.f14400g = new LinkedList();
        this.f14401h = new LinkedList();
        this.f14402i = String.valueOf(hashCode());
        this.f14404k = true;
        this.f14405l = new w();
        this.f14406m = new z();
        this.f14407n = new HashSet();
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
        Log.i("MicroMsg.CachedFlutterEngineGroup", "init: " + this);
        this.f14409p = System.currentTimeMillis();
        this.f14403j = kotlinx.coroutines.l.d(x0VarA, null, null, new h(this, null), 3, null);
        f14391s++;
    }

    public final oh5.f0 a(Object ref) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(ref, "ref");
        synchronized (this.f14407n) {
            Log.i("MicroMsg.CachedFlutterEngineGroup", "addRef:" + ref);
            this.f14407n.add(ref);
            di5.l lVar = this.f14410q;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(this.f14407n.size()));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
        }
        return f0Var;
    }

    public final Object b(Continuation continuation) {
        Object objS;
        q2 q2Var = this.f14403j;
        boolean z16 = false;
        if (q2Var != null && ((kotlinx.coroutines.a) q2Var).a()) {
            z16 = true;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            Log.i("MicroMsg.CachedFlutterEngineGroup", "await initJob");
            if (q2Var != null && (objS = ((b3) q2Var).S(continuation)) == uh5.a.f373049d) {
                return objS;
            }
        }
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(android.content.Context r5, io.flutter.embedding.engine.dart.DartExecutor.DartEntrypoint r6, java.lang.String r7, boolean r8, java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof bd0.c
            if (r0 == 0) goto L13
            r0 = r10
            bd0.c r0 = (bd0.c) r0
            int r1 = r0.f14228o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14228o = r1
            goto L18
        L13:
            bd0.c r0 = new bd0.c
            r0.<init>(r4, r10)
        L18:
            java.lang.Object r10 = r0.f14226m
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f14228o
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            boolean r8 = r0.f14225i
            java.lang.Object r5 = r0.f14224h
            r9 = r5
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r5 = r0.f14223g
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.f14222f
            r6 = r5
            io.flutter.embedding.engine.dart.DartExecutor$DartEntrypoint r6 = (io.flutter.embedding.engine.dart.DartExecutor.DartEntrypoint) r6
            java.lang.Object r5 = r0.f14221e
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Object r0 = r0.f14220d
            bd0.q r0 = (bd0.q) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L61
        L40:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L48:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.f14220d = r4
            r0.f14221e = r5
            r0.f14222f = r6
            r0.f14223g = r7
            r0.f14224h = r9
            r0.f14225i = r8
            r0.f14228o = r3
            java.lang.Object r10 = r4.b(r0)
            if (r10 != r1) goto L60
            return r1
        L60:
            r0 = r4
        L61:
            io.flutter.embedding.engine.MMFlutterEngineGroup r10 = r0.e()
            io.flutter.embedding.engine.FlutterEngineGroup$Options r1 = new io.flutter.embedding.engine.FlutterEngineGroup$Options
            r1.<init>(r5)
            io.flutter.embedding.engine.FlutterEngineGroup$Options r5 = r1.setDartEntrypoint(r6)
            io.flutter.embedding.engine.FlutterEngineGroup$Options r5 = r5.setInitialRoute(r7)
            io.flutter.embedding.engine.FlutterEngineGroup$Options r5 = r5.setAutomaticallyRegisterPlugins(r8)
            io.flutter.embedding.engine.FlutterEngineGroup$Options r5 = r5.setDartEntrypointArgs(r9)
            java.lang.String r6 = "setDartEntrypointArgs(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            io.flutter.embedding.engine.FlutterEngine r5 = r10.createAndRunEngine(r5)
            int r6 = bd0.q.f14393u
            int r6 = r6 + r3
            bd0.q.f14393u = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "create engine "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "MicroMsg.CachedFlutterEngineGroup"
            io.flutter.Log.i(r7, r6)
            r0.a(r5)
            bd0.u r6 = new bd0.u
            java.lang.String r7 = "liteapp"
            r6.<init>(r5, r7)
            java.util.LinkedList r7 = r0.f14401h
            r7.add(r6)
            bd0.d r7 = new bd0.d
            r7.<init>(r5, r0, r6)
            r5.addEngineLifecycleListener(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.q.c(android.content.Context, io.flutter.embedding.engine.dart.DartExecutor$DartEntrypoint, java.lang.String, boolean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.q.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MMFlutterEngineGroup e() {
        MMFlutterEngineGroup mMFlutterEngineGroup = this.f14397d;
        if (mMFlutterEngineGroup != null) {
            kotlin.jvm.internal.o.d(mMFlutterEngineGroup);
            return mMFlutterEngineGroup;
        }
        throw new RuntimeException(this + " group is not initialized!");
    }

    public final int f() {
        List<FlutterEngine> activeEngines;
        MMFlutterEngineGroup mMFlutterEngineGroup = this.f14397d;
        if (mMFlutterEngineGroup == null || (activeEngines = mMFlutterEngineGroup.getActiveEngines()) == null) {
            return 0;
        }
        return activeEngines.size();
    }

    public final int g() {
        int size;
        synchronized (this.f14407n) {
            size = this.f14407n.size();
        }
        return size;
    }

    public final oh5.f0 h(Object ref) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(ref, "ref");
        synchronized (this.f14407n) {
            Log.i("MicroMsg.CachedFlutterEngineGroup", "removeRef:" + ref);
            this.f14407n.remove(ref);
            di5.l lVar = this.f14410q;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(this.f14407n.size()));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
        }
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(bd0.q1 r27, boolean r28, boolean r29, boolean r30, di5.l r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.q.i(bd0.q1, boolean, boolean, boolean, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
