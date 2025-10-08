package com.tencent.mm.plugin.fts.logic;

import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.util.List;

/* loaded from: classes9.dex */
public class s3 extends es2.b {

    /* renamed from: e, reason: collision with root package name */
    public es2.y f129421e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f129422f;

    /* renamed from: g, reason: collision with root package name */
    public List f129423g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f129424h = new k3(this);

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        fs2.c q3Var;
        switch (tVar.f233110b) {
            case ShareElfFile.SectionHeader.SHN_ABS /* 65521 */:
                q3Var = new q3(this, tVar.f233117i, tVar.f233114f);
                break;
            case ShareElfFile.SectionHeader.SHN_COMMON /* 65522 */:
            default:
                q3Var = new l3(this, null);
                break;
            case 65523:
                q3Var = new p3(this, tVar);
                break;
            case 65524:
                q3Var = new o3(this, null);
                break;
            case 65525:
                q3Var = new r3(this, null);
                break;
            case 65526:
                q3Var = new n3(this, tVar);
                break;
        }
        ((com.tencent.mm.plugin.fts.t) this.f129421e).b(Integer.MAX_VALUE, q3Var);
        return q3Var;
    }

    @Override // es2.w
    public String getName() {
        return "SearchTestLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchTestLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchTestLogic", "Create Success!", null);
        this.f129421e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        return true;
    }

    @Override // es2.b
    public boolean i() {
        rg0.j1.d().s(30, this.f129424h);
        return false;
    }
}
