package wc1;

import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.pluginsdk.ui.span.d0;
import tw4.u7;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390451d;

    public t(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390451d = wAGameRecordShareUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390451d;
        Button button = wAGameRecordShareUI.f84958n;
        if (button == null) {
            kotlin.jvm.internal.o.o("shareButton");
            throw null;
        }
        Button button2 = wAGameRecordShareUI.f84957m;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("stashButton");
            throw null;
        }
        wAGameRecordShareUI.P6(button, button2);
        TextView textView = wAGameRecordShareUI.f84959o;
        if (textView == null) {
            kotlin.jvm.internal.o.o("shareText");
            throw null;
        }
        d0 d0Var = new d0(wAGameRecordShareUI.getString(R.string.a1o));
        x90.u uVar = (x90.u) n0.c(x90.u.class);
        Object obj = u3.j.f369215a;
        d0Var.b(((w90.e) uVar).ga("", u3.f.a(wAGameRecordShareUI, R.color.f36137vo), u3.f.a(wAGameRecordShareUI, R.color.BW_0_Alpha_0_2), true, new r(wAGameRecordShareUI)), 7, 16, 18);
        textView.setText(d0Var);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        u7.h(wAGameRecordShareUI, wAGameRecordShareUI.getResources().getString(R.string.a1n));
    }
}
