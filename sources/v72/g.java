package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class g implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379716a;

    /* renamed from: b, reason: collision with root package name */
    public final WeButton f379717b;

    /* renamed from: c, reason: collision with root package name */
    public final WeButton f379718c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f379719d;

    public g(RelativeLayout relativeLayout, FrameLayout frameLayout, RoundCornerRelativeLayout roundCornerRelativeLayout, WeButton weButton, RoundCornerLinearLayout roundCornerLinearLayout, WeImageView weImageView, TextView textView, WeButton weButton2, TextView textView2) {
        this.f379716a = relativeLayout;
        this.f379717b = weButton;
        this.f379718c = weButton2;
        this.f379719d = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f379716a;
    }
}
