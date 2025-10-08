package b50;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes.dex */
public final class s0 implements p53.a1 {
    @Override // p53.a1
    public String ua(Map map, String str, Bundle bundle) {
        String str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".content");
        return (map == null || (str2 = (String) map.get(sb6.toString())) == null) ? "" : str2;
    }
}
