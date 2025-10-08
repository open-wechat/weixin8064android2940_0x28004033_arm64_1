package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f121493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar) {
        super(0);
        this.f121493d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        jz jzVar;
        Activity context = this.f121493d.e().f121521a;
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            return jzVar.J3();
        }
        return null;
    }
}
