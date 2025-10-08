package jk2;

import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f280618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f280619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(BitmapDrawable bitmapDrawable, di5.a aVar) {
        super(0);
        this.f280618d = bitmapDrawable;
        this.f280619e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f280618d.invalidateSelf();
        di5.a aVar = this.f280619e;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
