package b50;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes.dex */
public class e1 implements p53.a1 {
    @Override // p53.a1
    public String ua(Map map, String str, Bundle bundle) {
        if (map == null) {
            return null;
        }
        boolean z16 = x8.f182599a;
        String str2 = (String) map.get(str + ".title");
        return str2 == null ? "" : str2;
    }
}
