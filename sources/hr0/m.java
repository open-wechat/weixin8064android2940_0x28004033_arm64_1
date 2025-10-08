package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264468d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ViewGroup viewGroup) {
        super(0);
        this.f264468d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f264468d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MakeupView makeupView = new MakeupView(context, null, 0, 6, null);
        makeupView.setId(View.generateViewId());
        makeupView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        makeupView.setVisibility(8);
        viewGroup.addView(makeupView);
        return makeupView;
    }
}
