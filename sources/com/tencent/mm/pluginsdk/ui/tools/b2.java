package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public class b2 extends c2 {

    /* renamed from: p, reason: collision with root package name */
    public String f181075p;

    /* renamed from: q, reason: collision with root package name */
    public String f181076q;

    /* renamed from: r, reason: collision with root package name */
    public String f181077r;

    /* renamed from: s, reason: collision with root package name */
    public long f181078s;

    /* renamed from: t, reason: collision with root package name */
    public String f181079t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(String str, String str2, String str3, long j16, String str4, int i16, kotlin.jvm.internal.i iVar) {
        super(0L, null, 0L, null, null, null, 0L, 0, false, null, false, false, 4095, null);
        String str5 = (i16 & 1) != 0 ? null : str;
        String dataId = (i16 & 2) != 0 ? "" : str2;
        String str6 = (i16 & 4) != 0 ? null : str3;
        long j17 = (i16 & 8) != 0 ? 0L : j16;
        String str7 = (i16 & 16) != 0 ? null : str4;
        kotlin.jvm.internal.o.g(dataId, "dataId");
        this.f181075p = str5;
        this.f181076q = dataId;
        this.f181077r = str6;
        this.f181078s = j17;
        this.f181079t = str7;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.c2
    public c2 a() {
        b2 b2Var = new b2(null, null, null, 0L, null, 31, null);
        b(b2Var);
        b2Var.f181075p = this.f181075p;
        b2Var.f181076q = this.f181076q;
        b2Var.f181077r = this.f181077r;
        b2Var.f181078s = this.f181078s;
        b2Var.f181079t = this.f181079t;
        return b2Var;
    }
}
