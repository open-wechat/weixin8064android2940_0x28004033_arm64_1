package v72;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class p implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379921a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f379922b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f379923c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f379924d;

    public p(LinearLayout linearLayout, ImageView imageView, TextView textView, WeImageView weImageView) {
        this.f379921a = linearLayout;
        this.f379922b = imageView;
        this.f379923c = textView;
        this.f379924d = weImageView;
    }

    @Override // q5.a
    public View h() {
        return this.f379921a;
    }
}
