package jq3;

import nt0.n8;

/* loaded from: classes8.dex */
public final /* synthetic */ class a$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f282192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f282193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f282194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f282195g;

    public /* synthetic */ a$$a(a aVar, byte[] bArr, long j16, int i16) {
        this.f282192d = aVar;
        this.f282193e = bArr;
        this.f282194f = j16;
        this.f282195g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f282192d;
        n8.e().g(new l(this.f282193e, (int) this.f282194f, this.f282195g, 0, 0L, aVar.f282180f, aVar.f282183i, 0));
    }
}
