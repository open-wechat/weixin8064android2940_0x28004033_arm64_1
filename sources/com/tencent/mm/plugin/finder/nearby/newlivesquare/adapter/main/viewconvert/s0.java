package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.ImageView;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class s0 implements wt.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.n f114982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114983b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0 f114984c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f114985d;

    public s0(ug2.n nVar, kotlin.jvm.internal.h0 h0Var, w0 w0Var, ImageView imageView) {
        this.f114982a = nVar;
        this.f114983b = h0Var;
        this.f114984c = w0Var;
        this.f114985d = imageView;
    }

    public final void a(int i16) {
        StringBuilder sb6 = new StringBuilder("#bind nickName=");
        ug2.n nVar = this.f114982a;
        sb6.append(nVar.getFeedObject().getNickName());
        sb6.append(" load with url onProcessBitmap: color=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingConvert", sb6.toString(), null);
        Integer numValueOf = Integer.valueOf(i16);
        ((HashMap) w0.f115045h).put(this.f114983b.f292782d, numValueOf);
        this.f114984c.n(i16, this.f114985d, nVar);
    }
}
