package bh3;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes.dex */
public class m0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16049d;

    public m0(ComposeUI composeUI) {
        this.f16049d = composeUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            EditText editText = this.f16049d.f145631r;
            editText.setSelection(editText.getText().length());
        }
    }
}
