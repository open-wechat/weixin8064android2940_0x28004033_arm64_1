package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x1 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129494q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129494q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchConversationMessageTask";
    }

    @Override // fs2.c
    public int k() {
        return 14;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        o("start");
        fs2.q qVarC = fs2.q.c(this.f233105n.f233111c, false, this.f129494q.f129303r);
        uVar.f233129d = qVarC;
        ls2.f fVar = this.f129494q.f129296h;
        String str = this.f233105n.f233112d;
        fVar.getClass();
        String strF = qVarC.f();
        Cursor cursorO = ((com.tencent.mm.plugin.fts.o) fVar.f223637f).o((com.tencent.mm.storage.d3.g4(str) || com.tencent.mm.storage.d3.z3(str)) ? String.format("SELECT %s.docid, type, subtype, entity_id, talker, timestamp, talker FROM %s JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND talker = ? AND status >= 0 ORDER BY timestamp desc;", fVar.q(), fVar.q(), fVar.o(), fVar.q(), fVar.o(), fVar.o(), strF) : String.format("SELECT %s.docid, type, subtype, entity_id, aux_index, timestamp, talker FROM %s JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND aux_index = ? AND status >= 0 ORDER BY timestamp desc;", fVar.q(), fVar.q(), fVar.o(), fVar.q(), fVar.o(), fVar.o(), strF), new String[]{str});
        uVar.f233130e = new ArrayList();
        while (((CursorWrapper) cursorO).moveToNext()) {
            fs2.x xVar = new fs2.x();
            xVar.d(cursorO);
            xVar.f233155o = 1;
            xVar.f233148h = "conv_message_content";
            uVar.f233130e.add(xVar);
        }
        ((com.tencent.mm.plugin.fts.e) cursorO).close();
        o("findConversationMessage");
        if (uVar.f233129d.f233102d.length <= 1 || this.f233105n.f233118j.contains("create_talker_message\u200b")) {
            return;
        }
        Cursor cursorM = ((ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3)).M(fs2.q.b(uVar.f233129d.f233102d[0], true), null, es2.d.f223663j, es2.d.f223666m);
        if (cursorM.moveToNext()) {
            fs2.w wVar = new fs2.w();
            wVar.f233145e = "create_talker_message\u200b";
            uVar.f233130e.add(0, wVar);
        }
        cursorM.close();
        o("findTalkerConversation");
    }
}
