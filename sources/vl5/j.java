package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class j extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f384507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f384508g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z zVar, String str, Object[] objArr, int i16, b bVar) {
        super(str, objArr);
        this.f384508g = zVar;
        this.f384506e = i16;
        this.f384507f = bVar;
    }

    @Override // ql5.b
    public void a() {
        z zVar = this.f384508g;
        try {
            zVar.A.k(this.f384506e, this.f384507f);
        } catch (IOException unused) {
            zVar.b();
        }
    }
}
