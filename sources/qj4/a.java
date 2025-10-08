package qj4;

import android.text.TextUtils;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.y0;
import gj4.y2;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a */
    public static final String[] f337610a = {"cache", "publicCache"};

    public static boolean a(y2 y2Var, y0 y0Var) {
        if (y0Var != null && y2Var != null && !TextUtils.isEmpty(y2Var.f247564i)) {
            String[] strArr = f337610a;
            for (int i16 = 0; i16 < 2; i16++) {
                String str = strArr[i16];
                if (str.equalsIgnoreCase(y2Var.f247564i)) {
                    y0Var.j5(y2Var, str.concat(":not in white list"), null);
                    return true;
                }
            }
        }
        return false;
    }
}
