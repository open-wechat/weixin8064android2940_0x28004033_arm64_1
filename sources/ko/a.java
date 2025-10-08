package ko;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class a implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if (strArr.length <= 1) {
            return false;
        }
        if (x8.O(strArr[1], 0) > 0) {
            com.tencent.mm.plugin.hardcoder.a.f133788f = true;
        } else {
            com.tencent.mm.plugin.hardcoder.a.f133788f = false;
        }
        return true;
    }
}
