package cq;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;
import wq4.xd;
import wq4.yd;

/* loaded from: classes9.dex */
public final class a extends i {
    public a(int i16, int i17, List md5List, g gVar, g gVar2, int i18, kotlin.jvm.internal.i iVar) {
        i17 = (i18 & 2) != 0 ? 0 : i17;
        md5List = (i18 & 4) != 0 ? p0.f327427d : md5List;
        gVar = (i18 & 8) != 0 ? null : gVar;
        gVar2 = (i18 & 16) != 0 ? null : gVar2;
        o.g(md5List, "md5List");
        xd xdVar = new xd();
        yd ydVar = new yd();
        xdVar.f414213e = i16;
        xdVar.f414214f = new LinkedList(md5List);
        xdVar.f414215g = i17;
        xdVar.f414216h = gVar;
        xdVar.f414217i = gVar2;
        l lVar = new l();
        lVar.f66574a = xdVar;
        lVar.f66575b = ydVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmbatchemojidownload";
        lVar.f66577d = 697;
        k(lVar.a());
    }
}
