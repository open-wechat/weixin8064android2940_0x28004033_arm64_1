package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class f2 extends fs2.c {

    /* renamed from: n */
    public String f129308n;

    /* renamed from: o */
    public long f129309o;

    /* renamed from: p */
    public String f129310p;

    /* renamed from: q */
    public final /* synthetic */ j2 f129311q;

    public f2(j2 j2Var) {
        this.f129311q = j2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "AddSOSHistoryTask";
    }

    @Override // fs2.c
    public boolean i() {
        ls2.g gVar = this.f129311q.f129334e;
        String str = this.f129308n;
        long j16 = this.f129309o;
        String str2 = this.f129310p;
        gVar.f300249f.bindString(1, str);
        gVar.f300249f.bindLong(2, j16);
        gVar.f300249f.bindString(3, str2);
        gVar.f300249f.execute();
        return true;
    }
}
