package hp2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f264152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Bitmap bitmap) {
        super(0);
        this.f264152d = eVar;
        this.f264153e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f264152d.l(this.f264153e);
        return oh5.f0.f319900a;
    }
}
