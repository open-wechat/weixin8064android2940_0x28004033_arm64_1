package y42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f429731d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getBusiness_type() == 49);
    }
}
