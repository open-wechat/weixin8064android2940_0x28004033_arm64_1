package p24;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public final String f323956a;

    /* renamed from: b */
    public final Queue f323957b = new LinkedList();

    public f(String str) {
        this.f323956a = str;
        ArrayList arrayListC = vp4.b.c(a3.f181960a, str);
        if (arrayListC == null || arrayListC.size() <= 0) {
            m2.e("MicroMsg.PushMessageExtension", "Parse Message Failed !", null);
            return;
        }
        for (int i16 = 0; i16 < arrayListC.size(); i16++) {
            Map map = ((vp4.b) arrayListC.get(i16)).f385382i;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    this.f323957b.offer((String) ((Map.Entry) it.next()).getValue());
                }
            }
        }
    }
}
