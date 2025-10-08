package ji1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class g0 {

    /* renamed from: a */
    public static final g0 f280179a = new g0();

    /* renamed from: b */
    public static c f280180b;

    public static final void a(View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator updateListener;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (listener = viewPropertyAnimatorAnimate.setListener(null)) == null || (updateListener = listener.setUpdateListener(null)) == null) {
            return;
        }
        updateListener.cancel();
    }

    public static final int c(int i16, int i17, int i18, int i19, di5.l isValidPosY) {
        int i26;
        kotlin.jvm.internal.o.g(isValidPosY, "isValidPosY");
        if (i18 > i16) {
            int i27 = i17 + i16;
            if (i27 <= i18) {
                return i18;
            }
            if (((Boolean) isValidPosY.invoke(Integer.valueOf(i27))).booleanValue()) {
                return i27;
            }
            i26 = i16 - i19;
        } else {
            if (i18 + i19 <= i16) {
                return i18;
            }
            int i28 = i16 - i19;
            if (((Boolean) isValidPosY.invoke(Integer.valueOf(i28))).booleanValue()) {
                return i28;
            }
            i26 = i16 + i17;
        }
        return i26;
    }

    public static final void e(View view, int i16, int i17) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i17;
        } else {
            layoutParams = null;
        }
        view.setLayoutParams(layoutParams);
    }

    public final View b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        if (view instanceof li1.b) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.d(childAt);
            View viewB = b(childAt);
            if (viewB != null) {
                return viewB;
            }
        }
        return null;
    }

    public final int d(int i16) {
        if (i16 == 1) {
            return R.raw.mini_program_circle_filled;
        }
        if (i16 == 2) {
            return R.raw.link_filled;
        }
        if (i16 == 3) {
            return R.raw.favorites_filled;
        }
        if (i16 == 4) {
            return R.raw.folder_filled;
        }
        if (i16 == 55) {
            return R.raw.ask_filled;
        }
        if (i16 == 57) {
            return R.raw.search_filled;
        }
        switch (i16) {
        }
        return R.raw.link_filled;
    }
}
