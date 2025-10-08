package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class i1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379765a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f379766b;

    /* renamed from: c, reason: collision with root package name */
    public final WeButton f379767c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f379768d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f379769e;

    public i1(ConstraintLayout constraintLayout, FrameLayout frameLayout, WeButton weButton, TextView textView, FrameLayout frameLayout2, WeImageView weImageView) {
        this.f379765a = constraintLayout;
        this.f379766b = frameLayout;
        this.f379767c = weButton;
        this.f379768d = textView;
        this.f379769e = frameLayout2;
    }

    @Override // q5.a
    public View h() {
        return this.f379765a;
    }
}
