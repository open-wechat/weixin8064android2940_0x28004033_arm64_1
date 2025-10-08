package gu2;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.game.chatroom.view.FixAspectRatioAndTopCropImageView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes9.dex */
public final class g implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f256140a;

    /* renamed from: b, reason: collision with root package name */
    public final FixAspectRatioAndTopCropImageView f256141b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f256142c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f256143d;

    /* renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f256144e;

    /* renamed from: f, reason: collision with root package name */
    public final Button f256145f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f256146g;

    /* renamed from: h, reason: collision with root package name */
    public final MMRoundCornerImageView f256147h;

    public g(ConstraintLayout constraintLayout, FixAspectRatioAndTopCropImageView fixAspectRatioAndTopCropImageView, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, Button button, TextView textView3, MMRoundCornerImageView mMRoundCornerImageView) {
        this.f256140a = constraintLayout;
        this.f256141b = fixAspectRatioAndTopCropImageView;
        this.f256142c = textView;
        this.f256143d = textView2;
        this.f256144e = constraintLayout2;
        this.f256145f = button;
        this.f256146g = textView3;
        this.f256147h = mMRoundCornerImageView;
    }

    @Override // q5.a
    public View h() {
        return this.f256140a;
    }
}
