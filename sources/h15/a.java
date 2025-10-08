package h15;

import android.app.Activity;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static c f258075a;

    /* renamed from: b, reason: collision with root package name */
    public static c f258076b;

    public static void a(Activity activity, View view) {
        View decorView = activity.getWindow().getDecorView();
        f258075a = c.a(activity, null, 1200L, true);
        f258076b = c.a(activity, null, 1200L, true);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i16 = rect.top;
        int iL = ((AppCompatActivity) activity).getSupportActionBar().l();
        f258075a.setHeight((iArr[1] - i16) - iL);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        f258076b.setHeight((displayMetrics.heightPixels - iArr[1]) - view.getHeight());
        f258075a.showAtLocation(decorView, 48, 0, i16 + iL);
        f258076b.showAtLocation(decorView, 80, 0, 0);
    }

    public static void b() {
        c cVar = f258075a;
        if (cVar != null) {
            cVar.setAnimationStyle(-1);
            f258075a.dismiss();
            f258075a = null;
        }
        c cVar2 = f258076b;
        if (cVar2 != null) {
            cVar2.setAnimationStyle(-1);
            f258076b.dismiss();
            f258076b = null;
        }
    }
}
