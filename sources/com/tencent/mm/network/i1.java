package com.tencent.mm.network;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f67908d;

    public i1(g1 g1Var) {
        this.f67908d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "makeSureAuth AUTH_HOLD_KEY hold  clearTaskAndCallback", null);
        u2.h().b(4, -100, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gqo));
        this.f67908d.reset();
    }
}
