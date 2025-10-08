package q92;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.ratio.RatioLayout;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f333969d;

    /* renamed from: e */
    public final /* synthetic */ String f333970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b0 b0Var, String str) {
        super(0);
        this.f333969d = b0Var;
        this.f333970e = str;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f333969d;
        m2.j(b0Var.f333875b, "updateVideoWidgetCover userId:" + this.f333970e, null);
        RatioLayout ratioLayout = b0Var.f333882g;
        int childCount = ratioLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = ratioLayout.getChildAt(i16);
            if (childAt != null && (childAt instanceof gb2.s)) {
                ((gb2.s) childAt).c0();
            }
        }
        return oh5.f0.f319900a;
    }
}
