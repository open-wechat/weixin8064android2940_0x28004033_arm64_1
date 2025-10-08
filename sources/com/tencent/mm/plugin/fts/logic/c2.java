package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c2 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public int f129273q;

    /* renamed from: r, reason: collision with root package name */
    public int f129274r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e2 f129275s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129275s = e2Var;
        this.f129273q = 0;
        this.f129274r = 0;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchTopGroupMessageTask";
    }

    @Override // fs2.c
    public String j() {
        return String.format("{totalMsgCount: %d conversationCount: %d}", Integer.valueOf(this.f129273q), Integer.valueOf(this.f129274r));
    }

    @Override // fs2.c
    public int k() {
        return 15;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        String str;
        Cursor cursorO;
        o("start");
        uVar.f233129d = fs2.q.c(this.f233105n.f233111c, false, this.f129275s.f129303r);
        uVar.f233130e = new LinkedList();
        ls2.f fVar = this.f129275s.f129296h;
        fs2.q qVar = uVar.f233129d;
        int i16 = this.f233105n.f233117i;
        fVar.getClass();
        if (qVar.a()) {
            cursorO = new xu4.d();
        } else {
            String strF = qVar.f();
            if (i16 != Integer.MAX_VALUE) {
                str = " LIMIT " + (i16 + 1);
            } else {
                str = "";
            }
            cursorO = ((com.tencent.mm.plugin.fts.o) fVar.f223637f).o(String.format("SELECT type, subtype, entity_id, aux_index, MAX(timestamp) as maxTime, count(aux_index) as msgCount, talker FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND status >= 0 GROUP BY aux_index ORDER BY timestamp desc" + str + ";", fVar.q(), fVar.o(), fVar.q(), fVar.o(), fVar.o(), strF), null);
        }
        while (cursorO.moveToNext()) {
            fs2.w wVar = new fs2.w();
            wVar.f233142b = cursorO.getInt(0);
            wVar.f233143c = cursorO.getInt(1);
            wVar.f233144d = cursorO.getLong(2);
            wVar.f233145e = cursorO.getString(3);
            wVar.f233146f = cursorO.getLong(4);
            int i17 = cursorO.getInt(5);
            if (com.tencent.mm.storage.d3.f4(wVar.f233145e) || com.tencent.mm.storage.d3.B3(wVar.f233145e)) {
                wVar.f233147g = cursorO.getString(6);
            }
            wVar.f233155o = Integer.valueOf(i17);
            uVar.f233130e.add(wVar);
            this.f129273q += ((Integer) wVar.f233155o).intValue();
            this.f129274r++;
        }
        cursorO.close();
        o("groupMessage");
        String[] strArr = uVar.f233129d.f233102d;
        if (strArr.length > 1) {
            Cursor cursorM = ((ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3)).M(fs2.q.b(strArr[0], true), null, es2.d.f223663j, es2.d.f223666m);
            if (cursorM.moveToNext()) {
                fs2.w wVar2 = new fs2.w();
                wVar2.f233145e = "create_talker_message\u200b";
                uVar.f233130e.add(0, wVar2);
            }
            cursorM.close();
            o("findTalkerConversation");
        }
    }
}
