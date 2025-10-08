package com.tencent.mm.plugin.luckymoney.model;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b1 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f136509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f136510b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q2 f136511c;

    public b1(r2 r2Var, String str, String str2, q2 q2Var) {
        this.f136509a = str;
        this.f136510b = str2;
        this.f136511c = q2Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "load finish url: %s, %s, %s", str, Integer.valueOf(bVar.f439712a), Integer.valueOf(bVar.f439713b));
        int i16 = bVar.f439712a;
        String str2 = this.f136509a;
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(991, 6);
            g0Var.c(18888, 1, str2, str);
            byte[] bArr = bVar.f439714c;
            if (bArr != null) {
                String strB = com.tencent.mm.sdk.platformtools.z2.b(bArr);
                String str3 = this.f136510b;
                if (!x8.K0(str3) && !strB.equals(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "md5 not match: %s, %s", strB, str3);
                    g0Var.y(991, 8);
                    g0Var.c(16543, str, str3, strB);
                }
            }
        } else if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.y(991, 7);
            g0Var2.c(18888, 2, str2, str);
        } else if (i16 == 2) {
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.y(991, 8);
            g0Var3.c(18888, 2, str2, str);
        } else {
            Bitmap bitmap = bVar.f439715d;
            if (bitmap == null || bitmap.isRecycled()) {
                com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var4.y(991, 9);
                g0Var4.c(18888, 2, str2, str);
            }
        }
        q2 q2Var = this.f136511c;
        if (q2Var != null) {
            q2Var.a(bVar.f439715d, bVar.f439713b, str);
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
