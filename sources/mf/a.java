package mf;

import com.tenpay.miniapp.MiniAppSecureEditText;
import rd5.t0;

/* loaded from: classes12.dex */
public final class a implements MiniAppSecureEditText.OnPasswdInputListener {

    /* renamed from: a */
    public final /* synthetic */ f f304620a;

    public a(f fVar) {
        this.f304620a = fVar;
    }

    @Override // com.tenpay.miniapp.MiniAppSecureEditText.OnPasswdInputListener
    public final void onDone() {
        c listener = this.f304620a.getListener();
        if (listener != null) {
            h0 h0Var = (h0) listener;
            if (h0Var.f304663a.f304674f) {
                return;
            }
            ((t0) t0.f344539d).B(new g0(h0Var.f304663a));
        }
    }
}
