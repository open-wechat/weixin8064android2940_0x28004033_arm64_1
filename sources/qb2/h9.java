package qb2;

import java.util.List;

/* loaded from: classes13.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f334456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(List list) {
        super(1);
        this.f334456d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(!i9.a(((Number) obj).intValue(), this.f334456d));
    }
}
