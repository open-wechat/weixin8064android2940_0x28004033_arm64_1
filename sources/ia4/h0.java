package ia4;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class h0 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ l0 f268956a;

    public h0(l0 l0Var) {
        this.f268956a = l0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        MMEditText mMEditText = this.f268956a.f268972n;
        if (mMEditText != null) {
            mMEditText.m(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection;
        InputConnection inputConnection2;
        l0 l0Var = this.f268956a;
        MMEditText mMEditText = l0Var.f268972n;
        if (mMEditText != null && (inputConnection2 = mMEditText.getInputConnection()) != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(0, 67));
        }
        MMEditText mMEditText2 = l0Var.f268972n;
        if (mMEditText2 == null || (inputConnection = mMEditText2.getInputConnection()) == null) {
            return;
        }
        inputConnection.sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        l0.x(this.f268956a);
    }
}
