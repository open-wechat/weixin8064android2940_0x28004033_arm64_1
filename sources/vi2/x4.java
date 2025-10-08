package vi2;

import android.widget.LinearLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f382444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(z4 z4Var) {
        super(2);
        this.f382444d = z4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        z4 z4Var = this.f382444d;
        if (str != null) {
            String str2 = wk5.n0.y(str, z4Var.f382466n, false) ? z4Var.f382466n : "";
            di5.p pVar = z4Var.f382462g;
            if (pVar != null) {
                pVar.invoke(str, str2);
            }
        }
        LinearLayout linearLayout = z4Var.f382459d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        z4Var.f382465m = -1;
        z4Var.f382466n = "";
        if (str == null) {
            str = "";
        }
        z4Var.B3(1, str, iIntValue);
        return oh5.f0.f319900a;
    }
}
