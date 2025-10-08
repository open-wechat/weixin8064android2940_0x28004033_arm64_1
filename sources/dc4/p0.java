package dc4;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gk3.c f210064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f210065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(gk3.c cVar, di5.l lVar) {
        super(1);
        this.f210064d = cVar;
        this.f210065e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((gk3.f) this.f210064d).a();
        ah0.v.V(new o0(this.f210065e, (Bitmap) obj));
        return oh5.f0.f319900a;
    }
}
