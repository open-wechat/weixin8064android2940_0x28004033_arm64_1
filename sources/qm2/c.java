package qm2;

import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f338082a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f338083b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f338084c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f338085d;

    public c(di5.l lVar, h0 h0Var, Object obj, c0 c0Var) {
        this.f338082a = lVar;
        this.f338083b = h0Var;
        this.f338084c = obj;
        this.f338085d = c0Var;
    }

    @Override // qm2.n
    public void a(String mediaId, o result) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(result, "result");
        this.f338083b.f292782d = result;
        Object obj = this.f338084c;
        c0 c0Var = this.f338085d;
        synchronized (obj) {
            c0Var.f292771d = true;
            obj.notifyAll();
        }
    }

    @Override // qm2.n
    public void b(String mediaId, float f16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f338082a.invoke(Float.valueOf(f16));
    }
}
