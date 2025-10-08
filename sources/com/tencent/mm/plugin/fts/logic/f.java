package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public final class f extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.storage.e2 f129304n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k f129305o;

    public f(k kVar, com.tencent.mm.storage.e2 chatroomMember) {
        kotlin.jvm.internal.o.g(chatroomMember, "chatroomMember");
        this.f129305o = kVar;
        this.f129304n = chatroomMember;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildSingleChatroomMemberTask";
    }

    @Override // fs2.c
    public boolean i() {
        StringBuilder sb6 = new StringBuilder("buildChatroomMember ");
        com.tencent.mm.storage.e2 e2Var = this.f129304n;
        sb6.append(e2Var.field_chatroomname);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchChatroomMemberLogic", sb6.toString(), null);
        k kVar = this.f129305o;
        ls2.a aVar = kVar.f129342g;
        if (aVar != null) {
            aVar.e0(new int[]{2097168}, e2Var.field_chatroomname);
        }
        if (kVar.k(e2Var)) {
            return true;
        }
        k.j(kVar, e2Var);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "username: " + this.f129304n.field_chatroomname;
    }
}
