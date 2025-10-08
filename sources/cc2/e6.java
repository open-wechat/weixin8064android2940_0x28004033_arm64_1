package cc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.FinderMaxSizeLinearLayout;

/* loaded from: classes.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f22198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(i6 i6Var) {
        super(0);
        this.f22198d = i6Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        i6 i6Var = this.f22198d;
        int i16 = i6Var.f22319a.getResources().getDisplayMetrics().heightPixels;
        Context context = i6Var.f22319a;
        int i17 = context.getResources().getDisplayMetrics().widthPixels;
        int i18 = (int) (i16 * 0.6d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        StringBuilder sb6 = new StringBuilder("isLandscape:");
        boolean z16 = i6Var.f22320b;
        sb6.append(z16);
        sb6.append(", peekHeight:");
        sb6.append(i18);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorMoreActionBottomSheet", sb6.toString(), null);
        View view = i6Var.f22325g;
        if (z16) {
            w2Var.g(view, new FrameLayout.LayoutParams(i16, -2));
        } else {
            if (i18 <= 0) {
                i18 = -2;
            }
            w2Var.g(view, new FrameLayout.LayoutParams(i17, -2));
            if (i18 > 0) {
                FinderMaxSizeLinearLayout finderMaxSizeLinearLayout = view instanceof FinderMaxSizeLinearLayout ? (FinderMaxSizeLinearLayout) view : null;
                if (finderMaxSizeLinearLayout != null) {
                    finderMaxSizeLinearLayout.setMaxHeight(i18);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorMoreActionBottomSheet", "setMaxHeight", null);
            }
        }
        w2Var.f125222o = true;
        w2Var.c(true);
        w2Var.a();
        return w2Var;
    }
}
