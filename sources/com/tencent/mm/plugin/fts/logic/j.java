package com.tencent.mm.plugin.fts.logic;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public final class j implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f129331d;

    public j(k kVar) {
        this.f129331d = kVar;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) throws NoSuchAlgorithmException {
        es2.y yVar;
        if (kotlin.jvm.internal.o.b(str, "*") || kotlin.jvm.internal.o.b(str, "chatroomname")) {
            return;
        }
        Object obj = u0Var.f264845d;
        com.tencent.mm.storage.e2 e2Var = obj instanceof com.tencent.mm.storage.e2 ? (com.tencent.mm.storage.e2) obj : null;
        if (e2Var != null) {
            byte[] bytes = (e2Var.field_memberlist + e2Var.field_chatroomStatus).getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            int i16 = u0Var.f264843b;
            k kVar = this.f129331d;
            if (i16 != 5) {
                if (!kVar.f129344i.add(strG) || (yVar = kVar.f129340e) == null) {
                    return;
                }
                ((com.tencent.mm.plugin.fts.t) yVar).b(kVar.f129343h, new f(kVar, e2Var));
                return;
            }
            kVar.f129344i.remove(strG);
            es2.y yVar2 = kVar.f129340e;
            if (yVar2 != null) {
                ((com.tencent.mm.plugin.fts.t) yVar2).b(kVar.f129343h, new f(kVar, e2Var));
            }
        }
    }
}
