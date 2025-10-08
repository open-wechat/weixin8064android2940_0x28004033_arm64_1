package y45;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.Objects;

/* loaded from: classes3.dex */
public class b1 extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMEditText f429775a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(MMEditText mMEditText, InputConnection inputConnection, boolean z16) {
        super(inputConnection, z16);
        this.f429775a = mMEditText;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i16) {
        g1 g1Var = this.f429775a.B;
        if (g1Var != null) {
            iw0.c cVar = (iw0.c) g1Var;
            cVar.getClass();
            Objects.toString(charSequence);
            if (!(charSequence == null || wk5.n0.K(charSequence))) {
                iw0.i iVar = cVar.f273141a;
                iVar.f273160g = true;
                iVar.i(51);
            }
        }
        return super.commitText(charSequence, i16);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        g1 g1Var = this.f429775a.B;
        if (g1Var != null) {
            iw0.c cVar = (iw0.c) g1Var;
            cVar.getClass();
            if (keyEvent != null) {
                keyEvent.toString();
                iw0.i iVar = cVar.f273141a;
                SpeechInputLayout speechInputLayout = iVar.f273156c;
                int curV2TStatus = speechInputLayout != null ? speechInputLayout.getCurV2TStatus() : 0;
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 67) {
                    iVar.f273160g = true;
                }
                if (keyCode != 0 && curV2TStatus >= 2) {
                    if (keyCode == 21 || keyCode == 22) {
                        iVar.i(53);
                    } else {
                        iVar.i(51);
                    }
                }
            }
        }
        return super.sendKeyEvent(keyEvent);
    }
}
