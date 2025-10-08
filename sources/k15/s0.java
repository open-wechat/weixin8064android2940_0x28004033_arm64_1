package k15;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.HalfScreenTransparentActivity;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f285696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context) {
        super(0);
        this.f285696d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f285696d;
        HalfScreenTransparentActivity halfScreenTransparentActivity = context instanceof HalfScreenTransparentActivity ? (HalfScreenTransparentActivity) context : null;
        FrameLayout frameLayout = halfScreenTransparentActivity != null ? (FrameLayout) halfScreenTransparentActivity.findViewById(R.id.jlt) : null;
        View view = new View(context);
        view.setBackgroundColor(-16777216);
        if (frameLayout != null) {
            frameLayout.addView(view, 0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            view.setLayoutParams(layoutParams);
        }
        if (frameLayout != null) {
            return view;
        }
        return null;
    }
}
