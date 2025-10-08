package r80;

import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import ms4.g;
import zq.q;

@cv4.b
/* loaded from: classes.dex */
public class e extends w implements s80.e {
    public ms4.f aa(String str) {
        ls4.b bVar = ls4.b.f300282b;
        int iIndexOf = str.indexOf("@");
        if (iIndexOf < 0) {
            m2.e("MicroMsg.RoomServiceFactory", "get NotNullChatRoom %s", str);
            return new g();
        }
        String strSubstring = str.substring(iIndexOf);
        HashMap map = ls4.b.f300282b.f300283a;
        ms4.f fVar = map.containsKey(strSubstring) ? (ms4.f) map.get(strSubstring) : null;
        if (fVar == null) {
            Iterator it = ((zq.e) ((zq.c) zq.g.f(ms4.e.class)).all()).iterator();
            while (it.hasNext()) {
                q qVar = (q) it.next();
                if (qVar.hasKey(strSubstring)) {
                    fVar = ((ms4.e) qVar.get()).get();
                }
            }
        }
        ms4.f fVar2 = fVar;
        return fVar2 == null ? new g() : fVar2;
    }
}
