package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class ok implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mk f187910a;

    public ok(mk mkVar) {
        this.f187910a = mkVar;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        mk mkVar = this.f187910a;
        co.a.makeText(mkVar.f186947d.g(), mkVar.f186947d.q().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        Activity activityG = mkVar.f186947d.g();
        ((i70.e) oVar).getClass();
        mt4.c.f(str2, activityG);
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        mk mkVar = this.f187910a;
        co.a.makeText(mkVar.f186947d.g(), mkVar.f186947d.q().getString(R.string.k7a), 1).show();
    }
}
