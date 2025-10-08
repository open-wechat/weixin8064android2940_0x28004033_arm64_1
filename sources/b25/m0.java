package b25;

import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.plugin.media.view.ShrinkBox;

/* loaded from: classes3.dex */
public final class m0 implements h53.n {

    /* renamed from: d, reason: collision with root package name */
    public final ShrinkBox f11415d;

    /* renamed from: e, reason: collision with root package name */
    public final FlexboxLayout.LayoutParams f11416e;

    public m0(ShrinkBox view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f11415d = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        this.f11416e = layoutParams instanceof FlexboxLayout.LayoutParams ? (FlexboxLayout.LayoutParams) layoutParams : null;
    }

    @Override // h53.n
    public void b(boolean z16) {
        FlexboxLayout.LayoutParams layoutParams = this.f11416e;
        if (layoutParams == null) {
            return;
        }
        ShrinkBox shrinkBox = this.f11415d;
        if (!z16) {
            shrinkBox.setLayoutParams(layoutParams);
            return;
        }
        FlexboxLayout.LayoutParams layoutParams2 = new FlexboxLayout.LayoutParams(layoutParams);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
        shrinkBox.setLayoutParams(layoutParams2);
    }
}
