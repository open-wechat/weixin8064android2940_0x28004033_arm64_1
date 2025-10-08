package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class gi implements fw0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f187443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ji f187444b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nx4.c f187445c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f187446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f187447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f187448f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f187449g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f187450h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f187451i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ha4.u f187452j;

    public gi(kotlin.jvm.internal.c0 c0Var, ji jiVar, nx4.c cVar, long j16, long j17, String str, kotlin.jvm.internal.f0 f0Var, ArrayList arrayList, kotlin.jvm.internal.c0 c0Var2, ha4.u uVar) {
        this.f187443a = c0Var;
        this.f187444b = jiVar;
        this.f187445c = cVar;
        this.f187446d = j16;
        this.f187447e = j17;
        this.f187448f = str;
        this.f187449g = f0Var;
        this.f187450h = arrayList;
        this.f187451i = c0Var2;
        this.f187452j = uVar;
    }

    public void a() {
        if (this.f187450h.size() > 0) {
            kotlin.jvm.internal.c0 c0Var = this.f187451i;
            if (!c0Var.f292771d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify end", null);
                c0Var.f292771d = true;
                ji jiVar = this.f187444b;
                jiVar.i0(2);
                jiVar.p0(this.f187445c);
            }
        }
        this.f187452j.f260362h = null;
    }

    public void b(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "onProgress " + f16, null);
        kotlin.jvm.internal.c0 c0Var = this.f187443a;
        boolean z16 = c0Var.f292771d;
        long j16 = this.f187446d;
        ji jiVar = this.f187444b;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify start", null);
            nx4.c cVar = this.f187445c;
            jiVar.j0(cVar);
            jiVar.k0(cVar);
            jiVar.f187615e = j16;
            jiVar.f187622o.f410337d = this.f187447e;
            jiVar.f187616f = 0L;
            c0Var.f292771d = true;
            com.tencent.mm.sdk.platformtools.x3.h(new fi(cVar));
        }
        int iCeil = (int) Math.ceil((this.f187448f != null ? r0.length() : 0) * f16);
        kotlin.jvm.internal.f0 f0Var = this.f187449g;
        if (iCeil != f0Var.f292775d) {
            hx4.v1 v1Var = jiVar.f187619i;
            if (v1Var != null) {
                v1Var.a(iCeil, Long.valueOf(j16));
            }
            f0Var.f292775d = iCeil;
        }
    }
}
