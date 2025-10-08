package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ViewGroup viewGroup) {
        super(0);
        this.f264456d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f264456d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BeautyView beautyView = new BeautyView(context, null, 0, 6, null);
        beautyView.setId(View.generateViewId());
        beautyView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        beautyView.setVisibility(8);
        viewGroup.addView(beautyView);
        return beautyView;
    }
}
