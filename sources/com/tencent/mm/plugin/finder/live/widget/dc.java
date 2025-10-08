package com.tencent.mm.plugin.finder.live.widget;

import android.widget.PopupWindow;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class dc implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic f111562d;

    public dc(ic icVar) {
        this.f111562d = icVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        HashMap map = ic.f112070h;
        ic icVar = this.f111562d;
        map.put(icVar.f112071a.f111331i, Boolean.FALSE);
        icVar.f112071a.f111327e.invoke();
    }
}
