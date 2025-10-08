package as;

import bs.a0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.HashSet;

@cv4.b
/* loaded from: classes6.dex */
public class s extends bv4.w implements a0 {
    public int aa(String str) {
        String[] strArr = g3.f179013a;
        if (!oj.C()) {
            return g3.n(str, false);
        }
        String strO = g3.o(str);
        int i16 = -1;
        for (int i17 = 0; i17 < 12; i17++) {
            if (g3.f179013a[i17].equals(strO)) {
                i16 = i17;
            }
        }
        return i16 != -1 ? g3.f179022j[i16] : R.raw.app_attach_file_icon_unknow_dark;
    }

    public boolean da(String str) {
        String[] strArr = g3.f179013a;
        if (x8.K0(str)) {
            return false;
        }
        return ((HashSet) g3.f179015c).contains(str);
    }

    public boolean fa(String str, String str2) {
        boolean z16;
        String[] strArr = g3.f179016d;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                m2.j("MicroMsg.QQBrowserHelper", "isSupportMimeType is false : mimeType:%s", str);
                z16 = false;
                break;
            }
            if (strArr[i16].equals(str)) {
                m2.j("MicroMsg.QQBrowserHelper", "isSupportMimeType is true : mimeType:%s", str);
                z16 = true;
                break;
            }
            i16++;
        }
        return z16 && !str2.equals("rm");
    }
}
