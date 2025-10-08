package dq;

import wq4.zv4;

/* loaded from: classes10.dex */
public final class i0 extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final r f215361b;

    /* renamed from: c, reason: collision with root package name */
    public zv4 f215362c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215363d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f215364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(r groupInfo) {
        super(2);
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        this.f215361b = groupInfo;
    }

    @Override // dq.u0
    public boolean a(Object obj) {
        if (equals(obj) && (obj instanceof i0)) {
            i0 i0Var = (i0) obj;
            zv4 zv4Var = i0Var.f215362c;
            Integer numValueOf = zv4Var != null ? Integer.valueOf(zv4Var.f416409d) : null;
            zv4 zv4Var2 = this.f215362c;
            if (kotlin.jvm.internal.o.b(numValueOf, zv4Var2 != null ? Integer.valueOf(zv4Var2.f416409d) : null)) {
                zv4 zv4Var3 = i0Var.f215362c;
                String str = zv4Var3 != null ? zv4Var3.f416410e : null;
                zv4 zv4Var4 = this.f215362c;
                if (kotlin.jvm.internal.o.b(str, zv4Var4 != null ? zv4Var4.f416410e : null)) {
                    zv4 zv4Var5 = i0Var.f215362c;
                    String str2 = zv4Var5 != null ? zv4Var5.f416411f : null;
                    zv4 zv4Var6 = this.f215362c;
                    if (kotlin.jvm.internal.o.b(str2, zv4Var6 != null ? zv4Var6.f416411f : null)) {
                        zv4 zv4Var7 = i0Var.f215362c;
                        String str3 = zv4Var7 != null ? zv4Var7.f416412g : null;
                        zv4 zv4Var8 = this.f215362c;
                        if (kotlin.jvm.internal.o.b(str3, zv4Var8 != null ? zv4Var8.f416412g : null)) {
                            zv4 zv4Var9 = i0Var.f215362c;
                            String str4 = zv4Var9 != null ? zv4Var9.f416414i : null;
                            zv4 zv4Var10 = this.f215362c;
                            if (kotlin.jvm.internal.o.b(str4, zv4Var10 != null ? zv4Var10.f416414i : null)) {
                                zv4 zv4Var11 = i0Var.f215362c;
                                String str5 = zv4Var11 != null ? zv4Var11.f416415m : null;
                                zv4 zv4Var12 = this.f215362c;
                                if (kotlin.jvm.internal.o.b(str5, zv4Var12 != null ? zv4Var12.f416415m : null) && i0Var.f215363d == this.f215363d) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // dq.u0
    public boolean equals(Object obj) {
        return super.equals(obj) && (obj instanceof i0) && kotlin.jvm.internal.o.b(((i0) obj).f215361b.c(), this.f215361b.c());
    }
}
