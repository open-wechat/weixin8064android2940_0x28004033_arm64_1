package rc2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.lx1;

/* loaded from: classes.dex */
public final class p2 implements n2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f344275a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderJumpInfo f344276b;

    public p2(int i16, FinderJumpInfo item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f344275a = i16;
        this.f344276b = item;
    }

    @Override // rc2.n2
    public String a() {
        return this.f344276b.getIcon_url();
    }

    @Override // rc2.n2
    public String b() {
        return this.f344276b.getJump_id();
    }

    @Override // rc2.n2
    public String c() {
        return this.f344276b.getWording();
    }

    @Override // rc2.n2
    public String d() {
        String icon_name = this.f344276b.getIcon_name();
        return icon_name == null ? "" : icon_name;
    }

    @Override // rc2.n2
    public lx1 e() {
        lx1 lx1Var = new lx1();
        lx1Var.set(0, Integer.valueOf(this.f344275a));
        lx1Var.set(2, new com.tencent.mm.protobuf.g(this.f344276b.toByteArray()));
        return lx1Var;
    }

    @Override // rc2.n2
    public oh5.l f() {
        return null;
    }

    @Override // rc2.n2
    public Object getData() {
        return this.f344276b;
    }

    @Override // rc2.n2
    public String getTitle() {
        return this.f344276b.getRecommend_reason();
    }

    @Override // rc2.n2
    public int getType() {
        return this.f344275a;
    }
}
