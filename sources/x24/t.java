package x24;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class t implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSearchUI f419570d;

    public t(ContactSearchUI contactSearchUI) {
        this.f419570d = contactSearchUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 66) {
            return false;
        }
        ContactSearchUI contactSearchUI = this.f419570d;
        if (x8.K0(contactSearchUI.f162524e.getText().toString().trim())) {
            return false;
        }
        contactSearchUI.K6();
        return false;
    }
}
