package gi1;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {
    public a(i iVar) {
    }

    public final b a(b playInfo) {
        o.g(playInfo, "playInfo");
        b bVar = new b();
        bVar.f394651d = playInfo.f394651d;
        com.tencent.mm.protobuf.g gVar = playInfo.f394652e;
        if (gVar != null) {
            bVar.f394652e = new com.tencent.mm.protobuf.g(gVar.g(), 0, playInfo.f394652e.f181696a.length);
        }
        bVar.f394653f = playInfo.f394653f;
        bVar.f394654g = playInfo.f394654g;
        bVar.f394655h = playInfo.f394655h;
        bVar.f394657m = playInfo.f394657m;
        bVar.f394656i = playInfo.f394656i;
        bVar.f394658n = playInfo.f394658n;
        bVar.f394659o = playInfo.f394659o;
        bVar.f394660p = playInfo.f394660p;
        bVar.f394661q = playInfo.f394661q;
        bVar.f394663r = playInfo.f394663r;
        bVar.f394662q2 = playInfo.f394662q2;
        bVar.f394664s = playInfo.f394664s;
        return bVar;
    }
}
