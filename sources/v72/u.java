package v72;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class u implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379960a;

    public u(RelativeLayout relativeLayout, ImageView imageView, FinderLiveGiftTextView finderLiveGiftTextView, RelativeLayout relativeLayout2, MMPAGView mMPAGView) {
        this.f379960a = relativeLayout;
    }

    public static u a(View view) {
        int i16 = R.id.agx;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.agx);
        if (imageView != null) {
            i16 = R.id.f40432c03;
            FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.f40432c03);
            if (finderLiveGiftTextView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i16 = R.id.iy7;
                MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.iy7);
                if (mMPAGView != null) {
                    return new u(relativeLayout, imageView, finderLiveGiftTextView, relativeLayout, mMPAGView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379960a;
    }
}
