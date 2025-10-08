package v72;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class w implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379976a;

    public w(RelativeLayout relativeLayout, FinderLiveGiftTextView finderLiveGiftTextView, RelativeLayout relativeLayout2, MMPAGView mMPAGView) {
        this.f379976a = relativeLayout;
    }

    public static w a(View view) {
        int i16 = R.id.f40432c03;
        FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.f40432c03);
        if (finderLiveGiftTextView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.iy7);
            if (mMPAGView != null) {
                return new w(relativeLayout, finderLiveGiftTextView, relativeLayout, mMPAGView);
            }
            i16 = R.id.iy7;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379976a;
    }
}
