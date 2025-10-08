package v72;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class d0 implements q5.a {

    /* renamed from: a */
    public final RelativeLayout f379672a;

    public d0(RelativeLayout relativeLayout, FinderRandomAnimTextView finderRandomAnimTextView, FinderLiveGiftTextView finderLiveGiftTextView, MMPAGView mMPAGView, RelativeLayout relativeLayout2) {
        this.f379672a = relativeLayout;
    }

    public static d0 a(View view) {
        int i16 = R.id.ezq;
        FinderRandomAnimTextView finderRandomAnimTextView = (FinderRandomAnimTextView) q5.b.a(view, R.id.ezq);
        if (finderRandomAnimTextView != null) {
            i16 = R.id.ezr;
            FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.ezr);
            if (finderLiveGiftTextView != null) {
                i16 = R.id.ezw;
                MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.ezw);
                if (mMPAGView != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new d0(relativeLayout, finderRandomAnimTextView, finderLiveGiftTextView, mMPAGView, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379672a;
    }
}
