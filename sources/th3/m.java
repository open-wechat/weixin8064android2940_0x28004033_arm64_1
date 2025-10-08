package th3;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f364581a = new m();

    public final float a(Context context, float f16) {
        o.g(context, "context");
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
    }

    public final void b(View view, int i16) {
        int i17;
        o.g(view, "view");
        switch (i16) {
            case -16777216:
                i17 = R.string.f45921gj;
                break;
            case -16535286:
            case -16268960:
                i17 = R.string.f45924gm;
                break;
            case -15683841:
            case -15172610:
                i17 = R.string.f45922gk;
                break;
            case -10197008:
            case -7054596:
                i17 = R.string.f45929gr;
                break;
            case -707825:
            case -372399:
                i17 = R.string.f45930gs;
                break;
            case -17592:
            case -15616:
                i17 = R.string.f45932gu;
                break;
            case -1:
                i17 = R.string.f45931gt;
                break;
            case 99:
                i17 = R.string.f45925gn;
                break;
            case 100:
                i17 = R.string.f45928gq;
                break;
            default:
                return;
        }
        String strR = is4.a.r(view.getContext(), R.string.f45926go);
        o.f(strR, "getString(...)");
        String str = String.format(strR, Arrays.copyOf(new Object[]{is4.a.r(view.getContext(), i17)}, 1));
        o.f(str, "format(...)");
        view.setContentDescription(str);
    }

    public final void c(View view, int i16, int i17, int i18) {
        o.g(view, "<this>");
        Context context = view.getContext();
        o.f(context, "getContext(...)");
        float f16 = i16;
        int iA = (int) a(context, f16);
        Context context2 = view.getContext();
        o.f(context2, "getContext(...)");
        int iA2 = (int) a(context2, f16);
        Context context3 = view.getContext();
        o.f(context3, "getContext(...)");
        int iA3 = (int) a(context3, f16);
        Context context4 = view.getContext();
        o.f(context4, "getContext(...)");
        view.setPadding(iA, iA3, iA2, (int) a(context4, f16));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Context context5 = view.getContext();
        o.f(context5, "getContext(...)");
        float f17 = i18;
        layoutParams.width = (int) a(context5, f17);
        Context context6 = view.getContext();
        o.f(context6, "getContext(...)");
        layoutParams.height = (int) a(context6, f17);
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Context context7 = view.getContext();
            o.f(context7, "getContext(...)");
            float f18 = i17;
            layoutParams2.leftMargin = (int) a(context7, f18);
            Context context8 = view.getContext();
            o.f(context8, "getContext(...)");
            layoutParams2.rightMargin = (int) a(context8, f18);
        }
        view.setLayoutParams(layoutParams);
    }
}
