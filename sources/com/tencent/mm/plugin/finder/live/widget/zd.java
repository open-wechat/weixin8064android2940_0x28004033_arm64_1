package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class zd implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f113786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f113787b;

    public zd(fe feVar, String str) {
        this.f113786a = feVar;
        this.f113787b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        fe feVar = this.f113786a;
        boolean z16 = true;
        feVar.S(true);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        Context context = feVar.f111497e;
        if (i16 == 0 && fVar.f66521b == 0) {
            tw4.u7.i(context, context.getResources().getString(R.string.ddi), R.raw.icons_filled_done);
            di5.p pVar = feVar.f111805J;
            if (pVar == null) {
                return null;
            }
            pVar.invoke(Boolean.TRUE, this.f113787b);
            return f0Var;
        }
        String str = fVar.f66522c;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        tw4.u7.g(context, z16 ? context.getResources().getString(R.string.ddh) : fVar.f66522c);
        return f0Var;
    }
}
