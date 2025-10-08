package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f430878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(o3 o3Var) {
        super(0);
        this.f430878d = o3Var;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            View viewG3 = this.f430878d.G3(R.id.t2p, R.id.t2n);
            MMPAGView mMPAGView = viewG3 != null ? (MMPAGView) viewG3.findViewById(R.id.tw7) : null;
            if (mMPAGView != null) {
                mMPAGView.h();
            }
            if (viewG3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewG3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$hideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$hideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveSlideToCloseGuideController", "hideTip fail " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
