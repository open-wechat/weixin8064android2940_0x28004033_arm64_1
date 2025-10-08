package y32;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class m implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f429254a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f429255b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f429256c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f429257d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f429258e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429259f;

    public m(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, TextView textView, WeImageView weImageView, TextView textView2) {
        this.f429254a = linearLayout;
        this.f429255b = imageView;
        this.f429256c = imageView2;
        this.f429257d = textView;
        this.f429258e = weImageView;
        this.f429259f = textView2;
    }

    public static m a(View view) {
        int i16 = R.id.a9m;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.a9m);
        if (imageView != null) {
            i16 = R.id.cki;
            ImageView imageView2 = (ImageView) q5.b.a(view, R.id.cki);
            if (imageView2 != null) {
                i16 = R.id.eig;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.eig);
                if (linearLayout != null) {
                    i16 = R.id.i1g;
                    TextView textView = (TextView) q5.b.a(view, R.id.i1g);
                    if (textView != null) {
                        i16 = R.id.i1n;
                        WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.i1n);
                        if (weImageView != null) {
                            i16 = R.id.kb7;
                            TextView textView2 = (TextView) q5.b.a(view, R.id.kb7);
                            if (textView2 != null) {
                                return new m((LinearLayout) view, imageView, imageView2, linearLayout, textView, weImageView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429254a;
    }
}
