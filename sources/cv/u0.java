package cv;

/* loaded from: classes7.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f206332d = new u0();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.h1 h1VarRa = bu0.x2.Ra();
        com.tencent.mm.storage.y0 y0VarG1 = h1VarRa.g1();
        if (y0VarG1 == null) {
            return;
        }
        ma5.h.a().i(new com.tencent.mm.storage.b1(h1VarRa, y0VarG1.field_orderFlag)).s(new com.tencent.mm.storage.a1(h1VarRa));
    }
}
