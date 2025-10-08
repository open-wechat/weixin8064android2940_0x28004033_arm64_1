package pa0;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import vj.j9;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class v3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f326091d;

    public v3(a4 a4Var) {
        this.f326091d = a4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nk2 nk2Var;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        a4 a4Var = this.f326091d;
        a4Var.getClass();
        if (aVar == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleTingTaskBarRecommendData path: ");
        sb6.append(aVar.f99561e);
        sb6.append(", ctrlType: ");
        com.tencent.mm.protobuf.g byteString = null;
        ra raVar = aVar.f99559c;
        sb6.append(raVar != null ? Integer.valueOf(raVar.field_ctrType) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(aVar.f99561e, "Listen.SlideOver")) {
            j9 j9Var = (j9) bv4.n0.c(j9.class);
            if (raVar != null && (nk2Var = raVar.N) != null) {
                byteString = nk2Var.getByteString(7);
            }
            a4Var.f325916f.postValue(((e4) j9Var).da(byteString));
        }
    }
}
