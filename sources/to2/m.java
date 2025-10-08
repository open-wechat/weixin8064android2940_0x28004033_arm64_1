package to2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f366296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar) {
        super(1);
        this.f366296d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(((w1) ((oh5.n) this.f366296d.f366366o).getValue()).C3(4, it.getId()));
    }
}
