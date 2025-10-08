package jh3;

import android.text.method.NumberKeyListener;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;

/* loaded from: classes10.dex */
public class n extends NumberKeyListener {
    public n(MallFormView mallFormView) {
    }

    @Override // android.text.method.NumberKeyListener
    public char[] getAcceptedChars() {
        return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'x', 'X'};
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return 1;
    }
}
