package c72;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f20111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(x xVar, String str, Bitmap bitmap) {
        super(0);
        this.f20111d = xVar;
        this.f20112e = str;
        this.f20113f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f20111d;
        b2 b2VarV3 = xVar.V3();
        String str = this.f20112e;
        Bitmap bitmap = this.f20113f;
        b2VarV3.d(str, bitmap, 1.0f);
        xVar.T3().c(str, bitmap);
        return oh5.f0.f319900a;
    }
}
