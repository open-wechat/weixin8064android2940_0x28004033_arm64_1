package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class ef extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rf f116733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(rf rfVar) {
        super(0);
        this.f116733d = rfVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity context = this.f116733d.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        return Integer.valueOf(jzVar != null ? jzVar.f126828i : 0);
    }
}
