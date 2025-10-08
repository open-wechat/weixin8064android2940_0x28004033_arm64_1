package cj2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(long j16) {
        super(1);
        this.f24202d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getId() == this.f24202d);
    }
}
