package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes.dex */
public final class i5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f76513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f76514b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f76515c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k5 f76517e;

    public i5(Activity activity, EditText editText, c0 c0Var, int i16, k5 k5Var) {
        this.f76513a = activity;
        this.f76514b = editText;
        this.f76515c = c0Var;
        this.f76516d = i16;
        this.f76517e = k5Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Object systemService = this.f76513a.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        EditText editText = this.f76514b;
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        if (z16) {
            this.f76515c.a(this.f76516d, this.f76517e.r("ok", ph5.c1.h(new oh5.l(MimeTypes.BASE_TYPE_TEXT, editText.getText().toString()))));
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiEditTextWithPopForm", "dialog click is ok:" + z16, null);
    }
}
