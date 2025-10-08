package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class vg0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hh0 f108703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg0(Bitmap bitmap, hh0 hh0Var) {
        super(0);
        this.f108702d = bitmap;
        this.f108703e = hh0Var;
    }

    @Override // di5.a
    public Object invoke() {
        hh0 hh0Var = this.f108703e;
        Bitmap bitmap = this.f108702d;
        if (bitmap != null) {
            hh0Var.f106881q.setImageDrawable(new BitmapDrawable(hh0Var.f3734d.getContext().getResources(), bitmap));
            ((zd2.v0) hh0Var.P0(zd2.v0.class)).A4 = bitmap;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "fillAudioModeView resource is null!", null);
        }
        hh0Var.K0(0);
        return oh5.f0.f319900a;
    }
}
