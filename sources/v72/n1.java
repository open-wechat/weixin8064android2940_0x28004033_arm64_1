package v72;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class n1 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379894a;

    public n1(RelativeLayout relativeLayout, FinderLiveGiftTextView finderLiveGiftTextView, MMPAGView mMPAGView, RelativeLayout relativeLayout2) {
        this.f379894a = relativeLayout;
    }

    public static n1 a(View view) {
        int i16 = R.id.eog;
        FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.eog);
        if (finderLiveGiftTextView != null) {
            i16 = R.id.eoi;
            MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.eoi);
            if (mMPAGView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new n1(relativeLayout, finderLiveGiftTextView, mMPAGView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379894a;
    }
}
