package c72;

/* loaded from: classes13.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(p1 p1Var) {
        super(1);
        this.f20096d = p1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e80.a1 a1Var;
        e80.c2 status = (e80.c2) obj;
        kotlin.jvm.internal.o.g(status, "status");
        boolean zB = kotlin.jvm.internal.o.b(status, e80.w1.f219707c);
        p1 p1Var = this.f20096d;
        if (zB && (a1Var = p1Var.f20132d) != null) {
            e80.a1.a(a1Var, null, 1, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(p1Var.f20130b, "dropBitmap StickerItemBehaviorStatus: " + status, null);
        return oh5.f0.f319900a;
    }
}
