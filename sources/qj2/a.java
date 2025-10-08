package qj2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f337601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ImageView imageView) {
        super(1);
        this.f337601d = imageView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f337601d.setImageBitmap((Bitmap) obj);
        return f0.f319900a;
    }
}
