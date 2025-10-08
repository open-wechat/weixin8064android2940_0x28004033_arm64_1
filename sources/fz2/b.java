package fz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f234303a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f234304b;

    /* renamed from: c, reason: collision with root package name */
    public final WeImageView f234305c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f234306d;

    public b(LinearLayout linearLayout, WeImageView weImageView, WeImageView weImageView2, TextView textView) {
        this.f234303a = linearLayout;
        this.f234304b = weImageView;
        this.f234305c = weImageView2;
        this.f234306d = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f234303a;
    }
}
