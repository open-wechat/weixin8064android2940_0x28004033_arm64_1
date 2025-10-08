package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes7.dex */
public final class s0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f379946a;

    public s0(LinearLayout linearLayout, LinearLayout linearLayout2, MMPAGView mMPAGView, FrameLayout frameLayout) {
        this.f379946a = linearLayout;
    }

    public static s0 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i16 = R.id.evh;
        MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.evh);
        if (mMPAGView != null) {
            i16 = R.id.qrq;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.qrq);
            if (frameLayout != null) {
                return new s0(linearLayout, linearLayout, mMPAGView, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379946a;
    }
}
