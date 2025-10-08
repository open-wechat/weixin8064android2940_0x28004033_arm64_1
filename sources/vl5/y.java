package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class y extends ql5.b implements b0 {

    /* renamed from: e, reason: collision with root package name */
    public final c0 f384549e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f384550f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, c0 c0Var) {
        super("OkHttp %s", zVar.f384554g);
        this.f384550f = zVar;
        this.f384549e = c0Var;
    }

    @Override // ql5.b
    public void a() throws Throwable {
        b bVar;
        z zVar = this.f384550f;
        c0 c0Var = this.f384549e;
        b bVar2 = b.INTERNAL_ERROR;
        try {
            try {
                c0Var.c(this);
                while (c0Var.b(false, this)) {
                }
                bVar = b.NO_ERROR;
            } catch (IOException unused) {
                bVar = bVar2;
            } catch (Throwable th6) {
                th = th6;
                bVar = bVar2;
                try {
                    zVar.a(bVar, bVar2);
                } catch (IOException unused2) {
                }
                ql5.e.c(c0Var);
                throw th;
            }
            try {
                bVar2 = b.CANCEL;
                zVar.a(bVar, bVar2);
            } catch (IOException unused3) {
                bVar2 = b.PROTOCOL_ERROR;
                zVar.a(bVar2, bVar2);
                ql5.e.c(c0Var);
            }
            ql5.e.c(c0Var);
        } catch (Throwable th7) {
            th = th7;
            zVar.a(bVar, bVar2);
            ql5.e.c(c0Var);
            throw th;
        }
    }
}
