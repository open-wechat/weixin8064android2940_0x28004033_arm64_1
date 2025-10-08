package m84;

import b94.e0;
import b94.m1;
import b94.n1;
import b94.p1;
import b94.u1;
import b94.w1;
import com.tencent.unit_rc.BaseObject;
import gf5.bc0;
import gf5.ua0;
import ho4.z;
import z74.b0;

/* loaded from: classes9.dex */
public final class t extends BaseObject implements e0 {

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f303583e = oh5.h.a(s.f303582d);

    /* renamed from: d, reason: collision with root package name */
    public boolean f303584d;

    public void g0() {
        m1 m1VarJ0;
        u1 u1VarA = w1.f13530d.a();
        n1 n1VarJ0 = u1VarA != null ? ((w1) u1VarA).j0(bc0.TingChatRoom) : null;
        if (n1VarJ0 == null || (m1VarJ0 = ((p1) n1VarJ0).j0()) == null || !(m1VarJ0 instanceof r)) {
            return;
        }
        b0 b0VarG0 = ((r) m1VarJ0).g0();
        z74.j jVar = b0VarG0 != null ? (z74.j) ((oh5.n) b0VarG0.f442422i).getValue() : null;
        if (this.f303584d && jVar != null) {
            jVar.f442485g = new z(jVar.f442483e);
        }
        if (jVar != null) {
            b94.j jVar2 = b94.j.f13472e;
            byte[] byteArray = new ua0().toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            jVar.s0(jVar2, byteArray);
        }
        if (jVar == null) {
            return;
        }
        jVar.f442488m = true;
    }
}
