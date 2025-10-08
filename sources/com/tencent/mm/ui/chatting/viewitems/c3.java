package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class c3 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f190687d;

    public c3(t2 t2Var, a2 a2Var) {
        this.f190687d = a2Var;
    }

    @Override // wt0.u
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgTo", "hy: decode recorder cover failed sender!", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(808, 3);
    }

    @Override // wt0.u
    public void d() {
        this.f190687d.T.setVisibility(4);
    }

    @Override // wt0.i0
    public String key() {
        return "CHAT#" + zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        a2 a2Var = this.f190687d;
        a2Var.T.setImageBitmap(bitmap);
        a2Var.T.setVisibility(0);
    }
}
