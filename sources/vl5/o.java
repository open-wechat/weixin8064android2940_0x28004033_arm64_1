package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class o extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bm5.k f384526f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f384527g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f384528h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar, String str, Object[] objArr, int i16, bm5.k kVar, int i17, boolean z16) {
        super(str, objArr);
        this.f384528h = zVar;
        this.f384525e = i16;
        this.f384526f = kVar;
        this.f384527g = i17;
    }

    @Override // ql5.b
    public void a() {
        try {
            l0 l0Var = this.f384528h.f384560p;
            bm5.k kVar = this.f384526f;
            int i16 = this.f384527g;
            ((k0) l0Var).getClass();
            kVar.skip(i16);
            this.f384528h.A.k(this.f384525e, b.CANCEL);
            synchronized (this.f384528h) {
                this.f384528h.C.remove(Integer.valueOf(this.f384525e));
            }
        } catch (IOException unused) {
        }
    }
}
