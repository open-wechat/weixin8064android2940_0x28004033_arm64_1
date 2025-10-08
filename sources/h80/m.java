package h80;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.Map;

@cv4.b
/* loaded from: classes.dex */
public class m extends w implements i80.q {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (a3.q()) {
            oh5.g gVar = pk3.b.f327990a;
            pk3.f fVar = pk3.f.f327994b;
            Map jsApiList = (Map) ((oh5.n) pk3.b.f327990a).getValue();
            kotlin.jvm.internal.o.g(jsApiList, "jsApiList");
            HashMap map = (HashMap) pk3.f.f327995c;
            map.clear();
            map.putAll(jsApiList);
        }
    }
}
