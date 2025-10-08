package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import wq4.rz5;
import wq4.sz5;

/* loaded from: classes13.dex */
public final class bi implements ew0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f187053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ji f187054b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f187055c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f187056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f187057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f187058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f187059g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f187060h;

    public bi(ArrayList arrayList, ji jiVar, kotlin.jvm.internal.c0 c0Var, nx4.c cVar, long j16, long j17, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.c0 c0Var2) {
        this.f187053a = arrayList;
        this.f187054b = jiVar;
        this.f187055c = c0Var;
        this.f187056d = cVar;
        this.f187057e = j16;
        this.f187058f = j17;
        this.f187059g = f0Var;
        this.f187060h = c0Var2;
    }

    public void a(String filePath, int i16) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "MicroMsg.MSP " + filePath + " oncomp", null);
        ArrayList arrayList = this.f187053a;
        if (i16 < arrayList.size() && arrayList.size() > 0 && filePath.length() > 0) {
            int size = arrayList.size() - 1;
            ji jiVar = this.f187054b;
            if (i16 == size) {
                kotlin.jvm.internal.c0 c0Var = this.f187060h;
                if (!c0Var.f292771d) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify end", null);
                    c0Var.f292771d = true;
                    jiVar.i0(2);
                    jiVar.p0(this.f187056d);
                }
            }
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            rz5 rz5Var = (rz5) obj;
            int i17 = rz5Var.f409460e;
            String str = rz5Var.f409459d;
            boolean z16 = false;
            int length = i17 + (str != null ? str.length() : 0);
            kotlin.jvm.internal.f0 f0Var = this.f187059g;
            int i18 = f0Var.f292775d;
            long j16 = this.f187057e;
            if (length != i18) {
                hx4.v1 v1Var = jiVar.f187619i;
                if (v1Var != null) {
                    v1Var.a(length, Long.valueOf(j16));
                }
                f0Var.f292775d = length;
            }
            int i19 = i16 + 1;
            if (i19 < arrayList.size()) {
                rz5 rz5Var2 = (rz5) arrayList.get(i19);
                if (rz5Var2 != null && rz5Var2.f409461f) {
                    z16 = true;
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify pausePlay, index: %s", Integer.valueOf(i16));
                    ew0.l lVar = jiVar.f187617g;
                    com.tencent.mm.sdk.platformtools.m2.j(lVar.f224333b, "pausePlay", null);
                    lVar.f224336e.a(true);
                    rz5 rz5Var3 = (rz5) arrayList.get(i19);
                    String str2 = rz5Var3 != null ? rz5Var3.f409459d : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jiVar.o0(i19, j16, str2);
                }
            }
        }
    }

    public void b(String filePath, int i16, float f16) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        ArrayList arrayList = this.f187053a;
        if (i16 >= arrayList.size()) {
            return;
        }
        ji jiVar = this.f187054b;
        sz5 sz5Var = jiVar.f187622o;
        if (i16 >= sz5Var.f410338e) {
            sz5Var.f410338e = i16 + 1;
            sz5Var.f410339f++;
        }
        long j16 = this.f187057e;
        if (i16 == 0) {
            kotlin.jvm.internal.c0 c0Var = this.f187055c;
            if (!c0Var.f292771d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify start", null);
                nx4.c cVar = this.f187056d;
                jiVar.j0(cVar);
                jiVar.k0(cVar);
                jiVar.f187615e = j16;
                jiVar.f187622o.f410337d = this.f187058f;
                jiVar.f187616f = 0L;
                c0Var.f292771d = true;
                com.tencent.mm.sdk.platformtools.x3.h(new ai(cVar));
            }
        }
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        rz5 rz5Var = (rz5) obj;
        int iCeil = rz5Var.f409460e + ((int) Math.ceil((rz5Var.f409459d != null ? r10.length() : 0) * f16));
        kotlin.jvm.internal.f0 f0Var = this.f187059g;
        if (iCeil != f0Var.f292775d) {
            hx4.v1 v1Var = jiVar.f187619i;
            if (v1Var != null) {
                v1Var.a(iCeil, Long.valueOf(j16));
            }
            f0Var.f292775d = iCeil;
        }
    }
}
