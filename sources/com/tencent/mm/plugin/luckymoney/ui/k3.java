package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class k3 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f138469d;

    public k3(l3 l3Var) {
        this.f138469d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        l3 l3Var = this.f138469d;
        return !l3Var.f138503e ? l3Var.getString(R.string.gjx) : ((Boolean) view.getTag(R.id.ozk)).booleanValue() ? l3Var.getString(R.string.gjy) : l3Var.getString(R.string.gjz);
    }
}
