package dw0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class q0 implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String str2;
        String str3 = strArr[0];
        str3.getClass();
        if (!str3.equals("//voicetrymore") || strArr.length <= 1 || (str2 = strArr[1]) == null) {
            return false;
        }
        int iO = x8.O(str2, 1);
        wk.q0.f392616t = iO == 1;
        m2.j("MicroMsg.SubCoreVoice", "summervoicetrymore enable[%d]", Integer.valueOf(iO));
        return true;
    }
}
