package us;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        String str = (String) simpleMsgInfo.getTagValue("imgPath");
        if (str == null) {
            str = "";
        }
        String strFa = ((q0) ((z5) n0.c(z5.class))).fa(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.j(R.string.f46353tf));
        sb6.append(strFa != null ? strFa : "");
        recordDataItem.set(i16 + 1, sb6.toString());
        return true;
    }
}
