package ta3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvSliderSeekBar;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes10.dex */
public final class c implements q5.a {

    /* renamed from: a */
    public final LinearLayout f362856a;

    /* renamed from: b */
    public final LinearLayout f362857b;

    /* renamed from: c */
    public final LinearLayout f362858c;

    /* renamed from: d */
    public final ImageView f362859d;

    /* renamed from: e */
    public final RecyclerView f362860e;

    /* renamed from: f */
    public final MusicMvSliderSeekBar f362861f;

    /* renamed from: g */
    public final TextView f362862g;

    /* renamed from: h */
    public final LinearLayout f362863h;

    /* renamed from: i */
    public final FrameLayout f362864i;

    /* renamed from: j */
    public final TextView f362865j;

    /* renamed from: k */
    public final RoundedCornerFrameLayout f362866k;

    public c(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, RecyclerView recyclerView, MusicMvSliderSeekBar musicMvSliderSeekBar, TextView textView, LinearLayout linearLayout4, FrameLayout frameLayout, TextView textView2, LinearLayout linearLayout5, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f362856a = linearLayout;
        this.f362857b = linearLayout2;
        this.f362858c = linearLayout3;
        this.f362859d = imageView;
        this.f362860e = recyclerView;
        this.f362861f = musicMvSliderSeekBar;
        this.f362862g = textView;
        this.f362863h = linearLayout4;
        this.f362864i = frameLayout;
        this.f362865j = textView2;
        this.f362866k = roundedCornerFrameLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f362856a;
    }
}
