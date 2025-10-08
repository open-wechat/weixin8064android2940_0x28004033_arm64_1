package db3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f209786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f209787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f209786d = imageView;
        this.f209787e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f209786d.setImageBitmap(this.f209787e);
        return f0.f319900a;
    }
}
