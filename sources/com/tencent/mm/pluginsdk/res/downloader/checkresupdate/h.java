package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f179280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f179281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179282f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179283g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f179284h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f179285i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f179286m;

    public h(p pVar, String str, String str2, String str3, int i16, int i17, String str4, boolean z16) {
        this.f179280d = str;
        this.f179281e = str2;
        this.f179282f = str3;
        this.f179283g = i16;
        this.f179284h = i17;
        this.f179285i = str4;
        this.f179286m = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarE = l0Var.e(this.f179280d);
        String str = this.f179281e;
        String str2 = this.f179282f;
        int i16 = this.f179283g;
        int i17 = this.f179284h;
        String str3 = this.f179285i;
        if (n0VarE == null) {
            com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var = new com.tencent.mm.pluginsdk.res.downloader.model.n0();
            n0Var.field_keyVersion = i16;
            n0Var.field_encryptKey = str2;
            long j16 = i17;
            n0Var.field_reportId = j16;
            n0Var.field_sampleId = str3;
            n0Var.field_originalMd5 = str;
            l0Var.g(n0Var, true);
            e0.a(j16, 51L);
            e0.a(j16, 45L);
            return;
        }
        int i18 = n0VarE.field_keyVersion;
        boolean z16 = this.f179286m;
        if (i18 >= i16) {
            if (z16 && i18 == i16) {
                x.a(n0VarE, true, true);
                return;
            }
            return;
        }
        n0VarE.field_keyVersion = i16;
        n0VarE.field_encryptKey = str2;
        n0VarE.field_reportId = i17;
        n0VarE.field_sampleId = str3;
        if (x8.K0(n0VarE.field_originalMd5)) {
            n0VarE.field_originalMd5 = str;
        }
        l0Var.g(n0VarE, true);
        x.a(n0VarE, true, z16);
    }
}
