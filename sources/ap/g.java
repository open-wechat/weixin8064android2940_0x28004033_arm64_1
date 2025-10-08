package ap;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f8362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8363e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderObject finderObject, int i16) {
        super(1);
        this.f8362d = finderObject;
        this.f8363e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new e(this.f8362d.getId(), this.f8363e);
    }
}
