package wr0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes6.dex */
public abstract class n {

    /* renamed from: a */
    public final p f416748a;

    /* renamed from: b */
    public final List f416749b;

    /* renamed from: c */
    public final di5.l f416750c;

    /* renamed from: d */
    public volatile e f416751d;

    /* renamed from: e */
    public final x0 f416752e;

    /* renamed from: f */
    public volatile d f416753f;

    /* renamed from: g */
    public volatile q2 f416754g;

    /* renamed from: h */
    public volatile q2 f416755h;

    /* renamed from: i */
    public final di5.a f416756i;

    /* renamed from: j */
    public final Object f416757j;

    /* renamed from: k */
    public di5.l f416758k;

    /* renamed from: l */
    public final q0 f416759l;

    public n(p scene, List cndUrls, xk5.a aVar, di5.l rawCompletionCallback, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(cndUrls, "cndUrls");
        kotlin.jvm.internal.o.g(rawCompletionCallback, "rawCompletionCallback");
        this.f416748a = scene;
        this.f416749b = cndUrls;
        this.f416750c = rawCompletionCallback;
        this.f416751d = e.f416723d;
        this.f416752e = y0.a(p1.f293216c.y(1).plus(r3.a(null, 1, null)));
        this.f416757j = new Object();
        this.f416756i = new b(new WeakReference(this));
        int i16 = q0.J0;
        this.f416759l = new k(p0.f293213d, this);
        this.f416758k = new c(this);
    }

    public static final void a(n nVar, String str, d dVar, boolean z16) {
        boolean z17;
        Objects.toString(nVar.f416751d);
        if (nVar.f416751d != e.f416726g) {
            m2.s("MicroMsg.AIGC.AIMediaGeneratePollingTask", "tryQueryResult - state is not WAITING_NEXT_QUERY, but " + nVar.f416751d, null);
            return;
        }
        if (dVar != null) {
            dVar.toString();
            int i16 = dVar.f416719a;
            if (i16 <= dVar.f416722d) {
                dVar.f416719a = i16 + 1;
                z17 = true;
            } else {
                z17 = false;
            }
            if (!z17) {
                return;
            }
        }
        Object value = ((Result) kotlinx.coroutines.l.f(null, new f(nVar, str, dVar, null), 1, null)).getValue();
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(value);
        if (thM314exceptionOrNullimpl != null) {
            nVar.f(thM314exceptionOrNullimpl);
            return;
        }
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        List list = (List) value;
        if (list == null || list.isEmpty()) {
            if (z16) {
                if (dVar == null) {
                    m2.e("MicroMsg.AIGC.AIMediaGeneratePollingTask", "tryQueryResult - queryState is null", null);
                    return;
                } else {
                    nVar.f416754g = kotlinx.coroutines.l.d(nVar.f416752e, nVar.f416759l, null, new j(new h(dVar, nVar, null), null), 2, null);
                    return;
                }
            }
            return;
        }
        synchronized (nVar.f416757j) {
            Objects.toString(nVar.f416751d);
            nVar.d();
            di5.l lVar = nVar.f416758k;
            if (lVar == null) {
                return;
            }
            nVar.f416751d = e.f416729m;
            nVar.b();
            ((c) lVar).invoke(new x(str, list));
            nVar.f416758k = null;
        }
    }

    public final void b() {
        try {
            Result.Companion companion = Result.INSTANCE;
            q2 q2Var = this.f416754g;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f416754g = null;
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public abstract void c();

    public final void d() {
        try {
            Result.Companion companion = Result.INSTANCE;
            q2 q2Var = this.f416755h;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f416755h = null;
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public abstract Object e(String str, d dVar, Continuation continuation);

    public final void f(Throwable normalException) {
        vr0.e eVar;
        vr0.e eVar2;
        synchronized (this.f416757j) {
            Objects.toString(this.f416751d);
            Objects.toString(normalException);
            d();
            di5.l lVar = this.f416758k;
            if (lVar == null) {
                return;
            }
            b();
            this.f416751d = e.f416728i;
            b();
            kotlin.jvm.internal.o.g(normalException, "normalException");
            if (normalException instanceof vr0.e) {
                eVar2 = (vr0.e) normalException;
            } else {
                if (normalException instanceof CancellationException) {
                    String message = normalException.getMessage();
                    if (message == null) {
                        message = "Cancel";
                    }
                    eVar = new vr0.e(-6, message);
                } else {
                    String message2 = normalException.getMessage();
                    if (message2 == null) {
                        message2 = "Unknown error";
                    }
                    eVar = new vr0.e(-1000, message2);
                }
                eVar2 = eVar;
            }
            lVar.invoke(new w(eVar2));
            this.f416758k = null;
        }
    }

    public abstract Object g(List list, Continuation continuation);
}
