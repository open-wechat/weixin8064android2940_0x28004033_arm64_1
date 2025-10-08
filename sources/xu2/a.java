package xu2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes9.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f427672a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f427673b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f427674c;

    public a(LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, InteractiveMsgMRecycleView interactiveMsgMRecycleView, LinearLayout linearLayout3, ImageView imageView, WxRefreshLayout wxRefreshLayout, TextView textView) {
        this.f427672a = linearLayout;
        this.f427673b = linearLayout2;
        this.f427674c = frameLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f427672a;
    }
}
