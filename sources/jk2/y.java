package jk2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class y implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f280628a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f280629b;

    public y(di5.p pVar, String str) {
        this.f280628a = pVar;
        this.f280629b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new x(this.f280628a, this.f280629b, (Bitmap) obj));
    }
}
