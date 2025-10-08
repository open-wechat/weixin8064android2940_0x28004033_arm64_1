package n10;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class t implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f308144a;

    public t(i0 i0Var) {
        this.f308144a = i0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        try {
            this.f308144a.L3().e().m(text);
        } catch (Exception e16) {
            m2.n("MicroMsg.ForwardMsgPreviewKeyboardUIC", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        i0 i0Var = this.f308144a;
        InputConnection inputConnection = i0Var.L3().e().getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
        }
        InputConnection inputConnection2 = i0Var.L3().e().getInputConnection();
        if (inputConnection2 != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
        i0 i0Var = this.f308144a;
        i0Var.getClass();
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "setToSendTextColor: enable=%b", Boolean.valueOf(z16));
        if (z16) {
            i0Var.L3().e().setTextColor(i0Var.getActivity().getResources().getColor(R.color.f36246yi));
            return;
        }
        i0Var.L3().e().setTextColor(i0Var.getActivity().getResources().getColor(R.color.t_));
        m2.j("MicroMsg.ForwardMsgPreviewKeyboardUIC", "focusEdt: %s, %s", Boolean.FALSE, i0Var.L3().e());
        i0Var.L3().e().clearFocus();
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
