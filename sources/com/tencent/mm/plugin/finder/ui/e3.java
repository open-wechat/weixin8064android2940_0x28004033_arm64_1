package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f121406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f121407e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(com.tencent.mm.modelbase.f fVar, FinderCreateContactUI finderCreateContactUI, Continuation continuation) {
        super(2, continuation);
        this.f121406d = fVar;
        this.f121407e = finderCreateContactUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f121406d, this.f121407e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e3 e3Var = (e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("errType:");
        com.tencent.mm.modelbase.f fVar = this.f121406d;
        sb6.append(fVar != null ? new Integer(fVar.f66520a) : null);
        sb6.append(", errCode:");
        sb6.append(fVar != null ? new Integer(fVar.f66521b) : null);
        sb6.append(", errMsg:");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", sb6.toString(), null);
        ProgressDialog progressDialog = this.f121407e.R;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 33L, 1L);
        FinderCreateContactUI finderCreateContactUI = this.f121407e;
        String string = finderCreateContactUI.getString(R.string.cro);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderCreateContactUI.d7(finderCreateContactUI, string, null, null, 6, null);
        return oh5.f0.f319900a;
    }
}
