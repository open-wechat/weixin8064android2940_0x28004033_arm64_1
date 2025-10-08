package y62;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class lo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f431201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(to toVar) {
        super(0);
        this.f431201d = toVar;
    }

    @Override // di5.a
    public Object invoke() {
        to toVar = this.f431201d;
        int iIntValue = ((Number) ((kotlinx.coroutines.flow.g3) toVar.f431836s).getValue()).intValue();
        kotlinx.coroutines.flow.i2 i2Var = toVar.f431836s;
        if (iIntValue > 0) {
            TextView textViewR3 = toVar.R3();
            if (textViewR3 != null) {
                textViewR3.setText(xi0.l.a(xi0.m.f423963a, ((Number) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).intValue(), ":", false, false, false, 24, null));
            }
            TextView textViewR32 = toVar.R3();
            if (textViewR32 != null) {
                textViewR32.setVisibility(0);
            }
        } else if (((Number) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).intValue() == 0) {
            TextView textViewR33 = toVar.R3();
            if (textViewR33 != null) {
                textViewR33.setText(toVar.B3().getResources().getString(R.string.f47460nj4));
            }
            TextView textViewR34 = toVar.R3();
            if (textViewR34 != null) {
                textViewR34.setVisibility(0);
            }
        }
        if (((Number) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).intValue() > 0) {
            ((kotlinx.coroutines.flow.g3) i2Var).i(Integer.valueOf(((Number) r2.getValue()).intValue() - 1));
        }
        return oh5.f0.f319900a;
    }
}
