package com.tencent.mm.network;

import com.tencent.mars.mm.MMLogic;

/* loaded from: classes11.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n2 f67934f;

    public l2(n2 n2Var, int i16, int i17) {
        this.f67934f = n2Var;
        this.f67932d = i16;
        this.f67933e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMLogic.reportCGIServerError(this.f67932d, this.f67933e);
    }
}
