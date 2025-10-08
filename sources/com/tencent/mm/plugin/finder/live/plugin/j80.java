package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Message;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class j80 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ q80 f107059a;

    public j80(q80 q80Var) {
        this.f107059a = q80Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.obj;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        int i16 = msg.what;
        q80 q80Var = this.f107059a;
        if (i16 == 1) {
            q80Var.w1().setText(str);
        } else {
            if (i16 != 2) {
                return;
            }
            Object value = ((oh5.n) q80Var.f107951q).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((TextView) value).setText(str);
        }
    }
}
