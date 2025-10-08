package q12;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import ht4.e0;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.z;

/* loaded from: classes9.dex */
public final class k implements Cursor {

    /* renamed from: d, reason: collision with root package name */
    public final ContentValues f332246d;

    /* renamed from: e, reason: collision with root package name */
    public final List f332247e;

    public k(ContentValues cv5, e0 info, List coverFields) {
        o.g(cv5, "cv");
        o.g(info, "info");
        o.g(coverFields, "coverFields");
        this.f332246d = cv5;
        this.f332247e = coverFields;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i16, CharArrayBuffer charArrayBuffer) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void deactivate() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i16) {
        return this.f332246d.getAsByteArray((String) this.f332247e.get(i16));
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return this.f332247e.size();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public String getColumnName(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return (String[]) this.f332247e.toArray(new String[0]);
    }

    @Override // android.database.Cursor
    public int getCount() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public double getDouble(int i16) {
        Double asDouble = this.f332246d.getAsDouble((String) this.f332247e.get(i16));
        if (asDouble == null) {
            return 0.0d;
        }
        return asDouble.doubleValue();
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public float getFloat(int i16) {
        Float asFloat = this.f332246d.getAsFloat((String) this.f332247e.get(i16));
        if (asFloat == null) {
            return 0.0f;
        }
        return asFloat.floatValue();
    }

    @Override // android.database.Cursor
    public int getInt(int i16) {
        Integer asInteger = this.f332246d.getAsInteger((String) this.f332247e.get(i16));
        if (asInteger == null) {
            return 0;
        }
        return asInteger.intValue();
    }

    @Override // android.database.Cursor
    public long getLong(int i16) {
        Long asLong = this.f332246d.getAsLong((String) this.f332247e.get(i16));
        if (asLong == null) {
            return 0L;
        }
        return asLong.longValue();
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public int getPosition() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public short getShort(int i16) {
        Short asShort = this.f332246d.getAsShort((String) this.f332247e.get(i16));
        if (asShort == null) {
            return (short) 0;
        }
        return asShort.shortValue();
    }

    @Override // android.database.Cursor
    public String getString(int i16) {
        return this.f332246d.getAsString((String) this.f332247e.get(i16));
    }

    @Override // android.database.Cursor
    public int getType(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean isNull(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean move(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i16) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public boolean requery() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(ContentValues contentValues, e0 e0Var, List list, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            String[] columns = e0Var.f264827c;
            o.f(columns, "columns");
            list = z.u0(columns);
        }
        this(contentValues, e0Var, list);
    }
}
