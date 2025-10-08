package com.tencent.mm.wallet_core.model;

import android.app.Activity;

/* loaded from: classes10.dex */
public class k0 implements r {

    /* renamed from: a */
    public final /* synthetic */ p f200568a;

    /* renamed from: b */
    public final /* synthetic */ Activity f200569b;

    /* renamed from: c */
    public final /* synthetic */ p0 f200570c;

    public k0(p0 p0Var, p pVar, Activity activity) {
        this.f200570c = p0Var;
        this.f200568a = pVar;
        this.f200569b = activity;
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onCancel() {
        if (this.f200570c.b()) {
            this.f200568a.a();
        } else {
            this.f200569b.finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onEnter() {
        this.f200570c.getClass();
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlCancel() {
        if (this.f200570c.b()) {
            this.f200568a.a();
        } else {
            this.f200569b.finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlOk() {
        if (this.f200570c.b()) {
            this.f200568a.a();
        }
    }
}
