package dz0;

import android.content.Context;
import com.tencent.mm.R;
import wq4.aj1;
import wq4.uw1;

/* loaded from: classes.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(di5.l lVar) {
        super(1);
        this.f217163d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uw1 uw1Var;
        aj1 aj1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f217163d.invoke(fVar);
        if (fVar != null && fVar.f66521b == -200279) {
            uw1 uw1Var2 = (uw1) fVar.f66523d;
            if ((uw1Var2 != null ? (aj1) uw1Var2.getCustom(3) : null) != null && (uw1Var = (uw1) fVar.f66523d) != null && (aj1Var = (aj1) uw1Var.getCustom(3)) != null) {
                int integer = aj1Var.getInteger(0);
                if (integer == 1) {
                    String string = aj1Var.getString(1);
                    String str = string != null ? string : "";
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg());
                    r1Var.g(str);
                    r1Var.m(R.string.l_e);
                    r1Var.a(true);
                    r1Var.l(xp2.b.f425843a);
                    r1Var.o();
                } else if (integer == 3) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    String string2 = aj1Var.getString(1);
                    tw4.u7.m(context, string2 != null ? string2 : "");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
