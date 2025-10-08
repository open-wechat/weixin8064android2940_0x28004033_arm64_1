package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class he extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ le f430819d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he(le leVar) {
        super(0);
        this.f430819d = leVar;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            View viewG3 = this.f430819d.G3(R.id.szh, R.id.szf);
            MMPAGView mMPAGView = viewG3 != null ? (MMPAGView) viewG3.findViewById(R.id.srv) : null;
            if (mMPAGView != null) {
                mMPAGView.h();
            }
            if (viewG3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewG3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeGuideController$hideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeGuideController$hideTip$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveDoubleClickLikeGuideController", "hideTip fail " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
