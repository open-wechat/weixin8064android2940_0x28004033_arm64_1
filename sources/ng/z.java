package ng;

import android.graphics.Bitmap;
import android.view.TextureView;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f311038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f311039e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Bitmap bitmap, r rVar) {
        super(0);
        this.f311038d = bitmap;
        this.f311039e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f311039e;
        Bitmap bitmap = this.f311038d;
        return bitmap != null ? ((TextureView) obj).getBitmap(bitmap) : ((TextureView) obj).getBitmap();
    }
}
