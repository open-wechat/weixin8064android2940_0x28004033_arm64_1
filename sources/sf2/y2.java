package sf2;

import wq4.qr1;

/* loaded from: classes.dex */
public final class y2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final qr1 f355685d;

    public y2(qr1 winnerInfo) {
        kotlin.jvm.internal.o.g(winnerInfo, "winnerInfo");
        this.f355685d = winnerInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        qr1 qr1Var = obj instanceof qr1 ? (qr1) obj : null;
        if (qr1Var == null) {
            return -1;
        }
        String string = qr1Var.getString(0);
        qr1 qr1Var2 = this.f355685d;
        return (kotlin.jvm.internal.o.b(string, qr1Var2.getString(0)) && kotlin.jvm.internal.o.b(qr1Var.getString(1), qr1Var2.getString(1))) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return y2.class.hashCode();
    }
}
