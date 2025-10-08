package androidx.work;

import android.content.Context;
import e6.m;
import f6.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ma.a;
import t5.i;
import t5.j;
import t5.k;
import t5.u;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes11.dex */
public abstract class CoroutineWorker extends ListenableWorker {

    /* renamed from: i, reason: collision with root package name */
    public final b0 f8137i;

    /* renamed from: m, reason: collision with root package name */
    public final m f8138m;

    /* renamed from: n, reason: collision with root package name */
    public final o0 f8139n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        o.g(appContext, "appContext");
        o.g(params, "params");
        this.f8137i = u2.a(null, 1, null);
        m mVar = new m();
        this.f8138m = mVar;
        mVar.addListener(new i(this), ((c) this.f8141e.f8150d).f226058a);
        this.f8139n = p1.f293214a;
    }

    @Override // androidx.work.ListenableWorker
    public final a b() {
        b0 b0VarA = u2.a(null, 1, null);
        x0 x0VarA = y0.a(this.f8139n.plus(b0VarA));
        u uVar = new u(b0VarA, null, 2, null);
        l.d(x0VarA, null, null, new j(uVar, this, null), 3, null);
        return uVar;
    }

    @Override // androidx.work.ListenableWorker
    public final void d() {
        this.f8138m.cancel(false);
    }

    @Override // androidx.work.ListenableWorker
    public final a e() {
        l.d(y0.a(this.f8139n.plus(this.f8137i)), null, null, new k(this, null), 3, null);
        return this.f8138m;
    }

    public abstract Object h(Continuation continuation);
}
