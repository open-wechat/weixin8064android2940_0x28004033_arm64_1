package oz2;

import android.widget.EditText;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes.dex */
public class a4 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactLabelUI f323268a;

    public a4(ContactLabelUI contactLabelUI) {
        this.f323268a = contactLabelUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        EditText editText;
        ContactLabelUI contactLabelUI = this.f323268a;
        tw4.f3 f3Var = contactLabelUI.f134810f;
        if (f3Var == null || (editText = f3Var.M) == null) {
            return;
        }
        contactLabelUI.hideVKB(editText);
    }
}
