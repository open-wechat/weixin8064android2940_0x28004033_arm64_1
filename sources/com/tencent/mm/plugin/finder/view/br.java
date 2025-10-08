package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes15.dex */
public final class br extends kotlin.jvm.internal.q implements di5.a {
    public final /* synthetic */ tw4.g4 C;
    public final /* synthetic */ qb2.fd D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(tw4.g4 g4Var, qb2.fd fdVar) {
        super(0);
        this.C = g4Var;
        this.D = fdVar;
    }

    @Override // di5.a
    public Object invoke() {
        tw4.g4 g4Var = this.C;
        if (g4Var.findItem(154) == null) {
            qb2.fd fdVar = this.D;
            if (!kotlin.jvm.internal.o.b(fdVar.a(), nt0.w1.s())) {
                String strA = fdVar.a();
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (!kotlin.jvm.internal.o.b(strA, np2.c.e(context)) && !kotlin.jvm.internal.o.b(fdVar.a(), nt0.w1.l())) {
                    g4Var.i(154, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47373d61), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.icons_filled_reply, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
