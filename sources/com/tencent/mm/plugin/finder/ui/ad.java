package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import wq4.q04;

/* loaded from: classes13.dex */
public final class ad implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q04 f121198b;

    public ad(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var) {
        this.f121197a = finderSelectCoverUI;
        this.f121198b = q04Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        s65.a1.f(new zc(this.f121197a, (Bitmap) obj, this.f121198b));
    }
}
