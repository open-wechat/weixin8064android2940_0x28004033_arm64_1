package s74;

import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f353651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353652e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ImageView imageView, int i16) {
        super(0);
        this.f353651d = imageView;
        this.f353652e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f353651d;
        if (imageView != null) {
            imageView.setImageResource(this.f353652e);
        }
        return oh5.f0.f319900a;
    }
}
