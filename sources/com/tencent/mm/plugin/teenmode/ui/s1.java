package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.da;
import java.util.Map;

/* loaded from: classes7.dex */
public final class s1 extends l44.b0 {
    @Override // l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return "\u672a\u77e5\u7c7b\u578b";
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        String str;
        rn0.q qVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        tn0.e eVar = (aVar == null || (qVar = aVar.f295734a) == null) ? null : (tn0.e) qVar.x(tn0.e.class);
        if (eVar != null) {
            Map mapC = da.c(eVar.f365978e, "content", null);
            TextView textView = aVar.f295745l;
            if (mapC == null || (str = (String) mapC.get(".msg.appmsg.title")) == null) {
                str = "";
            }
            textView.setText(str);
        }
    }
}
