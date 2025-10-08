package cv1;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import ph5.z;

/* loaded from: classes10.dex */
public abstract class n {

    /* renamed from: a */
    public static final int[] f206416a = {-1, -16777216, -314573, -12493, -4920114, -4724993, -144437};

    /* renamed from: b */
    public static final int[] f206417b = {-16777216, -1, -15616, -2724096, -16339626, -15954996, -298125};

    public static final int a(int i16) {
        int iR = z.R(f206416a, i16);
        if (iR < 0) {
            return -16777216;
        }
        return f206417b[iR];
    }

    public static final int b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        return view.getContext().getResources().getColor(R.color.FG_0);
    }

    public static final int c(View view) {
        int i16;
        kotlin.jvm.internal.o.g(view, "<this>");
        Resources resources = view.getContext().getResources();
        Context context = view.getContext();
        if (context == null) {
            i16 = 0;
        } else {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.fs, typedValue, true);
            i16 = typedValue.resourceId;
        }
        return resources.getColor(i16);
    }

    public static final void d(ImageView imageView, int i16, int i17) {
        kotlin.jvm.internal.o.g(imageView, "<this>");
        imageView.setImageDrawable(gk.e(imageView.getContext(), i16, i17));
    }
}
