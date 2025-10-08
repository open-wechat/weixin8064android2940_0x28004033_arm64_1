package androidx.window.layout;

import android.app.Activity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import di5.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.l2;
import oh5.f0;
import vh5.f;
import vh5.l;
import zk5.w;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Landroidx/window/layout/WindowInfoTrackerImpl;", "Landroidx/window/layout/WindowInfoTracker;", "Landroid/app/Activity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lkotlinx/coroutines/flow/j;", "Landroidx/window/layout/WindowLayoutInfo;", "windowLayoutInfo", "Landroidx/window/layout/WindowMetricsCalculator;", "windowMetricsCalculator", "Landroidx/window/layout/WindowMetricsCalculator;", "Landroidx/window/layout/WindowBackend;", "windowBackend", "Landroidx/window/layout/WindowBackend;", "<init>", "(Landroidx/window/layout/WindowMetricsCalculator;Landroidx/window/layout/WindowBackend;)V", "Companion", "window_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes11.dex */
public final class WindowInfoTrackerImpl implements WindowInfoTracker {
    private static final int BUFFER_CAPACITY = 10;
    private final WindowBackend windowBackend;
    private final WindowMetricsCalculator windowMetricsCalculator;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/k;", "Landroidx/window/layout/WindowLayoutInfo;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", l = {54, 55}, m = "invokeSuspend")
    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1 */
    public static final class AnonymousClass1 extends l implements p {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        /* renamed from: invokeSuspend$lambda-0 */
        public static final void m9invokeSuspend$lambda0(w wVar, WindowLayoutInfo info) {
            o.f(info, "info");
            wVar.g(info);
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WindowInfoTrackerImpl.this.new AnonymousClass1(this.$activity, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:60:0x007a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0086 A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #1 {all -> 0x00ad, blocks: (B:58:0x006a, B:62:0x007e, B:64:0x0086), top: B:76:0x006a }] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00a1  */
        /* JADX WARN: Type inference failed for: r1v10, types: [zk5.y] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x009e -> B:76:0x006a). Please report as a decompilation issue!!! */
        @Override // vh5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                uh5.a r0 = uh5.a.f373049d
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3c
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r9.L$2
                zk5.y r1 = (zk5.y) r1
                java.lang.Object r4 = r9.L$1
                f4.a r4 = (f4.a) r4
                java.lang.Object r5 = r9.L$0
                kotlinx.coroutines.flow.k r5 = (kotlinx.coroutines.flow.k) r5
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L39
                r10 = r5
                r5 = r1
                goto L69
            L1e:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L26:
                java.lang.Object r1 = r9.L$2
                zk5.y r1 = (zk5.y) r1
                java.lang.Object r4 = r9.L$1
                f4.a r4 = (f4.a) r4
                java.lang.Object r5 = r9.L$0
                kotlinx.coroutines.flow.k r5 = (kotlinx.coroutines.flow.k) r5
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L39
                r6 = r5
                r5 = r1
                r1 = r9
                goto L7e
            L39:
                r10 = move-exception
                goto Laf
            L3c:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.k r10 = (kotlinx.coroutines.flow.k) r10
                zk5.u r1 = zk5.u.DROP_OLDEST
                r4 = 4
                r5 = 10
                r6 = 0
                zk5.w r1 = zk5.z.a(r5, r1, r6, r4, r6)
                androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1$$a r4 = new androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1$$a
                r4.<init>()
                androidx.window.layout.WindowInfoTrackerImpl r5 = androidx.window.layout.WindowInfoTrackerImpl.this
                androidx.window.layout.WindowBackend r5 = androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(r5)
                android.app.Activity r6 = r9.$activity
                c5.e$$a r7 = new c5.e$$a
                r7.<init>()
                r5.registerLayoutChangeCallback(r6, r7, r4)
                zk5.k r1 = (zk5.k) r1     // Catch: java.lang.Throwable -> L39
                zk5.a r5 = new zk5.a     // Catch: java.lang.Throwable -> L39
                r5.<init>(r1)     // Catch: java.lang.Throwable -> L39
            L69:
                r1 = r9
            L6a:
                r1.L$0 = r10     // Catch: java.lang.Throwable -> Lad
                r1.L$1 = r4     // Catch: java.lang.Throwable -> Lad
                r1.L$2 = r5     // Catch: java.lang.Throwable -> Lad
                r1.label = r3     // Catch: java.lang.Throwable -> Lad
                zk5.a r5 = (zk5.a) r5     // Catch: java.lang.Throwable -> Lad
                java.lang.Object r6 = r5.a(r1)     // Catch: java.lang.Throwable -> Lad
                if (r6 != r0) goto L7b
                return r0
            L7b:
                r8 = r6
                r6 = r10
                r10 = r8
            L7e:
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lad
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lad
                if (r10 == 0) goto La1
                r10 = r5
                zk5.a r10 = (zk5.a) r10     // Catch: java.lang.Throwable -> Lad
                java.lang.Object r5 = r10.b()     // Catch: java.lang.Throwable -> Lad
                androidx.window.layout.WindowLayoutInfo r5 = (androidx.window.layout.WindowLayoutInfo) r5     // Catch: java.lang.Throwable -> Lad
                r1.L$0 = r6     // Catch: java.lang.Throwable -> Lad
                r1.L$1 = r4     // Catch: java.lang.Throwable -> Lad
                r1.L$2 = r10     // Catch: java.lang.Throwable -> Lad
                r1.label = r2     // Catch: java.lang.Throwable -> Lad
                java.lang.Object r5 = r6.emit(r5, r1)     // Catch: java.lang.Throwable -> Lad
                if (r5 != r0) goto L9e
                return r0
            L9e:
                r5 = r10
                r10 = r6
                goto L6a
            La1:
                androidx.window.layout.WindowInfoTrackerImpl r10 = androidx.window.layout.WindowInfoTrackerImpl.this
                androidx.window.layout.WindowBackend r10 = androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(r10)
                r10.unregisterLayoutChangeCallback(r4)
                oh5.f0 r10 = oh5.f0.f319900a
                return r10
            Lad:
                r10 = move-exception
                goto Lb0
            Laf:
                r1 = r9
            Lb0:
                androidx.window.layout.WindowInfoTrackerImpl r0 = androidx.window.layout.WindowInfoTrackerImpl.this
                androidx.window.layout.WindowBackend r0 = androidx.window.layout.WindowInfoTrackerImpl.access$getWindowBackend$p(r0)
                r0.unregisterLayoutChangeCallback(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.WindowInfoTrackerImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // di5.p
        public final Object invoke(k kVar, Continuation<? super f0> continuation) {
            return ((AnonymousClass1) create(kVar, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    public WindowInfoTrackerImpl(WindowMetricsCalculator windowMetricsCalculator, WindowBackend windowBackend) {
        o.g(windowMetricsCalculator, "windowMetricsCalculator");
        o.g(windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public j windowLayoutInfo(Activity activity) {
        o.g(activity, "activity");
        return new l2(new AnonymousClass1(activity, null));
    }
}
