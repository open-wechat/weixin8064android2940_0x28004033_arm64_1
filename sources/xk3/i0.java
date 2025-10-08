package xk3;

import android.widget.TextView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes6.dex */
public class i0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TextView f424482d;

    /* renamed from: e */
    public final /* synthetic */ TenpaySecureEditText f424483e;

    public i0(k0 k0Var, TextView textView, TenpaySecureEditText tenpaySecureEditText) {
        this.f424482d = textView;
        this.f424483e = tenpaySecureEditText;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        TextView textView = this.f424482d;
        if (textView != null) {
            sb6.append(((Object) textView.getText()) + ",");
        }
        TenpaySecureEditText tenpaySecureEditText = this.f424483e;
        if (tenpaySecureEditText != null) {
            sb6.append(((Object) tenpaySecureEditText.getText()) + ",");
        }
        return sb6.toString();
    }
}
