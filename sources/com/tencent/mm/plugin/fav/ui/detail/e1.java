package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f95121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f95122e;

    public e1(f1 f1Var, r3 r3Var) {
        this.f95122e = f1Var;
        this.f95121d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f95122e;
        f1Var.f95127d.f95133d.f95140d.f95016h.f387322p = true;
        this.f95121d.dismiss();
        m2.j("MicroMsg.FavoriteSightDetailUI", "do del fav file, local id %d, fav id %d", Long.valueOf(f1Var.f95127d.f95133d.f95140d.f95057s.field_localId), Integer.valueOf(f1Var.f95127d.f95133d.f95140d.f95057s.field_id));
        f1Var.f95127d.f95133d.f95140d.finish();
    }
}
