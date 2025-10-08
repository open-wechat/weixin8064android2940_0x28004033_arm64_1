package cl2;

import com.tencent.mm.plugin.finder.feed.ol;
import com.tencent.mm.protocal.protobuf.FinderObject;
import sf2.j5;
import wq4.dc2;
import wq4.fx0;

/* loaded from: classes2.dex */
public final class m0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(fx0 source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // cl2.l0
    public j5 a() {
        dc2 dc2Var;
        fx0 data = this.f24708a;
        kotlin.jvm.internal.o.g(data, "data");
        if (!(data.getInteger(5) == 1) || (dc2Var = (dc2) data.getCustom(4)) == null) {
            return null;
        }
        return ol.f102801a.a(dc2Var);
    }

    public m0(int i16, long j16, int i17, dc2 lbsSection) {
        kotlin.jvm.internal.o.g(lbsSection, "lbsSection");
        fx0 fx0Var = this.f24708a;
        fx0Var.set(1, Long.valueOf(j16));
        fx0Var.set(0, Integer.valueOf(i16));
        fx0Var.set(2, new FinderObject());
        fx0Var.set(3, Integer.valueOf(i17));
        fx0Var.set(4, lbsSection);
        fx0Var.set(5, 1);
    }
}
