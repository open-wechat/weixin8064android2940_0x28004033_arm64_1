package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y8 extends ao0.p {
    public final androidx.lifecycle.g0 A;
    public volatile b7 B;
    public final androidx.lifecycle.j0 C;
    public final androidx.lifecycle.g0 D;
    public final androidx.lifecycle.j0 E;
    public final androidx.lifecycle.g0 F;
    public volatile PlaybackSession G;
    public MJTimeRange H;
    public int I;

    /* renamed from: J */
    public volatile Timeline f348520J;
    public volatile kotlinx.coroutines.e1 K;
    public volatile Queue L;
    public volatile kotlinx.coroutines.e1 M;
    public volatile Queue N;
    public final ReentrantLock P;
    public final ReentrantLock Q;
    public boolean R;
    public MJTime S;

    /* renamed from: w */
    public final oh5.g f348521w;

    /* renamed from: x */
    public final th5.l f348522x;

    /* renamed from: y */
    public final th5.l f348523y;

    /* renamed from: z */
    public final androidx.lifecycle.j0 f348524z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348521w = oh5.h.a(new z7(this));
        Object objA = kotlinx.coroutines.r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        this.f348522x = ((kotlinx.coroutines.b3) objA).plus(o0Var.y(1));
        this.f348523y = ((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(o0Var.y(1));
        b7 b7Var = b7.f347806e;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(b7Var);
        this.f348524z = j0Var;
        this.A = j0Var;
        this.B = b7Var;
        MJTime InvalidTime = MJTime.InvalidTime;
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0(InvalidTime);
        this.C = j0Var2;
        this.D = j0Var2;
        androidx.lifecycle.j0 j0Var3 = new androidx.lifecycle.j0();
        this.E = j0Var3;
        this.F = j0Var3;
        this.H = MJTimeRange.PositiveInfiniteTimeRange;
        this.I = -1;
        this.L = new LinkedList();
        this.N = new LinkedList();
        this.P = new ReentrantLock();
        this.Q = new ReentrantLock();
        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        this.S = InvalidTime;
    }

    public static Object T3(y8 y8Var, Timeline timeline, MJTime InvalidTime, boolean z16, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            timeline = null;
        }
        Timeline timeline2 = timeline;
        if ((i16 & 2) != 0) {
            InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        }
        MJTime mJTime = InvalidTime;
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        y8Var.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new o7(y8Var, timeline2, mJTime, z16, null), continuation);
    }

    public static Object i4(y8 y8Var, boolean z16, MJTime mJTime, int i16, boolean z17, MJTimeRange mJTimeRange, Continuation continuation, int i17, Object obj) {
        MJTime mJTime2;
        boolean z18 = (i17 & 1) != 0 ? true : z16;
        if ((i17 & 2) != 0) {
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            mJTime2 = InvalidTime;
        } else {
            mJTime2 = mJTime;
        }
        int i18 = (i17 & 4) != 0 ? Integer.MAX_VALUE : i16;
        boolean z19 = (i17 & 8) != 0 ? true : z17;
        MJTimeRange mJTimeRange2 = (i17 & 16) != 0 ? null : mJTimeRange;
        y8Var.getClass();
        return kotlinx.coroutines.l.g(y8Var.f348523y, new v8(z18, y8Var, mJTime2, i18, mJTimeRange2, z19, null), continuation);
    }

    public static Object k4(y8 y8Var, boolean z16, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        y8Var.getClass();
        return kotlinx.coroutines.l.g(y8Var.f348523y, new x8(y8Var, z16, null), continuation);
    }

    public final void O3(kotlinx.coroutines.e1 e1Var) {
        synchronized (this.Q) {
            if (this.M != null) {
                ((LinkedList) this.N).clear();
                ((LinkedList) this.N).add(e1Var);
            } else {
                this.M = e1Var;
                kotlinx.coroutines.l.d(getMainScope(), null, null, new d7(this, null), 3, null);
            }
        }
    }

    public final Object P3(ClipSegment clipSegment, cp0.t6 t6Var, Continuation continuation) {
        return kotlinx.coroutines.l.g(this.f348523y, new h7(this, clipSegment, t6Var, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(android.view.SurfaceView r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof rq0.i7
            if (r0 == 0) goto L13
            r0 = r8
            rq0.i7 r0 = (rq0.i7) r0
            int r1 = r0.f348031h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f348031h = r1
            goto L18
        L13:
            rq0.i7 r0 = new rq0.i7
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f348029f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348031h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L64
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.f348028e
            android.view.SurfaceView r7 = (android.view.SurfaceView) r7
            java.lang.Object r2 = r0.f348027d
            rq0.y8 r2 = (rq0.y8) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f348027d = r6
            r0.f348028e = r7
            r0.f348031h = r4
            java.lang.Object r8 = r6.V3(r0)
            if (r8 != r1) goto L4e
            return r1
        L4e:
            r2 = r6
        L4f:
            th5.l r8 = r2.f348523y
            rq0.k7 r4 = new rq0.k7
            r5 = 0
            r4.<init>(r2, r7, r5)
            r0.f348027d = r5
            r0.f348028e = r5
            r0.f348031h = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r4, r0)
            if (r8 != r1) goto L64
            return r1
        L64:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.y8.Q3(android.view.SurfaceView, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean R3(MJTime time, boolean z16) {
        kotlin.jvm.internal.o.g(time, "time");
        O3(kotlinx.coroutines.l.a(getMainScope(), this.f348523y, kotlinx.coroutines.z0.LAZY, new m7(this, time, z16, null)));
        return true;
    }

    public final boolean S3() {
        Timeline timeline = this.f348520J;
        if (timeline == null) {
            return false;
        }
        kotlinx.coroutines.x0 mainScope = getMainScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.e1 e1VarA = kotlinx.coroutines.l.a(mainScope, kotlinx.coroutines.internal.b0.f293133a, kotlinx.coroutines.z0.LAZY, new n7(timeline, this, null));
        synchronized (this.P) {
            if (this.K != null) {
                ((LinkedList) this.L).clear();
                ((LinkedList) this.L).add(e1VarA);
            } else {
                this.K = e1VarA;
                kotlinx.coroutines.l.d(getMainScope(), null, null, new c7(this, null), 3, null);
            }
        }
        return true;
    }

    public final Object U3(Continuation continuation) {
        return kotlinx.coroutines.l.g(this.f348523y, new s7(this, null), continuation);
    }

    public final Object V3(Continuation continuation) {
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new t7(null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object W3(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof rq0.u7
            if (r0 == 0) goto L13
            r0 = r7
            rq0.u7 r0 = (rq0.u7) r0
            int r1 = r0.f348382g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f348382g = r1
            goto L18
        L13:
            rq0.u7 r0 = new rq0.u7
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f348380e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348382g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L83
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            java.lang.Object r2 = r0.f348379d
            rq0.y8 r2 = (rq0.y8) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.locks.ReentrantLock r7 = r6.P
            monitor-enter(r7)
            kotlinx.coroutines.e1 r2 = r6.K     // Catch: java.lang.Throwable -> L95
            if (r2 != 0) goto L48
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L95
            monitor-exit(r7)
            return r0
        L48:
            monitor-exit(r7)
            r0.f348379d = r6
            r0.f348382g = r4
            java.lang.Object r7 = r2.f(r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            r2 = r6
        L55:
            java.util.concurrent.locks.ReentrantLock r7 = r2.P
            monitor-enter(r7)
            r4 = 0
            java.util.Queue r5 = r2.L     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            if (r5 == 0) goto L63
            r5 = r4
            goto L6d
        L63:
            java.util.Queue r5 = r2.L     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.util.LinkedList r5 = (java.util.LinkedList) r5     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.Object r5 = r5.remove()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            kotlinx.coroutines.e1 r5 = (kotlinx.coroutines.e1) r5     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
        L6d:
            r2.K = r5     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            kotlinx.coroutines.e1 r5 = r2.K     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            if (r5 != 0) goto L77
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            monitor-exit(r7)
            return r0
        L77:
            monitor-exit(r7)
            r0.f348379d = r4
            r0.f348382g = r3
            java.lang.Object r7 = r2.W3(r0)
            if (r7 != r1) goto L83
            return r1
        L83:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        L86:
            r0 = move-exception
            goto L8a
        L88:
            r0 = move-exception
            goto L93
        L8a:
            r0.getMessage()     // Catch: java.lang.Throwable -> L88
            r2.K = r4     // Catch: java.lang.Throwable -> L88
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L88
            monitor-exit(r7)
            return r0
        L93:
            monitor-exit(r7)
            throw r0
        L95:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.y8.W3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object X3(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof rq0.v7
            if (r0 == 0) goto L13
            r0 = r7
            rq0.v7 r0 = (rq0.v7) r0
            int r1 = r0.f348428g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f348428g = r1
            goto L18
        L13:
            rq0.v7 r0 = new rq0.v7
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f348426e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f348428g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L83
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            java.lang.Object r2 = r0.f348425d
            rq0.y8 r2 = (rq0.y8) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.locks.ReentrantLock r7 = r6.Q
            monitor-enter(r7)
            kotlinx.coroutines.e1 r2 = r6.M     // Catch: java.lang.Throwable -> L94
            if (r2 != 0) goto L48
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L94
            monitor-exit(r7)
            return r0
        L48:
            monitor-exit(r7)
            r0.f348425d = r6
            r0.f348428g = r4
            java.lang.Object r7 = r2.f(r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            r2 = r6
        L55:
            java.util.concurrent.locks.ReentrantLock r7 = r2.Q
            monitor-enter(r7)
            r4 = 0
            java.util.Queue r5 = r2.N     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            if (r5 == 0) goto L63
            r5 = r4
            goto L6d
        L63:
            java.util.Queue r5 = r2.N     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            java.util.LinkedList r5 = (java.util.LinkedList) r5     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            java.lang.Object r5 = r5.remove()     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            kotlinx.coroutines.e1 r5 = (kotlinx.coroutines.e1) r5     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
        L6d:
            r2.M = r5     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            kotlinx.coroutines.e1 r5 = r2.M     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            if (r5 != 0) goto L77
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            monitor-exit(r7)
            return r0
        L77:
            monitor-exit(r7)
            r0.f348425d = r4
            r0.f348428g = r3
            java.lang.Object r7 = r2.X3(r0)
            if (r7 != r1) goto L83
            return r1
        L83:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        L86:
            r0 = move-exception
            goto L92
        L88:
            r0 = move-exception
            r2.M = r4     // Catch: java.lang.Throwable -> L86
            r0.getMessage()     // Catch: java.lang.Throwable -> L86
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L86
            monitor-exit(r7)
            return r0
        L92:
            monitor-exit(r7)
            throw r0
        L94:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.y8.X3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MJTime Y3() {
        ao0.w wVar = (ao0.w) this.F.getValue();
        if (wVar != null) {
            return wVar;
        }
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        return ZeroTime;
    }

    public final MJTime a4() {
        ao0.w wVar = (ao0.w) this.F.getValue();
        if (wVar != null) {
            return wVar;
        }
        MJTime InvalidTime = MJTime.InvalidTime;
        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        return InvalidTime;
    }

    public final PlaybackSession b4() {
        if (((c5) ((oh5.n) this.f348521w).getValue()).f347832w == p1.f348237h) {
            return this.G;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.model.time.MJTime c4() {
        /*
            r8 = this;
            com.tencent.maas.moviecomposing.Timeline r0 = r8.f348520J
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L67
            com.tencent.maas.moviecomposing.Storyline r0 = r0.f29855a
            if (r0 == 0) goto L67
            com.tencent.maas.moviecomposing.segments.Segment[] r0 = r0.l()
            if (r0 == 0) goto L67
            int r4 = r0.length
            if (r4 != 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r3
        L17:
            if (r4 == 0) goto L1b
            r4 = r1
            goto L5e
        L1b:
            r4 = r0[r3]
            com.tencent.maas.model.time.MJTimeRange r4 = r4.B()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            long r4 = r4.getFlicks()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            ji5.k r5 = new ji5.k
            int r6 = r0.length
            int r6 = r6 + (-1)
            r5.<init>(r2, r6)
            ph5.x0 r5 = r5.iterator()
        L39:
            r6 = r5
            ji5.j r6 = (ji5.j) r6
            boolean r6 = r6.f280347f
            if (r6 == 0) goto L5e
            int r6 = r5.b()
            r6 = r0[r6]
            com.tencent.maas.model.time.MJTimeRange r6 = r6.B()
            com.tencent.maas.model.time.MJTime r6 = r6.getEndTime()
            long r6 = r6.getFlicks()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            int r7 = r4.compareTo(r6)
            if (r7 >= 0) goto L39
            r4 = r6
            goto L39
        L5e:
            java.lang.Long r4 = (java.lang.Long) r4
            if (r4 == 0) goto L67
            long r4 = r4.longValue()
            goto L69
        L67:
            r4 = 0
        L69:
            com.tencent.maas.moviecomposing.Timeline r0 = r8.f348520J
            if (r0 == 0) goto L7c
            com.tencent.maas.model.time.MJTime r0 = r0.l()
            if (r0 == 0) goto L7c
            com.tencent.maas.model.time.MJTime r1 = new com.tencent.maas.model.time.MJTime
            r1.<init>(r4)
            com.tencent.maas.model.time.MJTime r1 = ao0.v.b(r0, r1)
        L7c:
            if (r1 == 0) goto L85
            boolean r0 = r1.isValid()
            if (r0 != r2) goto L85
            goto L86
        L85:
            r2 = r3
        L86:
            if (r2 == 0) goto L89
            return r1
        L89:
            if (r1 != 0) goto L92
            com.tencent.maas.model.time.MJTime r1 = com.tencent.maas.model.time.MJTime.InvalidTime
            java.lang.String r0 = "InvalidTime"
            kotlin.jvm.internal.o.f(r1, r0)
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.y8.c4():com.tencent.maas.model.time.MJTime");
    }

    public final boolean d4() {
        return this.B == b7.f347809h;
    }

    public final boolean e4() {
        return this.B == b7.f347808g || this.B == b7.f347810i;
    }

    public final void f4() {
        MJTime mJTimeC4 = c4();
        if (mJTimeC4.isValid()) {
            this.C.postValue(mJTimeC4);
        }
    }

    public final void g4(MJTimeRange range, boolean z16) {
        kotlin.jvm.internal.o.g(range, "range");
        boolean z17 = !kotlin.jvm.internal.o.b(this.H, range);
        this.H = range;
        if (z17 && this.B == b7.f347809h && z16) {
            kotlinx.coroutines.l.d(getMainScope(), this.f348523y, null, new o8(this, range, null), 2, null);
        }
    }

    public final boolean h4(MJTime time, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(time, "time");
        O3(kotlinx.coroutines.l.a(getMainScope(), this.f348523y, kotlinx.coroutines.z0.LAZY, new q8(this, time, j16, z16, null)));
        return true;
    }

    public final Object j4(Continuation continuation) {
        Object objK4;
        return (e4() || (objK4 = k4(this, false, continuation, 1, null)) != uh5.a.f373049d) ? oh5.f0.f319900a : objK4;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        ((LinkedList) this.L).clear();
        ((LinkedList) this.N).clear();
        kotlinx.coroutines.u2.c(this.f348522x, null, 1, null);
        kotlinx.coroutines.u2.c(this.f348523y, null, 1, null);
        super.onCleared();
    }
}
