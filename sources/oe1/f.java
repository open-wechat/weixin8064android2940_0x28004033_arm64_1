package oe1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeViewNew;
import rd5.t0;

/* loaded from: classes8.dex */
public class f implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ EditVerifyCodeViewNew f318880d;

    public f(EditVerifyCodeViewNew editVerifyCodeViewNew) {
        this.f318880d = editVerifyCodeViewNew;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f318880d.b();
            return;
        }
        EditVerifyCodeViewNew editVerifyCodeViewNew = this.f318880d;
        editVerifyCodeViewNew.getClass();
        ((t0) t0.f344539d).B(new h(editVerifyCodeViewNew));
    }
}
