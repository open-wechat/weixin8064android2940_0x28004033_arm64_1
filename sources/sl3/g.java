package sl3;

import java.util.LinkedList;
import nt0.kc;
import wq4.ag;
import wq4.yf;
import wq4.zf;

/* loaded from: classes2.dex */
public final class g extends com.tencent.mm.modelbase.i {
    public g(LinkedList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zf zfVar = new zf();
        zfVar.f415963d = kc.e();
        yf yfVar = new yf();
        yfVar.f415139d = dataList;
        zfVar.f415964e = new com.tencent.mm.protobuf.g(yfVar.toByteArray());
        lVar.f66574a = zfVar;
        lVar.f66575b = new ag();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchuploaduserdatalist";
        lVar.f66577d = 7181;
        k(lVar.a());
    }
}
