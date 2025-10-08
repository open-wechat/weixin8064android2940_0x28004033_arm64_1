package h53;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class b {
    public final void a(View view) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        int iE = nk.e(context);
        int iF = is4.a.f(context, R.dimen.f36550dv);
        int iF2 = is4.a.f(context, R.dimen.f36506cn);
        is4.a.f(context, R.dimen.f36506cn);
        is4.a.f(context, R.dimen.f36490c9);
        is4.a.f(context, R.dimen.f36511cs);
        int i16 = (iF * 2) + iE;
        int i17 = nk.i(context, 0);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        }
        marginLayoutParams.leftMargin = iF2;
        marginLayoutParams.rightMargin = iF2;
        marginLayoutParams.topMargin = i17;
        marginLayoutParams.bottomMargin = i16;
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    public final void b(View view) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        nk.e(context);
        is4.a.f(context, R.dimen.f36550dv);
        int iF = is4.a.f(context, R.dimen.f36506cn);
        is4.a.f(context, R.dimen.f36506cn);
        int iF2 = is4.a.f(context, R.dimen.f36543dn);
        int iF3 = is4.a.f(context, R.dimen.f36518cz);
        is4.a.f(context, R.dimen.f36490c9);
        is4.a.f(context, R.dimen.f36511cs);
        nk.i(context, 0);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        }
        marginLayoutParams.leftMargin = iF2;
        marginLayoutParams.rightMargin = iF2;
        marginLayoutParams.topMargin = iF3;
        marginLayoutParams.bottomMargin = iF;
        viewGroup.setLayoutParams(marginLayoutParams);
    }
}
