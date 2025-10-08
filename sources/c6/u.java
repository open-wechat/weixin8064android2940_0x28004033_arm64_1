package c6;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class u implements r {

    /* renamed from: a, reason: collision with root package name */
    public final e5.q f19736a;

    /* renamed from: b, reason: collision with root package name */
    public final e5.w f19737b;

    /* renamed from: c, reason: collision with root package name */
    public final e5.w f19738c;

    public u(e5.q qVar) {
        this.f19736a = qVar;
        new AtomicBoolean(false);
        this.f19737b = new s(this, qVar);
        this.f19738c = new t(this, qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(String str) {
        e5.q qVar = this.f19736a;
        qVar.b();
        e5.w wVar = this.f19737b;
        i5.i iVarA = wVar.a();
        if (str == null) {
            ((j5.h) iVarA).bindNull(1);
        } else {
            ((j5.h) iVarA).bindString(1, str);
        }
        qVar.c();
        try {
            j5.i iVar = (j5.i) iVarA;
            iVar.a();
            qVar.h();
            qVar.f();
            wVar.c(iVar);
        } catch (Throwable th6) {
            qVar.f();
            wVar.c(iVarA);
            throw th6;
        }
    }
}
