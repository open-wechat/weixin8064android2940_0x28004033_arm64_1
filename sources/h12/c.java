package h12;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f257979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f257980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view, boolean z16) {
        super(0);
        this.f257979d = view;
        this.f257980e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = f.f257991a;
        View view = this.f257979d;
        view.setPadding((int) fVar.f(view.getContext(), view.getPaddingLeft()), (int) fVar.f(view.getContext(), view.getPaddingTop()), (int) fVar.f(view.getContext(), view.getPaddingRight()), (int) fVar.f(view.getContext(), view.getPaddingBottom()));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.f257980e) {
            if (layoutParams.width > 0) {
                layoutParams.width = (int) fVar.f(view.getContext(), layoutParams.width);
            }
            if (layoutParams.height > 0) {
                layoutParams.height = (int) fVar.f(view.getContext(), layoutParams.height);
            }
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = (int) fVar.f(view.getContext(), marginLayoutParams.leftMargin);
            marginLayoutParams.rightMargin = (int) fVar.f(view.getContext(), marginLayoutParams.rightMargin);
            marginLayoutParams.topMargin = (int) fVar.f(view.getContext(), marginLayoutParams.topMargin);
            marginLayoutParams.bottomMargin = (int) fVar.f(view.getContext(), marginLayoutParams.bottomMargin);
            marginLayoutParams.setMarginStart((int) fVar.f(view.getContext(), marginLayoutParams.getMarginStart()));
            marginLayoutParams.setMarginEnd((int) fVar.f(view.getContext(), marginLayoutParams.getMarginEnd()));
        }
        view.setLayoutParams(layoutParams);
        return oh5.f0.f319900a;
    }
}
