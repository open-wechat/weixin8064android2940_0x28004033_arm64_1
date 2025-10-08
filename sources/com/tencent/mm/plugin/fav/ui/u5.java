package com.tencent.mm.plugin.fav.ui;

import java.security.NoSuchAlgorithmException;
import wq4.zk0;

/* loaded from: classes7.dex */
public class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f95801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk0 f95803f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f95804g;

    public u5(String str, vz1.d2 d2Var, zk0 zk0Var, Runnable runnable) {
        this.f95801d = str;
        this.f95802e = d2Var;
        this.f95803f = zk0Var;
        this.f95804g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        q5.c(this.f95801d, this.f95802e, this.f95803f);
        com.tencent.mm.sdk.platformtools.x3.h(this.f95804g);
    }

    public String toString() {
        return super.toString() + "|sendFavFile";
    }
}
