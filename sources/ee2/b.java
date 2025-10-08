package ee2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.l3;
import org.json.JSONException;
import pp2.qa;
import yc2.h4;
import yc2.i4;
import yc2.p4;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f220591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.b f220592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f220593f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f220594g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, xd2.b bVar, g gVar, int i16) {
        super(0);
        this.f220591d = z16;
        this.f220592e = bVar;
        this.f220593f = gVar;
        this.f220594g = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        xd2.b bVar;
        if (this.f220591d && (bVar = this.f220592e) != null) {
            l3 l3Var = this.f220593f.f220618h;
            if (l3Var != null) {
                l3Var.K1(bVar);
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4 h4Var = yc2.h0.f433913i;
            h4Var.T.f434255h = bVar.f422611b;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            long j16 = bVar.f422612c;
            p4 p4Var = h4Var.T;
            p4Var.f434256i = j16;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            p4Var.f434257j = bVar.f422613d;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            p4Var.f434254g = bVar.f422610a;
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        h4 h4Var2 = yc2.h0.f433913i;
        h4Var2.p();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        p4 p4Var2 = h4Var2.T;
        int i16 = this.f220594g;
        p4Var2.f434258k = i16;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        p4Var2.f434252e = System.currentTimeMillis();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434011p, String.valueOf(i16), null, 4, null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).lc();
        return oh5.f0.f319900a;
    }
}
