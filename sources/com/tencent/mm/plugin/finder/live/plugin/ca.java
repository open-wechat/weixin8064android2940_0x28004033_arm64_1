package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class ca extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f106207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ka f106208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(Bitmap bitmap, ka kaVar) {
        super(0);
        this.f106207d = bitmap;
        this.f106208e = kaVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f106207d;
        if (bitmap != null) {
            ka kaVar = this.f106208e;
            kaVar.f107146q.setImageDrawable(new BitmapDrawable(kaVar.f3734d.getContext().getResources(), bitmap));
            ((zd2.v0) kaVar.P0(zd2.v0.class)).A4 = bitmap;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "fillAudioModeView resource is null!", null);
        }
        return oh5.f0.f319900a;
    }
}
