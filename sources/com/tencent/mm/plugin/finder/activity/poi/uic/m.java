package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import dl.qu;
import fk2.f3;
import wq4.al2;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u0 u0Var) {
        super(1);
        this.f96257d = u0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String phone = (String) obj;
        kotlin.jvm.internal.o.g(phone, "phone");
        Bundle bundle = new Bundle();
        ShowPhoneMenuEvent showPhoneMenuEvent = new ShowPhoneMenuEvent();
        u0 u0Var = this.f96257d;
        Activity context = u0Var.getContext();
        qu quVar = showPhoneMenuEvent.f52124g;
        quVar.f213950a = context;
        quVar.f213951b = phone;
        quVar.f213953d = bundle;
        showPhoneMenuEvent.e();
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        com.tencent.mm.plugin.finder.activity.poi.ui.l lVar = com.tencent.mm.plugin.finder.activity.poi.ui.l.f96170e;
        long j16 = u0Var.f96285m;
        AppCompatActivity context2 = u0Var.getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kw5 kw5Var = u0Var.f96292t;
        f3.Ze(f3Var, lVar, j16, al2VarJ3, kw5Var != null ? kw5Var.getString(5) : null, u0Var.f96286n, u0Var.M3(), 0L, 64, null);
        return oh5.f0.f319900a;
    }
}
