package ip3;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes4.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ScrollView f271858a;

    /* renamed from: b, reason: collision with root package name */
    public final MMRoundCornerImageView f271859b;

    /* renamed from: c, reason: collision with root package name */
    public final MMNeat7extView f271860c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f271861d;

    /* renamed from: e, reason: collision with root package name */
    public final Button f271862e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f271863f;

    /* renamed from: g, reason: collision with root package name */
    public final RecyclerView f271864g;

    public b(ScrollView scrollView, MMRoundCornerImageView mMRoundCornerImageView, LinearLayout linearLayout, MMNeat7extView mMNeat7extView, TextView textView, Button button, TextView textView2, RecyclerView recyclerView, ScrollView scrollView2) {
        this.f271858a = scrollView;
        this.f271859b = mMRoundCornerImageView;
        this.f271860c = mMNeat7extView;
        this.f271861d = textView;
        this.f271862e = button;
        this.f271863f = textView2;
        this.f271864g = recyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f271858a;
    }
}
