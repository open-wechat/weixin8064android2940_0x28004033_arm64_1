package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import java.util.Map;

/* loaded from: classes7.dex */
public final class b extends l44.b0 {
    @Override // l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = context.getString(R.string.f46586a00);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        Map mapC;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null || (mapC = da.c(((tn0.e) aVar.f295734a.x(tn0.e.class)).f365978e, "content", null)) == null || (str = (String) mapC.get(".content")) == null) {
            return;
        }
        rn0.q qVarU = rn0.q.u(str);
        boolean zA = aVar.a();
        boolean z16 = zA || state == l44.b.AUTHORIZED;
        if (qVarU != null) {
            aVar.f295745l.setText(qVarU.f347423f);
            vu0.a aVarB = vu0.a.b();
            String str2 = qVarU.f347499y;
            ImageView imageView = aVar.f295743j;
            wu0.f fVar = new wu0.f();
            fVar.f417299t = true;
            fVar.f417296q = R.drawable.bpu;
            aVarB.h(str2, imageView, fVar.a());
        }
        if (zA) {
            aVar.f295746m.setVisibility(0);
            int iOrdinal = state.ordinal();
            if (iOrdinal == 0) {
                aVar.f295741h.setText(context.getString(R.string.jqw));
            } else if (iOrdinal == 1) {
                aVar.f295741h.setText(context.getString(R.string.jqx));
            } else if (iOrdinal == 2) {
                aVar.f295741h.setText(context.getString(R.string.jqv));
            } else if (iOrdinal == 3) {
                aVar.f295741h.setText(context.getString(R.string.jqu));
            }
        } else {
            aVar.f295746m.setVisibility(8);
            int iOrdinal2 = state.ordinal();
            if (iOrdinal2 == 0) {
                aVar.f295741h.setText(context.getString(R.string.f49085jr0));
            } else if (iOrdinal2 == 1) {
                aVar.f295741h.setText(context.getString(R.string.f49086jr1));
            } else if (iOrdinal2 == 2) {
                aVar.f295746m.setVisibility(0);
                aVar.f295741h.setText(context.getString(R.string.jqz));
            } else if (iOrdinal2 == 3) {
                aVar.f295741h.setText(context.getString(R.string.jqy));
            }
        }
        if (z16) {
            aVar.f295742i.setOnClickListener(new a(qVarU, context));
        } else {
            aVar.f295742i.setOnClickListener(null);
        }
    }
}
