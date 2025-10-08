package rc2;

import wq4.lx1;
import wq4.w12;

/* loaded from: classes.dex */
public final class o2 implements n2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f344268a;

    /* renamed from: b, reason: collision with root package name */
    public final w12 f344269b;

    public o2(int i16, w12 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f344268a = i16;
        this.f344269b = item;
    }

    @Override // rc2.n2
    public String a() {
        return this.f344269b.getString(3);
    }

    @Override // rc2.n2
    public String b() {
        return "";
    }

    @Override // rc2.n2
    public String c() {
        return this.f344269b.getString(4);
    }

    @Override // rc2.n2
    public String d() {
        String string = this.f344269b.getString(6);
        return string == null ? "" : string;
    }

    @Override // rc2.n2
    public lx1 e() {
        lx1 lx1Var = new lx1();
        lx1Var.set(0, Integer.valueOf(this.f344268a));
        lx1Var.set(2, new com.tencent.mm.protobuf.g(this.f344269b.toByteArray()));
        return lx1Var;
    }

    @Override // rc2.n2
    public oh5.l f() {
        return null;
    }

    @Override // rc2.n2
    public Object getData() {
        return this.f344269b;
    }

    @Override // rc2.n2
    public String getTitle() {
        return this.f344269b.getString(2);
    }

    @Override // rc2.n2
    public int getType() {
        return this.f344268a;
    }
}
