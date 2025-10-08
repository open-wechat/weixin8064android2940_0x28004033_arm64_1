package pt2;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f330698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f330699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f330700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f330701g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f330702h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ImageView imageView, Bitmap bitmap, int i16, int i17, di5.p pVar) {
        super(0);
        this.f330698d = imageView;
        this.f330699e = bitmap;
        this.f330700f = i16;
        this.f330701g = i17;
        this.f330702h = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f330698d;
        imageView.setImageBitmap(this.f330699e);
        int i16 = this.f330700f;
        int i17 = this.f330701g;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
        this.f330702h.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        return oh5.f0.f319900a;
    }
}
