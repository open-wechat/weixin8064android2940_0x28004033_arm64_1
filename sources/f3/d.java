package f3;

import android.graphics.Typeface;
import android.text.Spannable;
import b3.p;
import di5.r;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import w2.g1;
import z2.k;

/* loaded from: classes12.dex */
public final class d extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Spannable f225746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f225747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Spannable spannable, r rVar) {
        super(3);
        this.f225746d = spannable;
        this.f225747e = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        g1 spanStyle = (g1) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        o.g(spanStyle, "spanStyle");
        b3.r rVar = spanStyle.f388522c;
        if (rVar == null) {
            rVar = b3.r.f11484i;
        }
        p pVar = spanStyle.f388523d;
        p pVar2 = new p(pVar != null ? pVar.f11478a : 0);
        b3.q qVar = spanStyle.f388524e;
        this.f225746d.setSpan(new k((Typeface) this.f225747e.E(spanStyle.f388525f, rVar, pVar2, new b3.q(qVar != null ? qVar.f11479a : 1))), iIntValue, iIntValue2, 33);
        return f0.f319900a;
    }
}
