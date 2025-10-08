package s74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w1;

/* loaded from: classes9.dex */
public final class y0 implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f353689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f353690b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f353691c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu0.g f353692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f353693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xu0.k f353694f;

    public y0(long j16, String str, String str2, wu0.g gVar, w1 w1Var, xu0.k kVar) {
        this.f353689a = j16;
        this.f353690b = str;
        this.f353691c = str2;
        this.f353692d = gVar;
        this.f353693e = w1Var;
        this.f353694f = kVar;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        long j16 = this.f353689a;
        if (z16) {
            m2.s("MicroMsg.TingImageLoader", "loadImage session: %s, download success and try decode", Long.valueOf(j16));
            ah0.v.V(new w0(this.f353689a, this.f353690b, this.f353691c, this.f353692d, this.f353693e, this.f353694f));
        } else {
            m2.e("MicroMsg.TingImageLoader", "loadImage session: %s, download failed", Long.valueOf(j16));
            ah0.v.V(new x0(this.f353694f, this.f353690b, objArr));
        }
    }
}
