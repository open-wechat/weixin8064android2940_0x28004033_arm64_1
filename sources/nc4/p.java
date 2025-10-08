package nc4;

import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f309974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.l lVar) {
        super(1);
        this.f309974d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f309974d.invoke(Integer.valueOf((int) (((Number) obj).floatValue() * 100)));
        return f0.f319900a;
    }
}
