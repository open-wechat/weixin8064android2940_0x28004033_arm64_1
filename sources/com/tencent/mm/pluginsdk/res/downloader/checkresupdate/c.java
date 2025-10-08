package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f179257f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f179258g;

    public c(p pVar, int i16, int i17, int i18, boolean z16) {
        this.f179255d = i16;
        this.f179256e = i17;
        this.f179257f = i18;
        this.f179258g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        com.tencent.mm.pluginsdk.res.downloader.model.n0 n0VarE = l0Var.e(c0.c(this.f179255d, this.f179256e));
        if (n0VarE != null) {
            int i16 = this.f179257f;
            if (-1 == i16 || String.valueOf(i16).equals(n0VarE.field_fileVersion)) {
                n0VarE.field_needRetry = !this.f179258g;
                l0Var.g(n0VarE, true);
            }
        }
    }
}
