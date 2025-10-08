package com.tencent.mm.plugin.appbrand.widget.input;

import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes12.dex */
public final class i4 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f86233d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f86234e;

    /* renamed from: f, reason: collision with root package name */
    public de1.c f86235f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f86236g = new f4(this);

    public i4(EditText editText) {
        this.f86234e = false;
        this.f86234e = editText.isFocused();
        editText.setOnFocusChangeListener(this);
        this.f86233d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }

    public Editable a(Editable editable) {
        editable.setSpan(new g4(this), 0, editable.length(), 18);
        editable.setSpan(new h4(this), 0, editable.length(), 18);
        return editable;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        this.f86234e = z16;
        if (z16) {
            return;
        }
        this.f86233d.removeCallbacks(this.f86236g);
    }
}
