package or0;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.mj_publisher.finder.widgets.RoundFrameLayout;

/* loaded from: classes12.dex */
public final class c extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ RoundFrameLayout f321465a;

    public c(RoundFrameLayout roundFrameLayout) {
        this.f321465a = roundFrameLayout;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        outline.setRoundRect(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()), this.f321465a.f65589f);
    }
}
