package hp2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f264158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Bitmap bitmap, e eVar) {
        super(0);
        this.f264157d = bitmap;
        this.f264158e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f264157d;
        if (bitmap != null) {
            this.f264158e.l(bitmap);
        }
        return oh5.f0.f319900a;
    }
}
