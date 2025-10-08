package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class k9 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.j9 f117024a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lb f117025b;

    public k9(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var, lb lbVar) {
        this.f117024a = j9Var;
        this.f117025b = lbVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = this.f117024a;
            com.tencent.mm.plugin.finder.extension.reddot.ra raVar = j9Var.f99559c;
            kr2 kr2Var = j9Var.f99558b;
            if (raVar == null || kr2Var == null) {
                return;
            }
            fk2.q2.i(fk2.q2.f230565a, "3", raVar, kr2Var, 1, this.f117025b.getContextObj(), 0, null, 0, 0, 480, null);
        }
    }
}
