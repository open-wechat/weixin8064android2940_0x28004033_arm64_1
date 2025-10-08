package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class fb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f116762e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(lb lbVar, b32.s1 s1Var) {
        super(1);
        this.f116761d = lbVar;
        this.f116762e = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        lb lbVar = this.f116761d;
        String username = lbVar.getUsername();
        int iE = nt0.kc.e();
        boolean zF = j42.r.f(this.f116762e);
        j2 j2Var = lbVar.O1;
        f3Var.Ie(username, 2, iE, zF ? 1 : 0, (j2Var == null || !j2Var.f116980w) ? 0 : 1);
        al2 contextObj = lbVar.getContextObj();
        String username2 = lbVar.getUsername();
        int i16 = g32.g0.f235462v;
        lb.G3(lbVar, contextObj, username2, 3, 0L, false, null, null, 120, null);
        lbVar.j4();
        lbVar.d4("setWaiting");
        return oh5.f0.f319900a;
    }
}
