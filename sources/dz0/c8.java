package dz0;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f217104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f217105e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(Bitmap bitmap, WeImageView weImageView) {
        super(0);
        this.f217104d = bitmap;
        this.f217105e = weImageView;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f217104d;
        if (bitmap != null) {
            WeImageView weImageView = this.f217105e;
            weImageView.setImageBitmap(bitmap);
            weImageView.setIconColor(is4.a.d(weImageView.getContext(), R.color.a0c));
        }
        return oh5.f0.f319900a;
    }
}
