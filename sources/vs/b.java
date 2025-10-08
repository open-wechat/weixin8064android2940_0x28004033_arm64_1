package vs;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        String strJ = a3.j(R.string.f46489xd);
        o.f(strJ, "getString(...)");
        recordDataItem.set(i16 + 1, strJ);
        return true;
    }
}
