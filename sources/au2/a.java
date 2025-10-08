package au2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class a extends i {
    public a(LinkedList linkedList) {
        yt2.b bVar = new yt2.b();
        yt2.d dVar = new yt2.d();
        yt2.a aVar = new yt2.a();
        aVar.f439355d = linkedList;
        bVar.f439358d = aVar;
        l lVar = new l();
        lVar.f66574a = bVar;
        lVar.f66575b = dVar;
        lVar.f66577d = 4647;
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/batchgetcontentinfobycontentid";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        Object[] objArr = new Object[1];
        objArr[0] = linkedList != null ? Integer.valueOf(linkedList.size()) : null;
        m2.j("MicroMsg.CgiGetInteractiveMsgContentRequest", "contentIdList\u3002size: %d", objArr);
    }
}
