package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import wq4.zk0;

/* loaded from: classes7.dex */
public class t5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk0 f95779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f95780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f95781f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f95782g;

    public t5(zk0 zk0Var, Context context, String str, Runnable runnable) {
        this.f95779d = zk0Var;
        this.f95780e = context;
        this.f95781f = str;
        this.f95782g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        zk0 zk0Var = this.f95779d;
        int i16 = zk0Var.I;
        String str = this.f95781f;
        Context context = this.f95780e;
        if (i16 == 15) {
            q5.a(context, str, zk0Var);
        } else {
            q5.b(context, str, zk0Var);
        }
        com.tencent.mm.sdk.platformtools.x3.h(this.f95782g);
    }

    public String toString() {
        return super.toString() + "|sendFavVideo";
    }
}
