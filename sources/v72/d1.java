package v72;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class d1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379673a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f379674b;

    /* renamed from: c, reason: collision with root package name */
    public final RelativeLayout f379675c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f379676d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f379677e;

    public d1(LinearLayout linearLayout, WeImageView weImageView, RelativeLayout relativeLayout, TextView textView, TextView textView2, WeImageView weImageView2, RelativeLayout relativeLayout2, TextView textView3, TextView textView4) {
        this.f379673a = linearLayout;
        this.f379674b = weImageView;
        this.f379675c = relativeLayout;
        this.f379676d = weImageView2;
        this.f379677e = relativeLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f379673a;
    }
}
