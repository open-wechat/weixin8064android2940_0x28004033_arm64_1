package dz0;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class e8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f217154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f217155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(Bitmap bitmap, WeImageView weImageView) {
        super(0);
        this.f217154d = bitmap;
        this.f217155e = weImageView;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f217154d;
        if (bitmap != null) {
            WeImageView weImageView = this.f217155e;
            weImageView.setImageBitmap(bitmap);
            weImageView.setIconColor(is4.a.d(weImageView.getContext(), R.color.FG_0_5));
        }
        return oh5.f0.f319900a;
    }
}
