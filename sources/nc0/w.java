package nc0;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.webkit.ValueCallback;
import com.tencent.mm.xwebutil.x0;

@cv4.b
/* loaded from: classes6.dex */
public class w extends bv4.w implements oc0.s {
    public void aa(boolean z16, boolean z17, boolean z18, boolean z19, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z26) throws Resources.NotFoundException {
        xn0.c.e(z16, z17, z18, z19, activity, str, str2, str3, str4, i16, valueCallback, valueCallback2, z26, "", 0, true, false);
    }

    public void da(boolean z16, boolean z17, boolean z18, boolean z19, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z26, String str5, boolean z27) {
        xn0.c.e(z16, z17, z18, z19, activity, str, str2, str3, str4, i16, valueCallback, valueCallback2, z26, str5, 0, z27, false);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        x0.c();
    }
}
