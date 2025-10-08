package us;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import java.util.Set;
import kotlin.jvm.internal.o;
import mx0.a0;
import mx0.b0;
import nt0.b2;
import ox0.i2;

/* loaded from: classes7.dex */
public final class d extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String string;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        rn4.a aVar = new rn4.a();
        int i16 = simpleMsgInfo.f236587d;
        aVar.fromXml(simpleMsgInfo.getString(i16 + 13));
        int iR = aVar.r();
        Set set = b2.f314095a;
        boolean zC3 = d3.C3(iR);
        int i17 = recordDataItem.f329097d;
        if (zC3) {
            recordDataItem.set(i17 + 2, 16);
            recordDataItem.set(i17 + 1, simpleMsgInfo.getString(i16 + 13));
        } else if (d3.d4(aVar.getUsername())) {
            String strMa = ((i2) ((b0) n0.c(b0.class))).ma(aVar.x(), "openim_card_type_name", a0.TYPE_WORDING);
            recordDataItem.set(i17 + 2, 1);
            if (strMa == null || wk5.n0.K(strMa)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(a3.f181960a.getString(R.string.f46418vb));
                String nickname = aVar.getNickname();
                if (wk5.n0.K(nickname)) {
                    nickname = aVar.k();
                    if (wk5.n0.K(nickname)) {
                        nickname = aVar.getFromUsername();
                    }
                }
                sb6.append(nickname);
                string = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder("[");
                sb7.append(strMa);
                sb7.append(']');
                String nickname2 = aVar.getNickname();
                if (wk5.n0.K(nickname2)) {
                    nickname2 = aVar.k();
                    if (wk5.n0.K(nickname2)) {
                        nickname2 = aVar.getFromUsername();
                    }
                }
                sb7.append(nickname2);
                string = sb7.toString();
            }
            recordDataItem.set(i17 + 1, string);
        } else {
            recordDataItem.set(i17 + 2, 1);
            StringBuilder sb8 = new StringBuilder();
            sb8.append(a3.f181960a.getString(R.string.f46418vb));
            String nickname3 = aVar.getNickname();
            if (wk5.n0.K(nickname3)) {
                nickname3 = aVar.k();
                if (wk5.n0.K(nickname3)) {
                    nickname3 = aVar.getFromUsername();
                }
            }
            sb8.append(nickname3);
            recordDataItem.set(i17 + 1, sb8.toString());
        }
        return true;
    }
}
