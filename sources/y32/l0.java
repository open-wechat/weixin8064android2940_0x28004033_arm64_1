package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class l0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429249a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429250b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f429251c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f429252d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429253e;

    public l0(FrameLayout frameLayout, FrameLayout frameLayout2, WeImageView weImageView, TextView textView, TextView textView2) {
        this.f429249a = frameLayout;
        this.f429250b = frameLayout2;
        this.f429251c = weImageView;
        this.f429252d = textView;
        this.f429253e = textView2;
    }

    public static l0 a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i16 = R.id.fzh;
        WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.fzh);
        if (weImageView != null) {
            i16 = R.id.fzi;
            TextView textView = (TextView) q5.b.a(view, R.id.fzi);
            if (textView != null) {
                i16 = R.id.q5x;
                TextView textView2 = (TextView) q5.b.a(view, R.id.q5x);
                if (textView2 != null) {
                    return new l0(frameLayout, frameLayout, weImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429249a;
    }
}
