package xu2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;

/* loaded from: classes9.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f427684a;

    /* renamed from: b, reason: collision with root package name */
    public final MRecyclerView f427685b;

    public d(FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, FrameLayout frameLayout2, MRecyclerView mRecyclerView) {
        this.f427684a = frameLayout;
        this.f427685b = mRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f427684a;
    }
}
