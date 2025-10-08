package vs;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import hs.a0;
import kotlin.jvm.internal.o;
import ww.v0;

/* loaded from: classes7.dex */
public final class f extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strT;
        String string;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        if (bVarM != null) {
            ((ww.h) ((a0) n0.c(a0.class))).getClass();
            boolean zA = v0.f417734a.a(bVarM);
            String str = "";
            int i16 = recordDataItem.f329097d;
            if (zA) {
                recordDataItem.set(i16 + 2, 8);
                int i17 = bVarM.f17155e;
                bn4.a aVar = (bn4.a) bVarM.getCustom(i17 + 8);
                if (aVar != null && (strT = aVar.t()) != null) {
                    str = strT;
                }
                recordDataItem.n0(str);
                int i18 = bVarM.f437858d;
                recordDataItem.set(i16 + 0, bVarM.getString(i18 + 2));
                recordDataItem.set(i16 + 1, bVarM.getString(i18 + 3));
                bn4.a aVar2 = (bn4.a) bVarM.getCustom(i17 + 8);
                recordDataItem.set(i16 + 11, Long.valueOf(aVar2 != null ? aVar2.getLong(aVar2.f437857d + 0) : 0L));
            } else {
                recordDataItem.set(i16 + 2, 1);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(a3.j(R.string.f46404uv));
                sb6.append(' ');
                bn4.b bVarM2 = cVar.m();
                if (bVarM2 != null && (string = bVarM2.getString(bVarM2.f437858d + 2)) != null) {
                    str = string;
                }
                sb6.append(str);
                recordDataItem.set(i16 + 1, sb6.toString());
            }
        }
        return true;
    }
}
