package y42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f429529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(t tVar) {
        super(1);
        this.f429529d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(!this.f429529d.f429711g.contains(Integer.valueOf(it.hashCode())));
    }
}
