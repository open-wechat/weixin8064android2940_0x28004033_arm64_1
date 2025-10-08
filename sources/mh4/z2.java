package mh4;

import tq4.lf;

/* loaded from: classes9.dex */
public class z2 {

    /* renamed from: a */
    public String f305336a;

    /* renamed from: b */
    public int f305337b;

    /* renamed from: c */
    public int f305338c;

    /* renamed from: d */
    public long f305339d;

    /* renamed from: e */
    public int f305340e;

    /* renamed from: f */
    public int f305341f;

    /* renamed from: g */
    public String f305342g;

    /* renamed from: h */
    public String f305343h;

    /* renamed from: i */
    public long f305344i;

    /* renamed from: j */
    public int f305345j;

    /* renamed from: k */
    public long f305346k = System.currentTimeMillis();

    /* renamed from: l */
    public int f305347l;

    /* renamed from: m */
    public int f305348m;

    public boolean a() {
        if (this.f305348m == 1) {
            return false;
        }
        int i16 = this.f305338c;
        if (i16 > lf.f366626g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "msgid %s clientVersion %d invalid ,curVer is %d", this.f305336a, Integer.valueOf(i16), Integer.valueOf(lf.f366626g));
            return false;
        }
        if (System.currentTimeMillis() > this.f305346k + (this.f305339d * 1000)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "msgid %s expired", this.f305336a);
            return false;
        }
        String str = this.f305337b + "h5 version valid ? %b, red.h5 %d, cur.h5 %s, red.timestamp %d, last rec.timestamp %d";
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(com.tencent.mm.plugin.websearch.o1.a(0) >= this.f305340e);
        objArr[1] = Integer.valueOf(this.f305340e);
        objArr[2] = Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0));
        objArr[3] = Long.valueOf(this.f305344i);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_SEARCH_REDDOT_LONG;
        Object objM = r2VarD.m(y2Var, null);
        objArr[4] = Long.valueOf(objM == null ? 0L : ((Long) objM).longValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", str, objArr);
        if (com.tencent.mm.plugin.websearch.o1.a(0) < this.f305340e) {
            return false;
        }
        long j16 = this.f305344i;
        Object objM2 = rg0.j1.u().d().m(y2Var, null);
        return j16 > (objM2 != null ? ((Long) objM2).longValue() : 0L);
    }
}
