package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class m1 extends l44.b0 {
    @Override // l44.c
    public String b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String string = context.getString(R.string.l7a);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        Context context2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        LinearLayout linearLayout = aVar.f295742i;
        if (linearLayout == null || (context2 = linearLayout.getContext()) == null) {
            context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context2);
        n(context2, state, aVar, true);
        l(context2, state, aVar, true);
    }

    public final void l(Context context, l44.b state, l44.a aVar, boolean z16) {
        Map mapC;
        String str;
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        rn0.q qVar = aVar.f295734a;
        tn0.e eVar = qVar != null ? (tn0.e) qVar.x(tn0.e.class) : null;
        if (eVar == null || (mapC = da.c(eVar.f365978e, "content", null)) == null || (str = (String) mapC.get(".content")) == null || (qVarU = rn0.q.u(str)) == null) {
            return;
        }
        String string = qVarU.f347423f;
        TextView textView = aVar.f295745l;
        boolean z17 = true;
        if (string == null || wk5.n0.K(string)) {
            string = context.getString(z16 ? R.string.zb : R.string.za);
        }
        textView.setText(string);
        String str2 = qVarU.f347499y;
        String str3 = qVarU.f347439j;
        aVar.f295743j.setImageResource(R.raw.app_attach_file_icon_webpage);
        aVar.f295743j.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (!(str2 == null || wk5.n0.K(str2))) {
            vu0.a aVarB = vu0.a.b();
            ImageView imageView = aVar.f295743j;
            wu0.f fVar = new wu0.f();
            fVar.f417294o = R.raw.app_attach_file_icon_webpage;
            fVar.f417301v = true;
            fVar.f417281b = true;
            fVar.f417285f = au.a.b(str2);
            fVar.f417289j = 132;
            fVar.f417290k = 132;
            aVarB.h(str2, imageView, fVar.a());
        } else if (!x8.K0(aVar.f295735b)) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            aVar.f295743j.setImageBitmap(com.tencent.mm.modelimage.c2.ya().e0(null, aVar.f295735b, is4.a.g(context), false));
        }
        float fB = is4.a.b(context, 4);
        bv4.m mVarC = bv4.n0.c(cu.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yi1.e.f437041a.g(aVar.f295743j, fB, true, true);
        if (!aVar.a() && state != l44.b.AUTHORIZED) {
            z17 = false;
        }
        if (!z17) {
            aVar.f295742i.setOnClickListener(null);
            return;
        }
        if (z16) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).d(str3, -1, 3, new Object[0]);
        }
        aVar.f295742i.setOnClickListener(new l1(z16, str3, context));
    }

    public final void n(Context context, l44.b state, l44.a aVar, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(state, "state");
        if (aVar == null) {
            return;
        }
        if (aVar.a()) {
            int iOrdinal = state.ordinal();
            if (iOrdinal == 0) {
                aVar.f295741h.setText(context.getString(R.string.jqw));
                return;
            }
            if (iOrdinal == 1) {
                aVar.f295741h.setText(context.getString(R.string.jqx));
                return;
            } else if (iOrdinal == 2) {
                aVar.f295741h.setText(context.getString(R.string.jqv));
                return;
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                aVar.f295741h.setText(context.getString(R.string.jqu));
                return;
            }
        }
        int iOrdinal2 = state.ordinal();
        if (iOrdinal2 == 0) {
            aVar.f295741h.setText(context.getString(R.string.jr0));
            return;
        }
        if (iOrdinal2 == 1) {
            aVar.f295741h.setText(context.getString(R.string.jr1));
        } else if (iOrdinal2 == 2) {
            aVar.f295741h.setText(context.getString(R.string.jqz));
        } else {
            if (iOrdinal2 != 3) {
                return;
            }
            aVar.f295741h.setText(context.getString(R.string.jqy));
        }
    }
}
