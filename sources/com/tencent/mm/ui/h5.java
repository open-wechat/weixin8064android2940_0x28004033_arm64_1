package com.tencent.mm.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class h5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f195623d;

    /* renamed from: e */
    public final /* synthetic */ int f195624e;

    /* renamed from: f */
    public final /* synthetic */ j5 f195625f;

    public h5(j5 j5Var, Bitmap bitmap, int i16) {
        this.f195625f = j5Var;
        this.f195623d = bitmap;
        this.f195624e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j5 j5Var = this.f195625f;
        j5Var.f195827j.E = true;
        j5Var.f195821d.Y(this.f195623d);
        int i16 = j5Var.f195822e;
        if (i16 == 3) {
            j5Var.f195827j.V0(j5Var.f195821d, 8, 8, 8, false, 0, 0, 0, j5Var.f195818a);
        } else if (i16 == 4) {
            j5Var.f195827j.V0(j5Var.f195821d, 8, 8, 0, false, 0, 0, 0, j5Var.f195818a);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, download entrance image success, msgId:%d, showType:%d", Long.valueOf(j5Var.f195823f), Integer.valueOf(j5Var.f195822e));
        j5Var.f195827j.R0(j5Var.f195823f, j5Var.f195822e, j5Var.f195824g, j5Var.f195825h);
        if (this.f195624e == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 13L, 1L, false);
        }
    }
}
