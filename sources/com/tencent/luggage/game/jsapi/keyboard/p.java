package com.tencent.luggage.game.jsapi.keyboard;

import android.view.KeyEvent;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.widget.input.p3;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class p implements p3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28778a;

    public p(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText) {
        this.f28778a = wAGamePanelInputEditText;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p3
    public boolean a(String str) {
        WeakHashMap weakHashMap = o1.f235921a;
        WAGamePanelInputEditText wAGamePanelInputEditText = this.f28778a;
        if (!a1.b(wAGamePanelInputEditText)) {
            return false;
        }
        if ("[DELETE_EMOTION]".equalsIgnoreCase(str)) {
            wAGamePanelInputEditText.getClass();
            wAGamePanelInputEditText.dispatchKeyEvent(new KeyEvent(0, 67));
            wAGamePanelInputEditText.dispatchKeyEvent(new KeyEvent(1, 67));
        } else {
            wAGamePanelInputEditText.append(str);
        }
        return true;
    }
}
