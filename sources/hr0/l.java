package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ViewGroup viewGroup) {
        super(0);
        this.f264464d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f264464d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FilterView filterView = new FilterView(context, null, 0, 6, null);
        filterView.setId(View.generateViewId());
        filterView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        filterView.setVisibility(8);
        viewGroup.addView(filterView);
        return filterView;
    }
}
