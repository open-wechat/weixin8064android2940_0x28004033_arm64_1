package ta3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f362867a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerView f362868b;

    public d(RelativeLayout relativeLayout, FrameLayout frameLayout, MMRoundCornerImageView mMRoundCornerImageView, WeImageView weImageView, WxRecyclerView wxRecyclerView, TextView textView, WxRecyclerView wxRecyclerView2, TextView textView2, RelativeLayout relativeLayout2, Guideline guideline, MusicMVCardChooseView musicMVCardChooseView, Guideline guideline2, Guideline guideline3, RelativeLayout relativeLayout3, LinearLayout linearLayout, LinearLayout linearLayout2, WeImageView weImageView2) {
        this.f362867a = relativeLayout;
        this.f362868b = wxRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f362867a;
    }
}
