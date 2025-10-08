package te;

import android.content.res.Configuration;
import android.util.DisplayMetrics;

/* loaded from: classes11.dex */
public class a implements c {
    @Override // te.c
    public DisplayMetrics a(DisplayMetrics displayMetrics, Configuration configuration) {
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        return displayMetrics2;
    }
}
