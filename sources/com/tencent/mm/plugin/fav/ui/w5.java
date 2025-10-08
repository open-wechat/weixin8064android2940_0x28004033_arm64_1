package com.tencent.mm.plugin.fav.ui;

import android.content.Context;

/* loaded from: classes3.dex */
public class w5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f95839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f95841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f95842g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f95843h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f95844i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f95845m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Runnable f95846n;

    public w5(Context context, String str, String str2, String str3, int i16, String str4, String str5, Runnable runnable) {
        this.f95839d = context;
        this.f95840e = str;
        this.f95841f = str2;
        this.f95842g = str3;
        this.f95843h = i16;
        this.f95844i = str4;
        this.f95845m = str5;
        this.f95846n = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f95839d;
        String str = this.f95840e;
        int i16 = this.f95843h;
        String str2 = this.f95844i;
        String str3 = this.f95845m;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(this.f95841f));
        if (r6Var.m()) {
            String str4 = this.f95842g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSendLogic", "sendVideo::data path[%s] thumb path[%s]", r6Var.o(), new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str4)).o());
            p53.z0 z0VarA = p53.s1.a();
            ((b45.u5) z0VarA).Na(context, str, r6Var.o(), str4, 1, i16, false, false, str2, str3);
        }
        com.tencent.mm.sdk.platformtools.x3.h(this.f95846n);
    }

    public String toString() {
        return super.toString() + "|sendFavVideo";
    }
}
