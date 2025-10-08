package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f114741d = new g0();

    public g0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        Context context = view.getContext();
        if (!(context instanceof MMActivity) || ((MMActivity) context).isPaused()) {
            return Boolean.FALSE;
        }
        cg2.a aVar = cg2.a.f23645a;
        boolean z16 = false;
        boolean z17 = !aVar.b(0, view, 0.5f);
        boolean z18 = !aVar.b(1, view, 0.5f);
        if (z17 && z18) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
