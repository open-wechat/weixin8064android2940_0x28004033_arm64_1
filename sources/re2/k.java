package re2;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f344593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(s sVar) {
        super(0);
        this.f344593d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar;
        xd2.x xVar;
        tr1 tr1Var;
        s sVar = this.f344593d;
        sVar.f344616t--;
        String str = sVar.f344608i;
        boolean z16 = str == null || str.length() == 0;
        tb2.e eVar = sVar.f344604e;
        if (!z16) {
            String str2 = sVar.f344608i;
            xd2.x xVar2 = ((z2) eVar.a(z2.class)).f336339m;
            if (kotlin.jvm.internal.o.b(str2, (xVar2 == null || (tr1Var = xVar2.f422778d) == null) ? null : tr1Var.getString(0)) && (xVar = ((z2) eVar.a(z2.class)).f336339m) != null) {
                xVar.f422776b = sVar.f344616t;
            }
        }
        int i16 = sVar.f344616t;
        if (i16 >= 0) {
            if (sVar.f344607h == null) {
                m2.j(sVar.f344606g, "viewCallback is empty!", null);
            }
            xd2.x xVar3 = ((z2) eVar.a(z2.class)).f336339m;
            if ((xVar3 != null && xVar3.f422775a == 1) && (bVar = sVar.f344607h) != null) {
                String strA = xi0.l.a(xi0.m.f423963a, i16, ":", false, false, false, 24, null);
                c0 c0Var = (c0) bVar;
                m2.j(c0Var.f344568m, "updateCountDown remainTime:".concat(strA), null);
                FrameLayout frameLayoutZ = c0Var.z();
                if (frameLayoutZ != null) {
                    frameLayoutZ.post(new a0(c0Var));
                }
                TextView textViewX = c0Var.x();
                if (textViewX != null) {
                    textViewX.setVisibility(0);
                }
                TextView textViewX2 = c0Var.x();
                if (textViewX2 != null) {
                    textViewX2.setText(strA);
                }
            }
            aj0.c.e(sVar.f344605f, aj0.b.f3774k3, null, 2, null);
        }
        int i17 = sVar.f344616t;
        if (i17 <= 0) {
            sVar.s(i17);
        }
        return f0.f319900a;
    }
}
