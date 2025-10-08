package bq;

import com.tencent.mm.sdk.platformtools.u2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s extends u2 {
    public s(t tVar, int i16) {
        super(i16);
    }

    @Override // com.tencent.mm.sdk.platformtools.u2
    public int g(Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj2;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }
}
