package xk3;

import com.tencent.mm.R;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes.dex */
public class d1 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TenpaySecureEditText f424465d;

    /* renamed from: e */
    public final /* synthetic */ e1 f424466e;

    public d1(e1 e1Var, TenpaySecureEditText tenpaySecureEditText) {
        this.f424466e = e1Var;
        this.f424465d = tenpaySecureEditText;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e1 e1Var = this.f424466e;
        TenpaySecureEditText tenpaySecureEditText = this.f424465d;
        return (tenpaySecureEditText == null || tenpaySecureEditText.getText().length() == 0) ? e1Var.getString(R.string.aee) : String.format(e1Var.getString(R.string.aec), tenpaySecureEditText.getText());
    }
}
