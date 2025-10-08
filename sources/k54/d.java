package k54;

import android.database.Cursor;
import b64.i;
import com.tencent.mm.sdk.platformtools.m2;
import g64.e;
import ht4.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.d0;
import ph5.p0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f286400a;

    /* renamed from: b, reason: collision with root package name */
    public final g f286401b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f286402c;

    public d(i0 db6) {
        o.g(db6, "db");
        this.f286400a = db6;
        this.f286401b = h.a(new b(this));
        this.f286402c = new HashMap();
    }

    @Override // h54.a
    public void a(h54.b observer) {
        o.g(observer, "observer");
        c cVar = new c(observer);
        y().add(cVar);
        this.f286402c.put(observer, cVar);
    }

    public List w() {
        i iVarY = y();
        iVarY.getClass();
        LinkedList<b64.g> linkedList = new LinkedList();
        String strK = j1.b().k();
        if (strK == null) {
            strK = "";
        }
        Cursor cursorJ = iVarY.f12825d.j("select rowid, * from TextStatusLike where HashUserName != ? and DeleteInMsgList != 1 order by CreateTime DESC ", new String[]{strK});
        o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.g gVar = new b64.g();
            gVar.convertFrom(cursorJ);
            linkedList.add(gVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getAllInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            for (b64.g gVar2 : linkedList) {
                arrayList.add(gVar2.field_TextStatusId + '_' + gVar2.field_DisplayName + '_' + gVar2.field_CreateTime + '_' + gVar2.field_LikeId);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    public List x() {
        i iVarY = y();
        iVarY.getClass();
        String strK = j1.b().k();
        if (strK == null) {
            strK = "";
        }
        if (strK.length() == 0) {
            m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getSelfAllLikeInfos: myUserName empty", null);
            return p0.f327427d;
        }
        lt4.i0 i0Var = e.f236350v;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        lt4.i iVarD = e.f236352x.j(strK).d(e.f236354z.i(0));
        linkedList2.add(e.f236353y.u());
        lt4.d0 d0VarG = e.f236350v.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        List listK = d0VarG.a().k(iVarY.f12825d, b64.g.class);
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getSelfAllLikeInfos: " + ((ArrayList) listK).size(), null);
        return listK;
    }

    public final i y() {
        return (i) ((n) this.f286401b).getValue();
    }

    public int z(int i16) {
        String str;
        i iVarY = y();
        if (i16 < 0) {
            str = "select count(rowid) from TextStatusLike where Read != 1 and DeleteInMsgList != 1";
        } else {
            iVarY.getClass();
            str = "select count(rowid) from TextStatusLike where Read != 1 and CreateTime > " + i16 + " and DeleteInMsgList != 1";
        }
        Cursor cursorJ = iVarY.f12825d.j(str, null);
        o.f(cursorJ, "rawQuery(...)");
        int i17 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusLikeStorage", "getUnreadCount: count=" + i17 + ", afterTime=" + i16, null);
        return i17;
    }
}
