package oe1;

import android.text.method.NumberKeyListener;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeView;

/* loaded from: classes7.dex */
public class b extends NumberKeyListener {
    public b(EditVerifyCodeView editVerifyCodeView) {
    }

    @Override // android.text.method.NumberKeyListener
    public char[] getAcceptedChars() {
        return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return 3;
    }
}
