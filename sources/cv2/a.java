package cv2;

import android.os.Bundle;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import xt2.b;

/* loaded from: classes2.dex */
public final class a extends ru2.a {
    public a(Bundle atInfo) {
        o.g(atInfo, "atInfo");
        xt2.a aVar = new xt2.a();
        b bVar = new b();
        aVar.f427606e = new g(atInfo.getByteArray("context"));
        aVar.f427605d = atInfo.getString("contentId");
        aVar.f427607f = atInfo.getInt("limit", 50);
        l lVar = new l();
        lVar.f66574a = aVar;
        lVar.f66575b = bVar;
        lVar.f66577d = 4712;
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getreminduserlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiGetAtSomeoneList", "RemindUserList\u3002content_id: %s", aVar.f427605d);
    }
}
