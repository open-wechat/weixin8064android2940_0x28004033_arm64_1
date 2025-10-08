package ba2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import i72.u1;
import qb2.h4;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f13734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13735e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, Context context) {
        super(1);
        this.f13734d = nVar;
        this.f13735e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean boolValueOf;
        int iIntValue = ((Number) obj).intValue();
        n nVar = this.f13734d;
        qb2.m mVar = ((p2) nVar.f13811h.m().a(p2.class)).f443991u;
        n92.c cVar = nVar.f13811h;
        if (mVar == null) {
            h4 h4Var = ((d4) cVar.m().a(d4.class)).Y;
            if (h4Var != null) {
                int i16 = h4Var.f334440g;
                int i17 = h4Var.f334441h;
                String str = h4Var.f334442i;
                if (str == null) {
                    str = "";
                }
                mVar = new qb2.m(i16, i17, str, h4Var.f334447n, h4Var.f334446m, h4Var.f334443j, h4Var.f334448o);
            } else {
                mVar = null;
            }
        }
        if (mVar != null) {
            qb2.m mVar2 = new qb2.m(mVar.f334611a, mVar.f334612b, mVar.f334613c, mVar.f334614d, mVar.f334615e, mVar.f334616f, mVar.f334617g);
            h4 h4Var2 = ((d4) cVar.m().a(d4.class)).Y;
            if (!(h4Var2 != null && h4Var2.f334448o == iIntValue)) {
                mVar2.f334617g = iIntValue;
                h4 h4Var3 = ((d4) cVar.m().a(d4.class)).Y;
                Boolean boolValueOf2 = h4Var3 != null ? Boolean.valueOf(h4Var3.i()) : null;
                h4 h4Var4 = ((d4) cVar.m().a(d4.class)).Y;
                if (h4Var4 != null) {
                    boolValueOf = Boolean.valueOf(h4Var4.f334438e == 7);
                } else {
                    boolValueOf = null;
                }
                int i18 = uk.b.f373543a;
                m2.j("VisitorPkPanelWidget", "onMicLayoutSelect isBattleFinish: " + boolValueOf2 + " isBattlePublicityFinish: " + boolValueOf, null);
                u1 u1Var = (u1) cVar.getController(u1.class);
                if (u1Var != null) {
                    Boolean bool = Boolean.TRUE;
                    if (kotlin.jvm.internal.o.b(boolValueOf2, bool) || kotlin.jvm.internal.o.b(boolValueOf, bool)) {
                        u1 u1Var2 = (u1) cVar.getController(u1.class);
                        if (u1Var2 != null) {
                            u1Var2.S3(mVar2, new a(nVar));
                        }
                    } else {
                        b bVar = new b(this.f13735e, iIntValue, u1Var, nVar);
                        ((p2) u1Var.business(p2.class)).f443991u = mVar2;
                        ld2.u.d(u1Var, null, null, new i72.n1(1, u1Var, mVar2, bVar, null), 3, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
