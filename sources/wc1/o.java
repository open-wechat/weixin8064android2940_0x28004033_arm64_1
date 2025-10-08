package wc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f390444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390445e;

    public o(int i16, WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390444d = i16;
        this.f390445e = wAGameRecordShareUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        StringBuilder sb6 = new StringBuilder("app_brand_game_record_education_flag_");
        int i16 = this.f390444d;
        sb6.append(i16);
        String string = sb6.toString();
        boolean zI = r4.G().i(string, false);
        f0 f0Var2 = null;
        m2.j("MicroMsg.WAGameRecordShareUI", "hy: scene " + i16 + " is shown education " + zI, null);
        h0 h0Var = new h0();
        int i17 = zI ? R.layout.f44131ez : R.layout.f44130ey;
        long j16 = 2;
        if (i16 == 1) {
            h0Var.f292782d = "{\"sharetype\": 1}";
        } else if (i16 != 2) {
            j16 = i16 != 3 ? 1000L : 1L;
        } else {
            h0Var.f292782d = "{\"sharetype\": 2}";
        }
        long j17 = j16;
        if (!zI || i16 == 3) {
            WAGameRecordShareUI wAGameRecordShareUI = this.f390445e;
            o3 o3Var = new o3(wAGameRecordShareUI, 2, 0);
            View viewInflate = LayoutInflater.from(wAGameRecordShareUI).inflate(i17, (ViewGroup) null);
            String string2 = (i16 == 1 || i16 == 2) ? wAGameRecordShareUI.getString(R.string.a1s) : i16 != 3 ? null : zI ? wAGameRecordShareUI.getString(R.string.a1t) : wAGameRecordShareUI.getString(R.string.a1u);
            String string3 = i16 == 3 ? zI ? wAGameRecordShareUI.getString(R.string.a1q) : wAGameRecordShareUI.getString(R.string.a1r) : null;
            TextView textView = (TextView) viewInflate.findViewById(R.id.d9t);
            f0 f0Var3 = f0.f319900a;
            if (string2 != null) {
                textView.setText(string2);
                textView.setVisibility(0);
                f0Var = f0Var3;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.d9n);
            if (string3 != null) {
                textView2.setText(string3);
                textView2.setVisibility(0);
                f0Var2 = f0Var3;
            }
            if (f0Var2 == null) {
                textView2.setVisibility(8);
            }
            o3Var.j(viewInflate);
            o3Var.w(wAGameRecordShareUI.getString(R.string.f46425vi));
            o3Var.v(1);
            o3Var.F = new n(wAGameRecordShareUI, j17, h0Var, o3Var);
            o3Var.t(wAGameRecordShareUI.N6(i17));
            o3Var.A();
            wAGameRecordShareUI.Q6(602L, j17, 1, 1, (String) h0Var.f292782d);
            r4.G().C(string, true);
        }
    }
}
