package hp2;

import wq4.bd5;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bd5 f264189d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(bd5 bd5Var) {
        super(4);
        this.f264189d = bd5Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String coverUrl = (String) obj;
        String fullCoverUrl = (String) obj2;
        String shareCoverUrl = (String) obj3;
        int iIntValue = ((Number) obj4).intValue();
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        kotlin.jvm.internal.o.g(fullCoverUrl, "fullCoverUrl");
        kotlin.jvm.internal.o.g(shareCoverUrl, "shareCoverUrl");
        bd5 bd5Var = this.f264189d;
        bd5Var.f395464d = coverUrl;
        bd5Var.f395465e = fullCoverUrl;
        bd5Var.f395472o = shareCoverUrl;
        bd5Var.f395466f = iIntValue;
        return oh5.f0.f319900a;
    }
}
