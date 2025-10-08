package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(b7 b7Var) {
        super(0);
        this.f101176d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f101176d.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        return new fn2.c(jzVar != null ? jzVar.J3() : null);
    }
}
