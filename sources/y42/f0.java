package y42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f429532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FinderJumpInfo finderJumpInfo) {
        super(1);
        this.f429532d = finderJumpInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.getJump_id(), this.f429532d.getJump_id()));
    }
}
