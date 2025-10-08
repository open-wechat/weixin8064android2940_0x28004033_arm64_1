package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d7 f138102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(d7 d7Var) {
        super(1);
        this.f138102d = d7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        Object tag = view.getTag(R.id.iz_);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (!(bool != null ? bool.booleanValue() : false)) {
            view.setImportantForAccessibility(2);
            return "";
        }
        view.setImportantForAccessibility(1);
        d7 d7Var = this.f138102d;
        String string = d7Var.getString(R.string.jar);
        if (!(view.getAlpha() == 1.0f)) {
            return string;
        }
        return string + d7Var.getString(R.string.gjv);
    }
}
