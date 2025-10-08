package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;
import kotlin.Result;
import wq4.a72;
import wq4.qv3;
import wq4.rv3;

/* loaded from: classes3.dex */
public final class bq implements yo4.e {

    /* renamed from: d */
    public final /* synthetic */ dq f111355d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f111356e;

    /* renamed from: f */
    public final /* synthetic */ rv3 f111357f;

    public bq(dq dqVar, kotlinx.coroutines.q qVar, rv3 rv3Var) {
        this.f111355d = dqVar;
        this.f111356e = qVar;
        this.f111357f = rv3Var;
    }

    @Override // yo4.e
    public final void T1(String str, List list) {
        dq dqVar = this.f111355d;
        boolean z16 = dqVar.f111614n;
        kotlinx.coroutines.q qVar = this.f111356e;
        if (z16 || list == null) {
            qVar.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        StringBuilder sb6 = new StringBuilder("#requestLocationLikeByUser ready to save: ");
        sb6.append(str);
        sb6.append(' ');
        qv3 qv3Var = (qv3) ph5.n0.X(list);
        String str2 = qv3Var != null ? qv3Var.f408527e : null;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(' ');
        qv3 qv3Var2 = (qv3) ph5.n0.X(list);
        String str3 = qv3Var2 != null ? qv3Var2.f408526d : null;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(" long=");
        rv3 rv3Var = this.f111357f;
        sb6.append(rv3Var.f409327d);
        sb6.append(" lat=");
        sb6.append(rv3Var.f409328e);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", sb6.toString(), null);
        dqVar.f111615o = true;
        a72 a72Var = new a72();
        a72Var.set(2, str);
        a72Var.set(0, Float.valueOf(rv3Var.f409327d));
        a72Var.set(1, Float.valueOf(rv3Var.f409328e));
        qv3 qv3Var3 = (qv3) ph5.n0.X(list);
        if (qv3Var3 != null) {
            String str4 = qv3Var3.f408527e;
            a72Var.set(3, str4 != null ? str4 : "");
            a72Var.set(5, qv3Var3.f408526d);
        }
        qVar.resumeWith(Result.m311constructorimpl(new oh5.l(a72Var, list)));
    }
}
