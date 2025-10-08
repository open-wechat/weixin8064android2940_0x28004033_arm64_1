package f94;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingCategoryView f227540a;

    public g(TingCategoryView tingCategoryView) {
        this.f227540a = tingCategoryView;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        o.g(view, "view");
        o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f227540a.getCornerRadius());
    }
}
