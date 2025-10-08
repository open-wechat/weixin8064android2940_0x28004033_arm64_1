package v95;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import rd5.t0;
import rd5.u0;

/* loaded from: classes10.dex */
public class n implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380507d;

    public n(WcPayKeyboard wcPayKeyboard) {
        this.f380507d = wcPayKeyboard;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 66 || keyEvent.getAction() != 0) {
            return false;
        }
        String text = this.f380507d.f200445J.getText();
        m2.j("MicroMsg.WcPayKeyBoard", "click enter, code: %s text:%s", Integer.valueOf(this.f380507d.K), text);
        WcPayKeyboard wcPayKeyboard = this.f380507d;
        u uVar = wcPayKeyboard.H;
        if (uVar != null) {
            if (wcPayKeyboard.N != null) {
                String inputConnectionText = wcPayKeyboard.getInputConnectionText();
                m2.j("MicroMsg.WcPayKeyBoard", "click enter, realText:%s", inputConnectionText);
                WcPayKeyboard wcPayKeyboard2 = this.f380507d;
                u uVar2 = wcPayKeyboard2.H;
                int i17 = wcPayKeyboard2.K;
                vm4.j jVar = ((gf4.f) uVar2).f238059a;
                if (jVar != null) {
                    jVar.b(i17, inputConnectionText);
                }
                g0.INSTANCE.c(29733, 1, 2);
            } else {
                int i18 = wcPayKeyboard.K;
                vm4.j jVar2 = ((gf4.f) uVar).f238059a;
                if (jVar2 != null) {
                    jVar2.b(i18, text);
                }
                g0.INSTANCE.c(29733, 1, 1);
            }
        }
        WcPayKeyboard wcPayKeyboard3 = this.f380507d;
        wcPayKeyboard3.L = text;
        de5.c cVar = wcPayKeyboard3.M;
        if (cVar != null) {
            cVar.cancel(false);
            this.f380507d.M = null;
        }
        WcPayKeyboard wcPayKeyboard4 = this.f380507d;
        u0 u0Var = t0.f344539d;
        m mVar = new m(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        wcPayKeyboard4.M = t0Var.z(mVar, 30000L, false);
        this.f380507d.K = 0;
        return true;
    }
}
