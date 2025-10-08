package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class u extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f384539e;

    /* renamed from: f, reason: collision with root package name */
    public final int f384540f;

    /* renamed from: g, reason: collision with root package name */
    public final int f384541g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f384542h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar, boolean z16, int i16, int i17) {
        super("OkHttp %s ping %08x%08x", zVar.f384554g, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f384542h = zVar;
        this.f384539e = z16;
        this.f384540f = i16;
        this.f384541g = i17;
    }

    @Override // ql5.b
    public void a() {
        int i16 = this.f384540f;
        int i17 = this.f384541g;
        boolean z16 = this.f384539e;
        z zVar = this.f384542h;
        zVar.getClass();
        try {
            zVar.A.j(z16, i16, i17);
        } catch (IOException unused) {
            zVar.b();
        }
    }
}
