package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p5 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public static com.tencent.mm.pluginsdk.ui.span.b1 f160179d;

    /* renamed from: e, reason: collision with root package name */
    public static y45.n f160180e;

    /* renamed from: f, reason: collision with root package name */
    public static TextView f160181f;

    public static void a() {
        SnsMethodCalculate.markStartTimeMs("removeActionDown", "com.tencent.mm.plugin.sns.ui.MMOnTouchListener");
        com.tencent.mm.pluginsdk.ui.span.b1 b1Var = f160179d;
        if (b1Var != null) {
            b1Var.setIsPressed(false);
            f160181f.invalidate();
            f160181f = null;
            f160179d = null;
        }
        y45.n nVar = f160180e;
        if (nVar != null) {
            nVar.getClass();
            f160181f.invalidate();
            f160181f = null;
            f160180e = null;
        }
        SnsMethodCalculate.markEndTimeMs("removeActionDown", "com.tencent.mm.plugin.sns.ui.MMOnTouchListener");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c0  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.p5.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
