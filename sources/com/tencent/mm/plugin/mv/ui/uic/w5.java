package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class w5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f142700d;

    /* renamed from: e */
    public final /* synthetic */ z5 f142701e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(int i16, z5 z5Var) {
        super(1);
        this.f142700d = i16;
        this.f142701e = z5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb6 = new StringBuilder("tryCatchFirstFrame, timeInMv:");
        int i16 = this.f142700d;
        sb6.append(i16);
        sb6.append(", thumb:");
        sb6.append(bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", sb6.toString(), null);
        z5 z5Var = this.f142701e;
        z5Var.f142771y = bitmap;
        z5Var.f142770x = i16;
        return oh5.f0.f319900a;
    }
}
