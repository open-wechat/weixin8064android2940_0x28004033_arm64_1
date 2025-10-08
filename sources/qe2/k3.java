package qe2;

import com.tencent.mm.R;
import dz0.w6;
import pp2.f5;
import tw4.u7;
import wq4.aj1;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aj1 f336203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f336204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f336205f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(aj1 aj1Var, String str, di5.l lVar) {
        super(0);
        this.f336203d = aj1Var;
        this.f336204e = str;
        this.f336205f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        aj1 aj1Var = this.f336203d;
        int integer = aj1Var.getInteger(0);
        String str2 = this.f336204e;
        if (integer == 1) {
            String string = aj1Var.getString(1);
            str = (string == null || string.length() == 0) ^ true ? string : null;
            if (str != null) {
                str2 = str;
            }
            kotlin.jvm.internal.o.d(str2);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(((w6) ((f5) bv4.n0.c(f5.class))).Xg());
            r1Var.g(str2);
            r1Var.m(R.string.l_e);
            r1Var.a(true);
            r1Var.l(xp2.b.f425843a);
            r1Var.o();
        } else if (integer == 2) {
            di5.l lVar = this.f336205f;
            if (lVar != null) {
                lVar.invoke(aj1Var);
            }
        } else if (integer == 3) {
            String string2 = aj1Var.getString(1);
            str = (string2 == null || string2.length() == 0) ^ true ? string2 : null;
            if (str != null) {
                str2 = str;
            }
            kotlin.jvm.internal.o.d(str2);
            u7.m(com.tencent.mm.sdk.platformtools.a3.f181960a, str2);
        }
        return oh5.f0.f319900a;
    }
}
