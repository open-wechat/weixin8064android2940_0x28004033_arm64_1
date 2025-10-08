package com.tencent.mm.console;

import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import nt0.y9;

/* loaded from: classes9.dex */
public class y implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f61763b;

    public y(int i16, int i17) {
        this.f61762a = i16;
        this.f61763b = i17;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        int i16 = this.f61763b;
        com.tencent.mm.network.s[] sVarArr = com.tencent.mm.app.z2.f51276a;
        Date date = new Date();
        boolean z16 = x8.f182599a;
        date.setTime(System.currentTimeMillis() - (this.f61762a * 86400000));
        com.tencent.mm.app.z2.c(vj0.b.a() + "crash_" + new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(date) + ".txt", 20001, i16, null, null, null);
    }
}
