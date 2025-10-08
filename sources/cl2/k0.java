package cl2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import fk2.f3;
import sf2.j5;
import wq4.fx0;

/* loaded from: classes2.dex */
public final class k0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(fx0 source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // cl2.l0
    public j5 a() {
        FinderItem finderItemA;
        fx0 fx0Var = this.f24708a;
        BaseFinderFeed baseFinderFeedP = null;
        if (fx0Var.getInteger(5) == 0 && (finderItemA = y.f24742a.a(fx0Var)) != null) {
            baseFinderFeedP = dl2.t.f214868a.p(finderItemA);
            if (fx0Var.getBoolean(8)) {
                baseFinderFeedP.I1(true);
            }
        }
        return baseFinderFeedP;
    }

    public k0(int i16, long j16, FinderObject finderObject, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        ((f3) bv4.n0.c(f3.class)).Fe(finderObject);
        fx0 fx0Var = this.f24708a;
        fx0Var.set(1, Long.valueOf(j16));
        fx0Var.set(0, Integer.valueOf(i16));
        fx0Var.set(2, finderObject);
        fx0Var.set(3, Integer.valueOf(i17));
        fx0Var.set(5, 0);
        fx0Var.set(8, Boolean.valueOf(z16));
    }

    public /* synthetic */ k0(int i16, long j16, FinderObject finderObject, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, j16, finderObject, i17, (i18 & 16) != 0 ? false : z16);
    }
}
