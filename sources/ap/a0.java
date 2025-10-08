package ap;

import com.tencent.mm.vfs.w6;
import rd5.t0;

/* loaded from: classes2.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f8326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f8327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f8328h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.q f8329i;

    public a0(String str, int i16, di5.l lVar, androidx.lifecycle.y yVar, kotlin.jvm.internal.f0 f0Var, di5.q qVar) {
        this.f8324d = str;
        this.f8325e = i16;
        this.f8326f = lVar;
        this.f8327g = yVar;
        this.f8328h = f0Var;
        this.f8329i = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strQ = w6.q(this.f8324d);
        int iL = (int) w6.l(this.f8324d);
        ((t0) t0.f344539d).B(new z(strQ, iL, this.f8324d, this.f8325e, this.f8326f, this.f8327g, this.f8328h, this.f8329i));
    }
}
