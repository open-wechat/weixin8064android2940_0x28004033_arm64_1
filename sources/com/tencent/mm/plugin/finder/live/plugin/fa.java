package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f106613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ka f106614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(Bitmap bitmap, ka kaVar) {
        super(0);
        this.f106613d = bitmap;
        this.f106614e = kaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ka kaVar = this.f106614e;
        Bitmap bitmap = this.f106613d;
        if (bitmap != null) {
            kaVar.f107146q.setImageDrawable(new BitmapDrawable(kaVar.f3734d.getContext().getResources(), bitmap));
            ((zd2.v0) kaVar.P0(zd2.v0.class)).A4 = bitmap;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(kaVar.f107145p, "showLiveRoomImg resource is null!", null);
        }
        return oh5.f0.f319900a;
    }
}
