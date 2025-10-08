package ls2;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.tencent.mm.plugin.fts.o;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class d extends es2.a {

    /* renamed from: r */
    public SQLiteStatement f300244r;

    @Override // es2.a
    public void B() {
        if (y()) {
            ((o) this.f223637f).i(String.format("DROP TABLE IF EXISTS %s", "Feature"));
            H(-101L, 3L);
        }
        if (!((o) this.f223637f).n("Feature")) {
            ((o) this.f223637f).i("CREATE TABLE IF NOT EXISTS Feature ( " + fs2.f.f233058J.f264829e + ");");
        }
        this.f300244r = ((o) this.f223637f).e(String.format("INSERT INTO %s (featureId, title, titlePY, titleShortPY, tag, actionType, url, helpUrl, updateUrl, androidUrl, iconPath, timestamp) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", "Feature"));
    }

    @Override // es2.a
    public boolean D() {
        super.D();
        this.f300244r.close();
        return true;
    }

    public fs2.f J(int i16) {
        Cursor cursorO = ((o) this.f223637f).o("Select * from Feature where featureId = " + i16, null);
        try {
            if (!((CursorWrapper) cursorO).moveToFirst()) {
                return null;
            }
            fs2.f fVar = new fs2.f();
            fVar.convertFrom(cursorO);
            return fVar;
        } finally {
            ((com.tencent.mm.plugin.fts.e) cursorO).close();
        }
    }

    public boolean L(List list) {
        boolean zM = ((o) this.f223637f).m();
        if (!zM) {
            ((o) this.f223637f).a();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fs2.f fVar = (fs2.f) it.next();
            try {
                this.f300244r.bindLong(1, fVar.field_featureId);
                this.f300244r.bindString(2, fVar.field_title);
                this.f300244r.bindString(3, fVar.field_titlePY);
                this.f300244r.bindString(4, fVar.field_titleShortPY);
                this.f300244r.bindString(5, fVar.field_tag);
                this.f300244r.bindLong(6, fVar.field_actionType);
                this.f300244r.bindString(7, fVar.field_url);
                this.f300244r.bindString(8, fVar.field_helpUrl);
                this.f300244r.bindString(9, fVar.field_updateUrl);
                this.f300244r.bindString(10, fVar.field_androidUrl);
                this.f300244r.bindString(11, fVar.field_iconPath);
                this.f300244r.bindLong(12, fVar.field_timestamp);
                this.f300244r.executeInsert();
            } catch (Exception unused) {
            }
        }
        if (!zM) {
            ((o) this.f223637f).d();
        }
        return true;
    }

    @Override // es2.u
    public String getName() {
        return "FTS5FeatureStorage";
    }

    @Override // es2.u
    public int getPriority() {
        return 17;
    }

    @Override // es2.u
    public int getType() {
        return 17;
    }

    @Override // es2.a
    public String p() {
        return "MicroMsg.FTS.FTS5FeatureStorage";
    }

    @Override // es2.a
    public String r() {
        return "Feature";
    }

    @Override // es2.a
    public boolean x() {
        return true;
    }

    @Override // es2.a
    public boolean y() {
        return !i(-101, 3);
    }
}
