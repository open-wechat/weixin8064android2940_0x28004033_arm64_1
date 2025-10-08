package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes4.dex */
public final class w1 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f89090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f89091b;

    public w1(long j16, di5.a aVar) {
        this.f89090a = j16;
        this.f89091b = aVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((bVar != null ? bVar.f439714c : null) != null) {
            sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
            long j16 = this.f89090a;
            int i16 = (int) (jCurrentTimeMillis - j16);
            byte[] bArr = bVar.f439714c;
            ((rj1.f0) uVar).G(8, 31, i16, bArr != null ? bArr.length : 0);
            y1 y1Var = y1.f89107a;
            StringBuilder sb6 = new StringBuilder("ImageLoader net download finish: url = %s, duration = ");
            sb6.append(jCurrentTimeMillis - j16);
            sb6.append(", size = ");
            sb6.append(bVar.f439714c != null ? r13.length : 0L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", sb6.toString(), str);
        }
        y1 y1Var2 = y1.f89107a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", "ImageLoader getImage finish: url = " + str, null);
        di5.a aVar = this.f89091b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).G(8, 30, 0, 0);
        y1 y1Var = y1.f89107a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", "ImageLoader net downLoad start: url = " + str, null);
    }
}
