package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public class k extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f384514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f384515g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z zVar, String str, Object[] objArr, int i16, long j16) {
        super(str, objArr);
        this.f384515g = zVar;
        this.f384513e = i16;
        this.f384514f = j16;
    }

    @Override // ql5.b
    public void a() {
        z zVar = this.f384515g;
        try {
            zVar.A.n(this.f384513e, this.f384514f);
        } catch (IOException unused) {
            zVar.b();
        }
    }
}
