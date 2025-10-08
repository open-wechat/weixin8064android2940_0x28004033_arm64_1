package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class v extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f384543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f384544f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, String str, Object[] objArr, g0 g0Var) {
        super(str, objArr);
        this.f384544f = yVar;
        this.f384543e = g0Var;
    }

    @Override // ql5.b
    public void a() {
        g0 g0Var = this.f384543e;
        y yVar = this.f384544f;
        try {
            yVar.f384550f.f384552e.b(g0Var);
        } catch (IOException e16) {
            xl5.k.f424770a.l(4, "Http2Connection.Listener failure for " + yVar.f384550f.f384554g, e16);
            try {
                g0Var.c(b.PROTOCOL_ERROR);
            } catch (IOException unused) {
            }
        }
    }
}
