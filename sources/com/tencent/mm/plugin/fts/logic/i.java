package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class i extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k f129326q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, fs2.t ftsRequest) {
        super(ftsRequest);
        kotlin.jvm.internal.o.g(ftsRequest, "ftsRequest");
        this.f129326q = kVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchRelatedChatroomTask";
    }

    @Override // fs2.s
    public void p(fs2.u uVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        fs2.t tVar = this.f233105n;
        k kVar = this.f129326q;
        if (uVar == null || tVar == null) {
            return;
        }
        fs2.q qVarD = fs2.q.d(tVar.f233125q);
        int size = ((ArrayList) tVar.f233125q).size() + 3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchChatroomMemberLogic", "search SearchCommonChatroomTask <= " + size, null);
        uVar.f233129d = qVarD;
        ls2.a aVar = kVar.f129342g;
        if (aVar != null) {
            String str = String.format("SELECT aux_index FROM " + aVar.o() + " NOT INDEXED JOIN " + aVar.q() + " ON (" + aVar.q() + ".docid = " + aVar.o() + ".rowid) WHERE " + aVar.o() + " MATCH '" + qVarD.f() + "' AND entity_id <= " + size + " ORDER BY timestamp DESC;", Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            Cursor cursorO = ((com.tencent.mm.plugin.fts.o) aVar.f223637f).o(str, null);
            while (cursorO.moveToNext()) {
                try {
                    fs2.x xVar = new fs2.x();
                    xVar.f233145e = cursorO.getString(0);
                    uVar.f233130e.add(xVar);
                    if (uVar.f233130e.size() >= tVar.f233117i) {
                        break;
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(cursorO, th6);
                        throw th7;
                    }
                }
            }
            ai5.b.a(cursorO, null);
        }
    }
}
