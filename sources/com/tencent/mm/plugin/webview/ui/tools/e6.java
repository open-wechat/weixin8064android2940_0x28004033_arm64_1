package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes6.dex */
public class e6 extends com.tencent.mm.pluginsdk.ui.span.w {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f174055m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(a6 a6Var, NeatTextView neatTextView, View.OnTouchListener onTouchListener, String str) {
        super(neatTextView, onTouchListener);
        this.f174055m = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.w, com.tencent.neattextview.textview.view.i, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zOnTouch = super.onTouch(view, motionEvent);
        if (zOnTouch) {
            com.tencent.mm.sdk.platformtools.m2.j("MMNeatTouchListener", "terry h5 apply click", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16337, this.f174055m, 1, 1);
        }
        return zOnTouch;
    }
}
