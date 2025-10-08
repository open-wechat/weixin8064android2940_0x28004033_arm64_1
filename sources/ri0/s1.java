package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u1 f346224d;

    /* renamed from: e */
    public final /* synthetic */ int f346225e;

    /* renamed from: f */
    public final /* synthetic */ int f346226f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(u1 u1Var, int i16, int i17) {
        super(0);
        this.f346224d = u1Var;
        this.f346225e = i16;
        this.f346226f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = this.f346224d.f346243o;
        if (w1Var != null) {
            StringBuilder sb6 = new StringBuilder("updateDrawSize: [");
            int i16 = this.f346225e;
            sb6.append(i16);
            sb6.append(',');
            int i17 = this.f346226f;
            sb6.append(i17);
            sb6.append(']');
            m2.j("LiveVisitorRenderer", sb6.toString(), null);
            w1Var.f346260e = i16;
            w1Var.f346261f = i17;
        }
        return oh5.f0.f319900a;
    }
}
