package qd2;

import bv4.n0;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.b15;
import wq4.cu2;
import wq4.la0;
import wq4.rh0;
import wq4.tm6;
import wq4.vm3;

/* loaded from: classes3.dex */
public final class m0 extends t {
    public int A;
    public int B;
    public int C;
    public String D;
    public la0 E;
    public la0 F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f335605J;
    public String K;
    public int L;
    public rh0 M;
    public tm6 N;
    public LinkedList P;

    /* renamed from: v, reason: collision with root package name */
    public cu2 f335606v;

    /* renamed from: w, reason: collision with root package name */
    public long f335607w;

    /* renamed from: x, reason: collision with root package name */
    public String f335608x;

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f335609y;

    /* renamed from: z, reason: collision with root package name */
    public int f335610z;

    public m0(cu2 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f335606v = data;
        this.f335607w = data.getLong(0);
        this.f335608x = this.f335606v.getString(1);
        this.f335609y = this.f335606v.getList(2);
        this.f335610z = this.f335606v.getInteger(3);
        this.A = this.f335606v.getInteger(4);
        this.B = this.f335606v.getInteger(5);
        this.C = this.f335606v.getInteger(6);
        this.D = this.f335606v.getString(7);
        this.E = (la0) this.f335606v.getCustom(8);
        this.F = (la0) this.f335606v.getCustom(9);
        this.G = this.f335606v.getInteger(10);
        this.H = this.f335606v.getInteger(11);
        this.I = this.f335606v.getInteger(12);
        this.f335605J = this.f335606v.getString(13);
        this.K = this.f335606v.getString(15);
        this.L = -1;
        this.M = (rh0) this.f335606v.getCustom(20);
        this.f335606v.getString(23);
        this.f335606v.getString(14);
        this.f335606v.getInteger(18);
        this.N = (tm6) this.f335606v.getCustom(33);
        this.P = this.f335606v.getList(35);
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.g a() {
        return this.f335624e;
    }

    @Override // dz0.sa
    public com.tencent.mm.protobuf.f b() {
        return this.f335606v;
    }

    @Override // dz0.sa
    public long c() {
        return this.f335623d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof m0) && ((m0) obj).f335607w == this.f335607w) ? 0 : -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(m0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
        return this.f335607w == ((m0) obj).f335607w;
    }

    public final rh0 g() {
        rh0 rh0Var = this.M;
        if (rh0Var != null) {
            m2.j("MicroMsg.ShopWindowShelfProductItem", "availableExclusiveInfo " + ah0.b0.g(rh0Var), null);
        }
        if (!((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_live_disable_shopping_exclusive_price, false) && rh0Var != null) {
            if (rh0Var.getBoolean(0)) {
                return rh0Var;
            }
        }
        return null;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f335607w;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        return Long.hashCode(this.f335607w);
    }

    public final int i() {
        vm3 vm3Var;
        vm3 vm3Var2 = (vm3) this.f335606v.getCustom(45);
        boolean z16 = false;
        if (vm3Var2 != null && vm3Var2.getInteger(0) == 1) {
            z16 = true;
        }
        return (!z16 || (vm3Var = (vm3) this.f335606v.getCustom(45)) == null) ? this.f335606v.getInteger(40) : vm3Var.getInteger(2);
    }

    public final b15 j() {
        vm3 vm3Var;
        b15 b15Var;
        vm3 vm3Var2 = (vm3) this.f335606v.getCustom(45);
        boolean z16 = false;
        if (vm3Var2 != null && vm3Var2.getInteger(0) == 1) {
            z16 = true;
        }
        return (!z16 || (vm3Var = (vm3) this.f335606v.getCustom(45)) == null || (b15Var = (b15) vm3Var.getCustom(4)) == null) ? (b15) this.f335606v.getCustom(71) : b15Var;
    }

    public final int k() {
        vm3 vm3Var;
        vm3 vm3Var2 = (vm3) this.f335606v.getCustom(45);
        boolean z16 = false;
        if (vm3Var2 != null && vm3Var2.getInteger(0) == 1) {
            z16 = true;
        }
        return (!z16 || (vm3Var = (vm3) this.f335606v.getCustom(45)) == null) ? this.f335606v.getInteger(36) : vm3Var.getInteger(3);
    }

    public final String m() {
        String string;
        vm3 vm3Var = (vm3) this.f335606v.getCustom(45);
        boolean z16 = false;
        if (vm3Var != null && vm3Var.getInteger(0) == 1) {
            z16 = true;
        }
        if (z16) {
            vm3 vm3Var2 = (vm3) this.f335606v.getCustom(45);
            if (vm3Var2 == null || (string = vm3Var2.getString(1)) == null) {
                return "";
            }
        } else {
            string = this.f335606v.getString(31);
            if (string == null) {
                return "";
            }
        }
        return string;
    }

    public String toString() {
        return "ShopWindowShelfProductItem(product_id=" + this.f335607w + ", title=" + this.f335608x + ", stock=" + this.f335610z + ", product_button_status:" + k() + ", market_price=" + this.A + ", selling_price=" + this.B + ", status=" + this.C + ", is_promoting=" + this.G + ", platform_id=" + this.H + ", list_id=" + this.I + ", extra_data=" + this.f335605J + ", button_wording=" + this.K + ", origin_price=" + this.L + ')';
    }
}
