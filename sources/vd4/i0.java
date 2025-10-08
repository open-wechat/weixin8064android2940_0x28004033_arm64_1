package vd4;

import android.util.Size;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f381030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f381032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f381033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(n0 n0Var, int i16, int i17, ByteBuffer byteBuffer) {
        super(0);
        this.f381030d = n0Var;
        this.f381031e = i16;
        this.f381032f = i17;
        this.f381033g = byteBuffer;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f381030d;
        r1 r1Var = n0Var.f381071l;
        if (r1Var != null) {
            r1Var.E(0);
        }
        lm0.c cVar = n0Var.f381072m;
        if (cVar != null) {
            r1 r1Var2 = n0Var.f381071l;
            int i16 = this.f381032f;
            int i17 = this.f381031e;
            if (r1Var2 != null) {
                r1Var2.w(i17, i16);
            }
            r1 r1Var3 = n0Var.f381071l;
            if (r1Var3 != null) {
                r1Var3.s(90);
            }
            r1 r1Var4 = n0Var.f381071l;
            if (r1Var4 != null) {
                r1Var4.j(false);
            }
            yc4.v.aa().f269436p = new Size(i17, i16);
            r1 r1Var5 = n0Var.f381071l;
            if (r1Var5 != null) {
                r1Var5.y(this.f381033g, i17, i16);
            }
            n0Var.i(cVar);
        }
        return oh5.f0.f319900a;
    }
}
