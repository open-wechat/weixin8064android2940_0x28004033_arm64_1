package i54;

import android.database.Cursor;
import b64.e;
import com.tencent.mm.sdk.platformtools.m2;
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

/* loaded from: classes10.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f267131a;

    /* renamed from: b, reason: collision with root package name */
    public final g f267132b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f267133c;

    public d(i0 db6) {
        o.g(db6, "db");
        this.f267131a = db6;
        this.f267132b = h.a(new b(this));
        this.f267133c = new HashMap();
    }

    @Override // h54.a
    public void a(h54.b observer) {
        o.g(observer, "observer");
        c cVar = new c(observer);
        x().add(cVar);
        this.f267133c.put(observer, cVar);
        m2.j("MicroMsg.TextStatus.StatusCommentNativeStorage", "observe: " + observer.hashCode(), null);
    }

    public List w() {
        e eVarX = x();
        eVarX.getClass();
        LinkedList<b64.d> linkedList = new LinkedList();
        Cursor cursorJ = eVarX.f12812d.j("select rowid, * from TextStatusComment where DeleteInMsgList != 1 order by CreateTime DESC ", null);
        o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.d dVar = new b64.d();
            dVar.convertFrom(cursorJ);
            linkedList.add(dVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusCommentStorage", "getAllInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            for (b64.d dVar2 : linkedList) {
                arrayList.add(dVar2.field_CommentId + '_' + dVar2.field_CommentContent);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    public final e x() {
        return (e) ((n) this.f267132b).getValue();
    }

    public List y() {
        e eVarX = x();
        eVarX.getClass();
        LinkedList<b64.d> linkedList = new LinkedList();
        Cursor cursorJ = eVarX.f12812d.j("select rowid,* from TextStatusComment where Read != 1 and DeleteInMsgList != 1", null);
        o.f(cursorJ, "rawQuery(...)");
        while (cursorJ.moveToNext()) {
            b64.d dVar = new b64.d();
            dVar.convertFrom(cursorJ);
            linkedList.add(dVar);
        }
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusCommentStorage", "getUnreadInfos: size=" + linkedList.size(), null);
        if (!linkedList.isEmpty()) {
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            for (b64.d dVar2 : linkedList) {
                arrayList.add(dVar2.field_CommentId + '_' + dVar2.field_CommentContent);
            }
            arrayList.toString();
        }
        return linkedList;
    }

    public int z(int i16) {
        String str;
        e eVarX = x();
        if (i16 < 0) {
            str = "select count(rowid) from TextStatusComment where Read != 1 and DeleteInMsgList != 1";
        } else {
            eVarX.getClass();
            str = "select count(rowid) from TextStatusComment where Read != 1 and CreateTime >= " + i16 + " and DeleteInMsgList != 1";
        }
        Cursor cursorJ = eVarX.f12812d.j(str, null);
        o.f(cursorJ, "rawQuery(...)");
        int i17 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        m2.j("MicroMsg.TextStatus.TextStatusCommentStorage", "getUnreadCount: size=" + i17 + ", afterTime=" + i16, null);
        return i17;
    }
}
