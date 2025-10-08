package ls2;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.plugin.fts.o;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.database.SQLiteStatement;
import es2.n;
import fs2.q;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b extends es2.a {

    /* renamed from: r */
    public SQLiteStatement f300235r;

    /* renamed from: s */
    public SQLiteStatement f300236s;

    /* renamed from: t */
    public SQLiteStatement f300237t;

    /* renamed from: u */
    public SQLiteStatement f300238u;

    /* renamed from: v */
    public SQLiteStatement f300239v;

    /* renamed from: w */
    public SQLiteStatement f300240w;

    /* renamed from: x */
    public SQLiteStatement f300241x;

    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).p(-102L, 6L);
        }
        ((o) this.f223637f).i("CREATE TABLE IF NOT EXISTS FTS5ChatRoomMembers (chatroom TEXT, member TEXT);");
        ((o) this.f223637f).i("CREATE INDEX IF NOT EXISTS FTS5ChatRoomMembers_chatroom ON FTS5ChatRoomMembers(chatroom);");
        ((o) this.f223637f).i("CREATE INDEX IF NOT EXISTS FTS5ChatRoomMembers_member ON FTS5ChatRoomMembers(member);");
        ((o) this.f223637f).i("CREATE TABLE IF NOT EXISTS FTS5ContactLabels (user TEXT, label_id INTEGER);");
        ((o) this.f223637f).i("CREATE INDEX IF NOT EXISTS FTS5ContactLabels_user ON FTS5ContactLabels(user);");
        ((o) this.f223637f).i("CREATE INDEX IF NOT EXISTS FTS5ContactLabels_label ON FTS5ContactLabels(label_id);");
        this.f300235r = ((o) this.f223637f).e("INSERT INTO FTS5ChatRoomMembers (chatroom, member) VALUES (?, ?);");
        this.f300236s = ((o) this.f223637f).e("DELETE FROM FTS5ChatRoomMembers WHERE chatroom=? AND member=?;");
        this.f300237t = ((o) this.f223637f).e("DELETE FROM FTS5ChatRoomMembers WHERE chatroom=?;");
        this.f300238u = ((o) this.f223637f).e("INSERT INTO FTS5ContactLabels (user, label_id) VALUES (?, ?);");
        this.f300239v = ((o) this.f223637f).e("DELETE FROM FTS5ContactLabels WHERE user=? AND label_id=?;");
        this.f300240w = ((o) this.f223637f).e("DELETE FROM FTS5ContactLabels WHERE user=?;");
        this.f300241x = ((o) this.f223637f).e("SELECT changes();");
    }

    @Override // es2.a
    public boolean D() {
        super.D();
        this.f300235r.close();
        this.f300236s.close();
        this.f300237t.close();
        this.f300238u.close();
        this.f300239v.close();
        this.f300240w.close();
        this.f300241x.close();
        return true;
    }

    public void J(String str, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        boolean zM = ((o) this.f223637f).m();
        if (!zM) {
            ((o) this.f223637f).a();
        }
        this.f300235r.bindString(1, str);
        for (String str2 : strArr) {
            this.f300235r.bindString(2, str2);
            this.f300235r.execute();
        }
        if (zM) {
            return;
        }
        ((o) this.f223637f).d();
    }

    public boolean L(q qVar) {
        int i16 = 0;
        if (qVar.a()) {
            return false;
        }
        Object[] objArr = new Object[6];
        objArr[0] = q();
        objArr[1] = o();
        objArr[2] = q();
        objArr[3] = o();
        objArr[4] = o();
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            ArrayList arrayList = (ArrayList) qVar.f233103e;
            if (i16 >= arrayList.size()) {
                objArr[5] = stringBuffer.toString();
                Cursor cursorO = ((o) this.f223637f).o(String.format("SELECT 1 FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s' AND type=131072 LIMIT 1;", objArr), null);
                boolean zMoveToNext = ((CursorWrapper) cursorO).moveToNext();
                ((com.tencent.mm.plugin.fts.e) cursorO).close();
                return zMoveToNext;
            }
            stringBuffer.append("(");
            stringBuffer.append(((fs2.o) arrayList.get(i16)).a());
            stringBuffer.append(")");
            if (i16 != arrayList.size() - 1) {
                stringBuffer.append(" OR ");
            }
            i16++;
        }
    }

    public Cursor M(q qVar, String str, int[] iArr, int[] iArr2) {
        String str2;
        if (qVar.a()) {
            return new xu4.d();
        }
        String strF = qVar.f();
        String str3 = "";
        String str4 = x8.K0(str) ? "" : String.format(" AND aux_index = '%s'", str);
        if (iArr == null || iArr.length <= 0) {
            str2 = "";
        } else {
            str2 = " AND type IN " + n.l(iArr);
        }
        if (iArr2 != null && iArr2.length > 0) {
            str3 = " AND subtype IN " + n.l(iArr2);
        }
        return ((o) this.f223637f).o(String.format("SELECT aux_index, type, subtype FROM %s NOT INDEXED JOIN %s ON (%s.docid = %s.rowid) WHERE %s MATCH '%s'" + str4 + str2 + str3 + " AND status >= 0 ORDER BY subtype;", q(), o(), q(), o(), o(), strF), null);
    }

    @Override // es2.u
    public String getName() {
        return "FTS5ContactStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 3;
    }

    @Override // es2.u
    public int getType() {
        return 3;
    }

    @Override // es2.a
    public String n() {
        return String.format("CREATE TABLE IF NOT EXISTS %s (docid INTEGER PRIMARY KEY, type INT, subtype INT DEFAULT 0, entity_id INTEGER, aux_index TEXT, timestamp INTEGER, status INT DEFAULT 0);", q());
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5ContactStorage";
    }

    @Override // es2.a
    public String r() {
        return "Contact";
    }

    @Override // es2.a
    public boolean y() {
        return !i(-102, 6);
    }
}
