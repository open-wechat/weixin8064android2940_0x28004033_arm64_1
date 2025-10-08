package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ViewGroup viewGroup) {
        super(0);
        this.f264458d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f264458d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FaceEffectView faceEffectView = new FaceEffectView(context, null, 0, 6, null);
        faceEffectView.setId(View.generateViewId());
        faceEffectView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        faceEffectView.setVisibility(8);
        viewGroup.addView(faceEffectView);
        return faceEffectView;
    }
}
