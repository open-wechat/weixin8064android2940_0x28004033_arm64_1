package od2;

import android.graphics.Bitmap;
import wq4.kr1;

/* loaded from: classes3.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f318322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f318323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f318324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(Bitmap bitmap, kotlin.jvm.internal.h0 h0Var, j2 j2Var) {
        super(0);
        this.f318322d = bitmap;
        this.f318323e = h0Var;
        this.f318324f = j2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f318322d;
        if (bitmap != null) {
            int integer = ((kr1) this.f318323e.f292782d).getInteger(5);
            j2 j2Var = this.f318324f;
            if (integer == 3) {
                j2Var.f318287d.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, bitmap.getHeight() / 2));
            } else {
                j2Var.f318287d.setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, 6.0f));
            }
        }
        return oh5.f0.f319900a;
    }
}
