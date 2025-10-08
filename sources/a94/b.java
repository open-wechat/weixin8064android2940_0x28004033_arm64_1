package a94;

import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppTransparentUI;
import f03.h0;
import i40.g0;
import io.flutter.embedding.engine.systemchannels.TextInputChannel;
import io.flutter.plugin.editing.WxKeyboardAction;

/* loaded from: classes12.dex */
public class b implements WxKeyboardAction {
    public b(TingPostLiteAppTransparentUI tingPostLiteAppTransparentUI) {
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean hideKeyboard() {
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.b();
        return false;
    }

    @Override // io.flutter.plugin.editing.WxKeyboardAction
    public boolean showKeyboard(View view, TextInputChannel.WxInputConfiguration wxInputConfiguration) {
        ((i) ((g0) n0.c(g0.class))).getClass();
        boolean zE = h0.f224825a.e(view, wxInputConfiguration);
        if (wxInputConfiguration == null) {
            return true;
        }
        return zE;
    }
}
