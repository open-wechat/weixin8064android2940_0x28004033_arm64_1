package d35;

import android.text.Editable;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f207833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(1);
        this.f207833d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s25.j jVar;
        t25.c cVar;
        boolean z16;
        fs2.q qVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.y yVar = (x25.y) state.a(x25.y.class);
        if (yVar != null && (jVar = yVar.f419662b) != null && ((z16 = (cVar = jVar.f351532h) instanceof u25.d))) {
            u25.d dVar = z16 ? (u25.d) cVar : null;
            String str = (dVar == null || (qVar = dVar.f369208b) == null) ? null : qVar.f233099a;
            if (str == null) {
                str = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeleteSearchQueryAfterSelectStrictDupUIC", "originQuery: ".concat(str), null);
            if (!x8.K0(str)) {
                boolean zA = wk5.n0.A(wk5.n0.q0(str).toString(), " ", false, 2, null);
                f fVar = this.f207833d;
                if (zA) {
                    fVar.E3();
                } else {
                    Editable text = fVar.J3().getText();
                    kotlin.jvm.internal.o.f(text, "getText(...)");
                    String string = wk5.n0.q0(text).toString();
                    String string2 = string != null ? wk5.n0.q0(wk5.i0.r(string, str, "", false)).toString() : null;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeleteSearchQueryAfterSelectStrictDupUIC", "query: " + string2, null);
                    int length = string2 != null ? string2.length() : 0;
                    if (length > 0) {
                        fVar.J3().setText(string2);
                        fVar.J3().setSelection(length);
                    } else {
                        fVar.J3().getText().clear();
                        fVar.J3().clearFocus();
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
