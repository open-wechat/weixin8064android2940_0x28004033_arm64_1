package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class z1 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e2 f129521q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(e2 e2Var, fs2.t tVar) {
        super(tVar);
        this.f129521q = e2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchLimitGroupMessage";
    }

    @Override // fs2.c
    public int k() {
        return 24;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        Cursor cursorO;
        o("start");
        fs2.q qVarC = fs2.q.c(this.f233105n.f233111c, false, this.f129521q.f129303r);
        uVar.f233129d = qVarC;
        ls2.f fVar = this.f129521q.f129296h;
        fVar.getClass();
        Cursor dVar = qVarC.a() ? new xu4.d() : ((com.tencent.mm.plugin.fts.o) fVar.f223637f).o(String.format("SELECT type, subtype, entity_id, aux_index, timestamp FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND status >= 0 ORDER BY timestamp desc;", fVar.q(), fVar.o(), fVar.q(), fVar.o(), fVar.o(), qVarC.f()), null);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        while (dVar.moveToNext()) {
            String string = dVar.getString(3);
            if (hashSet.add(string)) {
                y1 y1Var = new y1(this, null);
                y1Var.f129508a = dVar.getInt(0);
                y1Var.f129509b = dVar.getInt(1);
                y1Var.f129510c = dVar.getLong(2);
                y1Var.f129511d = dVar.getString(3);
                y1Var.f129512e = dVar.getLong(4);
                arrayList.add(y1Var);
                arrayList2.add(string);
            }
            if (arrayList.size() > this.f233105n.f233117i) {
                break;
            }
        }
        dVar.close();
        uVar.f233130e = new LinkedList();
        o("findUsername");
        if (arrayList2.size() > 0) {
            ls2.f fVar2 = this.f129521q.f129296h;
            fs2.q qVar = uVar.f233129d;
            fVar2.getClass();
            if (qVar.a()) {
                cursorO = new xu4.d();
            } else {
                String strF = qVar.f();
                StringBuffer stringBuffer = new StringBuffer();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    stringBuffer.append("'");
                    stringBuffer.append(str);
                    stringBuffer.append("',");
                }
                cursorO = ((com.tencent.mm.plugin.fts.o) fVar2.f223637f).o(String.format("SELECT MessageCount(%d, aux_index) FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND aux_index IN (%s) AND status >= 0;", Integer.valueOf(arrayList2.size()), fVar2.q(), fVar2.o(), fVar2.q(), fVar2.o(), fVar2.o(), strF, stringBuffer.substring(0, stringBuffer.length() - 1)), null);
            }
            HashMap map = new HashMap();
            if (cursorO.moveToNext()) {
                String[] strArrSplit = cursorO.getString(0).split(" ");
                for (int i16 = 0; i16 < strArrSplit.length; i16 += 2) {
                    map.put(strArrSplit[i16], Integer.valueOf(x8.O(strArrSplit[i16 + 1], 0)));
                }
            }
            cursorO.close();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                y1 y1Var2 = (y1) it5.next();
                fs2.w wVar = new fs2.w();
                wVar.f233142b = y1Var2.f129508a;
                wVar.f233143c = y1Var2.f129509b;
                wVar.f233144d = y1Var2.f129510c;
                String str2 = y1Var2.f129511d;
                wVar.f233145e = str2;
                wVar.f233146f = y1Var2.f129512e;
                int iIntValue = map.containsKey(str2) ? ((Integer) map.get(wVar.f233145e)).intValue() : 1;
                if (com.tencent.mm.storage.d3.B3(wVar.f233145e) || com.tencent.mm.storage.d3.f4(wVar.f233145e)) {
                    iIntValue = 0;
                }
                wVar.f233155o = Integer.valueOf(iIntValue);
                uVar.f233130e.add(wVar);
            }
            o("findCount");
        }
        if (uVar.f233129d.f233102d.length <= 1 || uVar.f233130e.size() > 3) {
            return;
        }
        Cursor cursorM = ((ls2.b) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(3)).M(fs2.q.b(uVar.f233129d.f233102d[0], true), null, es2.d.f223663j, es2.d.f223666m);
        if (cursorM.moveToNext()) {
            fs2.w wVar2 = new fs2.w();
            wVar2.f233145e = "create_talker_message\u200b";
            uVar.f233130e.add(wVar2);
        }
        cursorM.close();
        o("findTalkerConversation");
    }
}
