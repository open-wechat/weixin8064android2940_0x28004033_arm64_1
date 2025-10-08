package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgDownloadProcessTask f178184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f178185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f178186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f178187g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f178188h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f178189i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f178190m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f178191n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f178192o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f178193p;

    public c0(WepkgDownloadProcessTask wepkgDownloadProcessTask, a aVar, int i16, String str, String str2, String str3, long j16, String str4, String str5, int i17) {
        this.f178184d = wepkgDownloadProcessTask;
        this.f178185e = aVar;
        this.f178186f = i16;
        this.f178187g = str;
        this.f178188h = str2;
        this.f178189i = str3;
        this.f178190m = j16;
        this.f178191n = str4;
        this.f178192o = str5;
        this.f178193p = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = new b0(this);
        int i16 = this.f178186f;
        String str = this.f178187g;
        if (i16 == 1) {
            em4.i.a().c(str, b0Var);
            return;
        }
        em4.i iVarA = em4.i.a();
        int i17 = this.f178186f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = this.f178188h;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f178189i;
        if (str3 == null) {
            str3 = "";
        }
        long j16 = this.f178190m;
        String str4 = this.f178191n;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.f178192o;
        if (str5 == null) {
            str5 = "";
        }
        iVarA.f(i17, str, "", str2, str3, j16, str4, "", str5, this.f178193p, b0Var);
    }
}
