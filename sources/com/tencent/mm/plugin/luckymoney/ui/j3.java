package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class j3 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f138423d;

    public j3(l3 l3Var) {
        this.f138423d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View view = (View) obj;
        if (!((Boolean) view.getTag(R.id.iz_)).booleanValue()) {
            view.setImportantForAccessibility(2);
            return "";
        }
        view.setImportantForAccessibility(1);
        l3 l3Var = this.f138423d;
        String string = l3Var.getString(R.string.jar);
        if (view.getAlpha() != 1.0f) {
            return string;
        }
        return string + l3Var.getString(R.string.gjv);
    }
}
