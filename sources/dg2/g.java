package dg2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import s65.n0;

/* loaded from: classes.dex */
public final class g extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f211135a;

    public g(ImageView imageView) {
        this.f211135a = imageView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        o.g(view, "view");
        if (z16) {
            return;
        }
        m2.j("NearbyLiveViewCallback", "#bindActivityIcon onViewExposedListener false, cancel it", null);
        ImageView iconView = this.f211135a;
        o.f(iconView, "$iconView");
        Object tag = iconView.getTag(R.id.fuo);
        if (tag instanceof q2) {
            o2.a((q2) tag, null, 1, null);
        }
    }
}
