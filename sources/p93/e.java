package p93;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f325835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Matrix f325836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325837f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f325838g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImageView imageView, Matrix matrix, Bitmap bitmap, i iVar) {
        super(0);
        this.f325835d = imageView;
        this.f325836e = matrix;
        this.f325837f = bitmap;
        this.f325838g = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f325835d;
        imageView.setImageMatrix(this.f325836e);
        Bitmap bitmap = this.f325837f;
        imageView.setImageBitmap(bitmap);
        this.f325838g.q(bitmap, imageView);
        return f0.f319900a;
    }
}
