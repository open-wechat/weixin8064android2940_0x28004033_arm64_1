package jk2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f280625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f280626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f280627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(di5.p pVar, String str, Bitmap bitmap) {
        super(0);
        this.f280625d = pVar;
        this.f280626e = str;
        this.f280627f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f280625d.invoke(this.f280626e, this.f280627f);
        return oh5.f0.f319900a;
    }
}
