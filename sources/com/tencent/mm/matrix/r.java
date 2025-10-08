package com.tencent.mm.matrix;

import com.tencent.mm.app.l2;

/* loaded from: classes11.dex */
public class r implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f64833d;

    public r(o oVar) {
        this.f64833d = oVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        this.f64833d.n(false);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        this.f64833d.n(true);
    }
}
