package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f114774e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(c75.s0 s0Var, String str) {
        super(1);
        this.f114773d = s0Var;
        this.f114774e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jz jzVar;
        String string;
        String string2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        String str = "";
        c75.s0 s0Var = this.f114773d;
        if (zBooleanValue) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                string = "";
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.a(string, "", strC, "square_card_friend_like_avatar_half", this.f114774e);
        } else {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            if (jzVar != null && (string2 = Integer.valueOf(jzVar.f126830m).toString()) != null) {
                str = string2;
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC2 = fx1.b.c();
            yc2.q1 q1Var = yc2.q1.f434282e;
            z3Var.b(str, strC2, "square_card_friend_like_avatar_half", this.f114774e);
        }
        return oh5.f0.f319900a;
    }
}
