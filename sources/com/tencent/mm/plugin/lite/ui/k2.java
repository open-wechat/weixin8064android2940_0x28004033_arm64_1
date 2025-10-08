package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import io.flutter.embedding.engine.systemchannels.TextInputChannel;
import io.flutter.plugin.editing.WxKeyboardAction;

/* loaded from: classes12.dex */
public class k2 implements WxKeyboardAction {
    public k2(WxaLiteAppTransparentLiteUI wxaLiteAppTransparentLiteUI) {
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean hideKeyboard() {
        f03.h0.f224825a.b();
        return false;
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean showKeyboard(View view, TextInputChannel.WxInputConfiguration wxInputConfiguration) {
        boolean zE = f03.h0.f224825a.e(view, wxInputConfiguration);
        if (wxInputConfiguration == null) {
            return true;
        }
        return zE;
    }
}
