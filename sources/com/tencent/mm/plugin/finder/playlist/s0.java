package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t1 t1Var) {
        super(0);
        this.f115516d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        jz jzVar;
        Context context = this.f115516d.f115524a;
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
