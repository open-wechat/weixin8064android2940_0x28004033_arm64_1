package ng3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.ui.t5;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f311154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f311155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BizProfileFollowMoreView f311156f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Integer num, Integer num2, BizProfileFollowMoreView bizProfileFollowMoreView) {
        super(0);
        this.f311154d = num;
        this.f311155e = num2;
        this.f311156f = bizProfileFollowMoreView;
    }

    @Override // di5.a
    public Object invoke() {
        Integer num = this.f311154d;
        if (num != null) {
            if (!(!kotlin.jvm.internal.o.b(this.f311155e, num) && num.intValue() > 0)) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                BizProfileFollowMoreView bizProfileFollowMoreView = this.f311156f;
                WeImageView weImageView = bizProfileFollowMoreView.f145424g;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("arrowIv");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                Context context = bizProfileFollowMoreView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                layoutParams2.leftMargin = (iIntValue / 4) + t5.a(context, 11);
                WeImageView weImageView2 = bizProfileFollowMoreView.f145424g;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("arrowIv");
                    throw null;
                }
                weImageView2.setLayoutParams(layoutParams2);
            }
        }
        return f0.f319900a;
    }
}
