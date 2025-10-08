package us;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        int i17 = simpleMsgInfo.f236587d;
        int i18 = i16 + 1;
        recordDataItem.set(i18, simpleMsgInfo.getString(i17 + 13));
        String string = simpleMsgInfo.getString(i17 + 12);
        int i19 = i8.f183483g2;
        if (!x8.K0(string) && string.contains("announcement@all")) {
            recordDataItem.set(i18, a3.f181960a.getString(R.string.mem) + '\n' + recordDataItem.getString(i18));
        }
        return true;
    }
}
