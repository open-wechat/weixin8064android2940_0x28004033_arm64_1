package dq4;

import android.content.Context;
import android.widget.CompoundButton;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.SpecialCheckBoxPreference;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import nt0.b2;
import nt0.n8;
import tw4.e1;

/* loaded from: classes7.dex */
public class f0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SpecialCheckBoxPreference f215577a;

    public f0(SpecialCheckBoxPreference specialCheckBoxPreference) {
        this.f215577a = specialCheckBoxPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        d3 d3Var;
        int id6 = compoundButton.getId();
        SpecialCheckBoxPreference specialCheckBoxPreference = this.f215577a;
        if (id6 == R.id.m78) {
            if (specialCheckBoxPreference.N != null) {
                if (((q3) n8.b().s()).M(specialCheckBoxPreference.N.h1())) {
                    b2.y0(specialCheckBoxPreference.N.h1(), true, true);
                    return;
                } else {
                    b2.q0(specialCheckBoxPreference.N.h1(), true, true);
                    return;
                }
            }
            return;
        }
        if (id6 == R.id.m77) {
            boolean z17 = !specialCheckBoxPreference.U;
            specialCheckBoxPreference.U = z17;
            if (specialCheckBoxPreference.R) {
                int i16 = !z17 ? 1 : 0;
                ((lv0.b0) n8.b().x()).f(new mm.a(specialCheckBoxPreference.Q, i16, 0));
                specialCheckBoxPreference.N.M2(i16);
                ((o3) n8.b().r()).o0(specialCheckBoxPreference.Q, specialCheckBoxPreference.N);
            }
            specialCheckBoxPreference.T();
            return;
        }
        if (id6 != R.id.m79 || (d3Var = specialCheckBoxPreference.N) == null) {
            return;
        }
        boolean zU2 = d3Var.u2();
        Context context = specialCheckBoxPreference.P;
        if (!zU2) {
            b2.b0(specialCheckBoxPreference.N);
            e1.S(context, context.getString(R.string.i65));
        } else {
            specialCheckBoxPreference.N.s3();
            b2.e0(specialCheckBoxPreference.N, true);
            e1.S(context, context.getString(R.string.i62));
        }
    }
}
