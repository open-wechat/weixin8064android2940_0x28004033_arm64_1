package ao2;

import android.graphics.Bitmap;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f8248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f8249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Bitmap bitmap) {
        super(0);
        this.f8248d = fVar;
        this.f8249e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f8249e;
        f fVar = this.f8248d;
        fVar.f8254c = bitmap;
        fVar.invalidateSelf();
        return f0.f319900a;
    }
}
