package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import dz0.na;
import nt0.kc;
import wq4.k91;

/* loaded from: classes.dex */
public final class c9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o9 f110542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(o9 o9Var) {
        super(1);
        this.f110542d = o9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k91 it = (k91) obj;
        kotlin.jvm.internal.o.g(it, "it");
        o9 o9Var = this.f110542d;
        o9Var.getClass();
        o9Var.A = it.getInteger(2);
        com.tencent.mm.sdk.platformtools.m2.j(o9Var.f110846d, "updateVisitorRole chooseType:" + o9Var.A, null);
        int i16 = o9Var.A;
        if (i16 == 10001) {
            na naVar = (na) bv4.n0.c(na.class);
            AppCompatActivity activity = o9Var.getActivity();
            Intent intent = new Intent();
            intent.putExtra("KEY_ALIAS_VISITOR_NICKNAME", it.getString(0));
            intent.putExtra("KEY_ALIAS_VISITOR_AVATAR", it.getString(1));
            intent.putExtra("KEY_SOURCE", o9Var.getIntent().getIntExtra("KEY_SOURCE", 0));
            intent.putExtra("KEY_REPORT_TO_SVR_SCENE", o9Var.f110864y);
            intent.putExtra("KEY_REPORT_TO_SVR_TS", kc.a() - o9Var.f110865z);
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).yc(activity, intent, 1);
        } else if (o9Var.f110863x) {
            kotlinx.coroutines.l.d(o9Var.f110862w, null, null, new n9(o9Var, null), 3, null);
        } else {
            o9Var.D3(i16);
        }
        return oh5.f0.f319900a;
    }
}
