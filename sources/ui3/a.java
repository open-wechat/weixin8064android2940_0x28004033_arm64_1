package ui3;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.ui.MMSightTopCountdownCoverView;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AppBrandRecordPluginLayout;
import com.tencent.mm.ui.oj;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRecordPluginLayout f373087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppBrandRecordPluginLayout appBrandRecordPluginLayout) {
        super(0);
        this.f373087d = appBrandRecordPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandRecordPluginLayout appBrandRecordPluginLayout = this.f373087d;
        MMSightTopCountdownCoverView mMSightTopCountdownCoverView = (MMSightTopCountdownCoverView) appBrandRecordPluginLayout.findViewById(R.id.ofi);
        if (oj.u(appBrandRecordPluginLayout.getContext(), false)) {
            ViewGroup.LayoutParams layoutParams = mMSightTopCountdownCoverView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = oj.p(appBrandRecordPluginLayout.getContext()) + appBrandRecordPluginLayout.getContext().getResources().getDimensionPixelSize(R.dimen.a62);
            mMSightTopCountdownCoverView.setLayoutParams(layoutParams2);
        }
        return mMSightTopCountdownCoverView;
    }
}
