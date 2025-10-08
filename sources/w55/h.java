package w55;

import android.content.ContentValues;
import android.database.Cursor;
import ht4.e0;
import ht4.f0;

/* loaded from: classes7.dex */
public class h extends f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final e0 f389076g = new e0();

    /* renamed from: d, reason: collision with root package name */
    public String f389077d;

    /* renamed from: e, reason: collision with root package name */
    public int f389078e;

    /* renamed from: f, reason: collision with root package name */
    public final un0.g f389079f = new un0.g();

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        this.f389079f.convertFrom(cursor);
        int columnIndex = cursor.getColumnIndex("content");
        this.f389077d = columnIndex >= 0 ? cursor.getString(columnIndex) : null;
        int columnIndex2 = cursor.getColumnIndex("type");
        this.f389078e = columnIndex2 >= 0 ? cursor.getInt(columnIndex2) : 0;
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        return null;
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f389076g;
    }
}
