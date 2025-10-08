package k74;

import b94.a5;
import b94.l3;
import b94.n3;
import bv4.n0;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.j20;
import gf5.qz;
import kotlin.jvm.internal.o;
import urgen.ur_0025.UR_5769;
import vj.i9;
import vj.u9;
import vj.v9;

/* loaded from: classes2.dex */
public final class e extends i {
    public e(qz request) {
        o.g(request, "request");
        l lVar = new l();
        l3 l3VarIa = ((k8) ((i9) n0.c(i9.class))).Ia();
        boolean[] zArr = request.f243837v;
        if (l3VarIa != null) {
            request.f243833r = (j20) a5.d(UR_5769.UR_DB48(((n3) l3VarIa).getCppPointer(), request.f243832q), new j20());
            zArr[13] = true;
        }
        byte[] byteArray = request.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/like";
        lVar.f66577d = 7310;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("tingPostLike request appScene: ");
        sb6.append(request.f243831p);
        sb6.append(", listenId: ");
        sb6.append(request.getListenId());
        sb6.append(", categoryId: ");
        sb6.append(zArr[4] ? request.f243823e : "");
        sb6.append(", isCancel: ");
        sb6.append(request.f243824f);
        sb6.append(", type: ");
        sb6.append(request.f243826h);
        sb6.append(", finderFeedId: ");
        sb6.append(zArr[8] ? request.f243828m : "");
        sb6.append(", qqMusicSongId: ");
        sb6.append(request.f243829n);
        sb6.append(", qqMusicMid: ");
        sb6.append(zArr[10] ? request.f243830o : "");
        m2.j("MicroMsg.TingListenPostLikeCGI", sb6.toString(), null);
    }
}
