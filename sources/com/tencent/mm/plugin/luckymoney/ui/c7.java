package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d7 f138130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(d7 d7Var) {
        super(1);
        this.f138130d = d7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        d7 d7Var = this.f138130d;
        if (!d7Var.f138176e) {
            return d7Var.getString(R.string.gjx);
        }
        Object tag = view.getTag(R.id.ozk);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        return bool != null ? bool.booleanValue() : false ? d7Var.getString(R.string.gjy) : d7Var.getString(R.string.gjz);
    }
}
