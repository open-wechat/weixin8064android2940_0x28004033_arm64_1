package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.x3;
import wq4.aq6;

/* loaded from: classes13.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aq6 f166510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f166511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j3 f166512f;

    public h3(j3 j3Var, aq6 aq6Var, boolean z16) {
        this.f166512f = j3Var;
        this.f166510d = aq6Var;
        this.f166511e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j3 j3Var = this.f166512f;
        j3Var.getClass();
        x3.h(new g3(j3Var, this.f166510d, this.f166511e));
    }
}
