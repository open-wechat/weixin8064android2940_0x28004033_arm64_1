package fr;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.jvm.internal.h0;
import lq1.v;
import oh5.f0;
import ph5.b1;
import tw4.e1;

/* loaded from: classes3.dex */
public final class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f232884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f232885b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f232886c;

    public m(n nVar, di5.a aVar, String str) {
        this.f232884a = nVar;
        this.f232885b = aVar;
        this.f232886c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        n1 n1Var = fVar.f66524e;
        n nVar = this.f232884a;
        c4 c4Var = nVar.f232887d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        m2.j("MicroMsg.VerifyUserPreCheckUIC", "verifyUserPreCheckRequest() called " + fVar.f66520a + ' ' + fVar.f66521b + ' ', null);
        int i16 = fVar.f66521b;
        if (i16 != -3401 && i16 != -3402) {
            di5.a aVar = this.f232885b;
            if (aVar == null) {
                return null;
            }
            aVar.invoke();
            return f0.f319900a;
        }
        tl.a aVarB = tl.a.b(fVar.f66522c);
        if (aVarB == null) {
            return null;
        }
        h0 h0Var = new h0();
        h0Var.f292782d = "contacts_max_limit_tips";
        if (aVarB.f365355e == 2 || fVar.f66521b == -3401) {
            h0Var.f292782d = "contacts_max_limit_pure_tips";
        }
        v vVar = (v) n0.c(v.class);
        String str = this.f232886c;
        ((kq1.a) vVar).yc("contacts_max_limit_tips", "view_exp", b1.d(new oh5.l("contacts_max_limit_sort_sessionid", str)), 32337);
        Activity context = nVar.getContext();
        String str2 = aVarB.f365352b;
        tl.i iVar = aVarB.f365356f;
        return e1.J(context, false, null, str2, iVar.f365389f, iVar.f365390g, new k(fVar, nVar, str, h0Var), new l(nVar, str, h0Var));
    }
}
