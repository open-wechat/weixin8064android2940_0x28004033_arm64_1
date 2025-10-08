package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f114866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(m5 m5Var) {
        super(1);
        this.f114866d = m5Var;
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
        m5 m5Var = this.f114866d;
        boolean z16 = false;
        boolean z17 = !aVar.b(0, view, m5Var.f114889s);
        boolean z18 = !aVar.b(1, view, m5Var.f114889s);
        if (z17 && z18) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
