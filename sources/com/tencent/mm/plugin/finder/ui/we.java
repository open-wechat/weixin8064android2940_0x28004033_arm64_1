package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;
import wq4.rj2;

/* loaded from: classes9.dex */
public final class we extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelfQRCodeUI f122219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rj2 f122220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(FinderSelfQRCodeUI finderSelfQRCodeUI, rj2 rj2Var) {
        super(0);
        this.f122219d = finderSelfQRCodeUI;
        this.f122220e = rj2Var;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        rj2 rj2Var = this.f122220e;
        com.tencent.mm.protobuf.g byteString = rj2Var.getByteString(1);
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(byteString != null ? byteString.f181696a : null);
        String string = rj2Var.getString(2);
        int i16 = FinderSelfQRCodeUI.B;
        this.f122219d.V6(bitmapC, string);
        return oh5.f0.f319900a;
    }
}
