package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import io.flutter.embedding.engine.systemchannels.TextInputChannel;
import io.flutter.plugin.editing.WxKeyboardAction;

/* loaded from: classes12.dex */
public class z0 implements WxKeyboardAction {
    public z0(WxaLiteAppIsolateTaskUI wxaLiteAppIsolateTaskUI) {
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean hideKeyboard() {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.b();
        return false;
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean showKeyboard(View view, TextInputChannel.WxInputConfiguration wxInputConfiguration) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        boolean zE = f03.h0.f224825a.e(view, wxInputConfiguration);
        if (wxInputConfiguration == null) {
            return true;
        }
        return zE;
    }
}
