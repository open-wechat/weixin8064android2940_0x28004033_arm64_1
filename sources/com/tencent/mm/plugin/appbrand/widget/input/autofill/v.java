package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.content.Context;
import android.widget.ListView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class v extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public boolean f86094d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f86095e;

    public v(Context context, boolean z16) {
        super(context, null, R.attr.f35073e8);
        this.f86095e = z16;
        setCacheColorHint(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f86095e || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f86095e || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f86095e || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f86095e && this.f86094d) || super.isInTouchMode();
    }
}
