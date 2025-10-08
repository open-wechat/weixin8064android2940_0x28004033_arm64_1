package j42;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import nt0.w1;

/* loaded from: classes2.dex */
public abstract class s {
    public static final int a(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "<this>");
        return is4.a.b(context, (i16 * 15) + 1);
    }

    public static final void b(Context context, View view, View view2) {
        kotlin.jvm.internal.o.g(context, "<this>");
        float dimension = context.getResources().getDimension(R.dimen.ay);
        int iH = nk.h(context);
        int iB = fi5.d.b(dimension + iH);
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iB;
            view.setLayoutParams(layoutParams);
            view.setPadding(0, iH, 0, 0);
        }
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = iB;
            view2.setLayoutParams(layoutParams2);
        }
    }

    public static final String c(Context context, int i16) {
        if (i16 == 2) {
            return w1.m();
        }
        if (context == null) {
            context = a3.f181960a;
        }
        b32.g gVar = b32.h.f11556a;
        kotlin.jvm.internal.o.d(context);
        s1 s1VarB = gVar.b(np2.c.e(context));
        return s1VarB != null ? s1VarB.G0() : "";
    }

    public static final String d(Context context, int i16) {
        if (i16 == 2) {
            String strS = w1.s();
            kotlin.jvm.internal.o.d(strS);
            return strS;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        return np2.c.e(context);
    }

    public static final boolean e(Context context) {
        kotlin.jvm.internal.o.g(context, "<this>");
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null) {
            return false;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra("finder_username");
        boolean booleanExtra = mMActivity.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        AppCompatActivity context2 = mMActivity.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return kotlin.jvm.internal.o.b(stringExtra, np2.c.e(context2)) && booleanExtra;
    }
}
