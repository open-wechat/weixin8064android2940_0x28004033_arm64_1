package od2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f317977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f317978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(Bitmap bitmap, z2 z2Var) {
        super(0);
        this.f317977d = bitmap;
        this.f317978e = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f317977d;
        if (bitmap != null) {
            this.f317978e.f318747d.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, 3.0f));
        }
        return oh5.f0.f319900a;
    }
}
