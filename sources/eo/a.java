package eo;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public abstract class a {
    public static int a(Activity activity) {
        if (activity instanceof AppCompatActivity) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            if (appCompatActivity.getSupportActionBar() != null) {
                return appCompatActivity.getSupportActionBar().l();
            }
        } else if (activity.getActionBar() != null) {
            return activity.getActionBar().getHeight();
        }
        return c(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(android.app.Activity r2, int r3) {
        /*
            java.lang.String r0 = "MicroMsg.ActionBarCompatHelper"
            if (r2 != 0) goto Lb
            r2 = 0
            java.lang.String r1 = "[getActionBarHeight] activity is null!"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)
            return r3
        Lb:
            boolean r1 = r2 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L20
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            androidx.appcompat.app.b r1 = r2.getSupportActionBar()
            if (r1 == 0) goto L2f
            androidx.appcompat.app.b r2 = r2.getSupportActionBar()
            int r2 = r2.l()
            goto L30
        L20:
            android.app.ActionBar r1 = r2.getActionBar()
            if (r1 == 0) goto L2f
            android.app.ActionBar r2 = r2.getActionBar()
            int r2 = r2.getHeight()
            goto L30
        L2f:
            r2 = 0
        L30:
            if (r2 > 0) goto L33
            r2 = r3
        L33:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
            java.lang.String r1 = "[getActionBarHeight] real:%s defaultVal:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: eo.a.b(android.app.Activity, int):int");
    }

    public static int c(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.m, typedValue, true) || context.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }
}
