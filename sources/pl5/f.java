package pl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class f implements rl5.c {

    /* renamed from: a, reason: collision with root package name */
    public final rl5.h f328462a;

    /* renamed from: b, reason: collision with root package name */
    public final bm5.f0 f328463b;

    /* renamed from: c, reason: collision with root package name */
    public final bm5.f0 f328464c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f328465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f328466e;

    public f(j jVar, rl5.h hVar) {
        this.f328466e = jVar;
        this.f328462a = hVar;
        bm5.f0 f0VarD = hVar.d(1);
        this.f328463b = f0VarD;
        this.f328464c = new e(this, f0VarD, jVar, hVar);
    }

    public void a() throws IOException {
        synchronized (this.f328466e) {
            if (this.f328465d) {
                return;
            }
            this.f328465d = true;
            this.f328466e.getClass();
            ql5.e.c(this.f328463b);
            try {
                this.f328462a.a();
            } catch (IOException unused) {
            }
        }
    }
}
