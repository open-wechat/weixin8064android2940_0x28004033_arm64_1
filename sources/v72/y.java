package v72;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class y implements q5.a {

    /* renamed from: a */
    public final RoundCornerRelativeLayout f379993a;

    public y(RoundCornerRelativeLayout roundCornerRelativeLayout, FinderLiveGiftTextView finderLiveGiftTextView, RoundCornerRelativeLayout roundCornerRelativeLayout2, MMPAGView mMPAGView) {
        this.f379993a = roundCornerRelativeLayout;
    }

    public static y a(View view) {
        int i16 = R.id.c03;
        FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.c03);
        if (finderLiveGiftTextView != null) {
            RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) view;
            MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.iy7);
            if (mMPAGView != null) {
                return new y(roundCornerRelativeLayout, finderLiveGiftTextView, roundCornerRelativeLayout, mMPAGView);
            }
            i16 = R.id.iy7;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379993a;
    }
}
