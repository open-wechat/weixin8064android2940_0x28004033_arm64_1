package wk2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f392891d;

    public g4(h4 h4Var) {
        this.f392891d = h4Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        int bottom;
        h4 h4Var = this.f392891d;
        h4Var.f392903b.h().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        Object parent = h4Var.f392904c.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        int height = ((View) parent).getHeight();
        h4Var.f392904c.getLayoutParams().width = -1;
        h4Var.f392904c.getLayoutParams().height = height;
        int childCount = h4Var.f392903b.p().getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                bottom = 0;
                break;
            }
            androidx.recyclerview.widget.h3 h3VarV0 = h4Var.f392903b.p().v0(h4Var.f392903b.p().getChildAt(i16));
            if ((h3VarV0 instanceof v0) && ((v0) h3VarV0).f393122n == p0.f393033e) {
                bottom = h3VarV0.itemView.getBottom();
                break;
            }
            i16++;
        }
        int iF = is4.a.f(h4Var.f392902a.getContext(), R.dimen.f36485c4);
        ViewGroup.LayoutParams layoutParams = h4Var.f392905d.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(0, bottom + (((height - bottom) - iF) / 3), 0, 0);
            h4Var.f392905d.setLayoutParams(marginLayoutParams);
        }
    }
}
