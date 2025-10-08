package qo4;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public abstract class l1 {
    public static int a(Context context) {
        TypedValue typedValue = new TypedValue();
        int iComplexToDimensionPixelSize = context.getTheme().resolveAttribute(R.attr.m, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()) : 0;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return iComplexToDimensionPixelSize <= 0 ? displayMetrics.widthPixels > displayMetrics.heightPixels ? context.getResources().getDimensionPixelSize(R.dimen.ax) : context.getResources().getDimensionPixelSize(R.dimen.ay) : iComplexToDimensionPixelSize;
    }

    public static void b(AppCompatActivity appCompatActivity, View view, int i16) {
        if (appCompatActivity == null || appCompatActivity.getWindow() == null || appCompatActivity.getWindow().getDecorView() == null) {
            return;
        }
        appCompatActivity.getWindow().getDecorView().post(new k1(appCompatActivity, i16, view));
    }

    public static void c(MMActivity mMActivity) {
        mMActivity.getWindow().getDecorView().post(new i1(new WeakReference(mMActivity)));
    }

    public static void d(MMFragmentActivity mMFragmentActivity, View view) {
        if (mMFragmentActivity == null || mMFragmentActivity.getWindow() == null || mMFragmentActivity.getWindow().getDecorView() == null) {
            return;
        }
        mMFragmentActivity.getWindow().getDecorView().post(new j1(mMFragmentActivity, view));
    }

    public static void e(Activity activity) {
        try {
            if (activity instanceof AppCompatActivity) {
                ((AppCompatActivity) activity).supportRequestWindowFeature(109);
            } else {
                activity.requestWindowFeature(9);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FullScreenHelper", e16, null, new Object[0]);
        }
    }

    public static void f(MMActivity mMActivity) {
        try {
            mMActivity.supportRequestWindowFeature(109);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FullScreenHelper", e16, null, new Object[0]);
        }
    }
}
