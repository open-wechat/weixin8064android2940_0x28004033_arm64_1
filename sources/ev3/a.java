package ev3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f224224d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f224225e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f224226f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View rootView, int i16) {
        super(rootView);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        if (i16 == 0) {
            this.f224224d = (FrameLayout) rootView.findViewById(R.id.hjb);
            this.f224225e = (ImageView) rootView.findViewById(R.id.u1o);
            this.f224226f = (ImageView) rootView.findViewById(R.id.f40149sh1);
        }
    }

    public final ImageView h() {
        SnsMethodCalculate.markStartTimeMs("getTopicImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
        SnsMethodCalculate.markEndTimeMs("getTopicImage", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$ItemViewHolder");
        return this.f224225e;
    }
}
