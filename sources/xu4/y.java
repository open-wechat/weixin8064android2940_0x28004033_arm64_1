package xu4;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.tencent.wcdb.compat.SQLiteDatabase;
import ht4.h0;

/* loaded from: classes10.dex */
public class y implements Cursor, h0 {

    /* renamed from: d, reason: collision with root package name */
    public Cursor f427851d;

    /* renamed from: e, reason: collision with root package name */
    public final x f427852e;

    /* renamed from: f, reason: collision with root package name */
    public final CancellationSignal f427853f = new CancellationSignal();

    public y(x xVar) {
        this.f427852e = xVar;
    }

    @Override // ht4.h0
    public boolean a() {
        return this.f427853f.isCanceled();
    }

    public final void b() {
        if (this.f427851d == null) {
            z$$a z__a = (z$$a) this.f427852e;
            SQLiteDatabase sQLiteDatabase = z__a.f427858a.f427856a;
            String[] strArr = z__a.f427860c;
            String str = z__a.f427859b;
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, strArr, this.f427853f);
            z.n(cursorRawQuery, str);
            this.f427851d = cursorRawQuery;
        }
    }

    @Override // ht4.h0
    public void cancel() {
        this.f427853f.cancel();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Cursor cursor = this.f427851d;
        if (cursor != null) {
            cursor.close();
        }
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i16, CharArrayBuffer charArrayBuffer) {
        b();
        this.f427851d.copyStringToBuffer(i16, charArrayBuffer);
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i16) {
        b();
        return this.f427851d.getBlob(i16);
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        b();
        return this.f427851d.getColumnCount();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        b();
        return this.f427851d.getColumnIndex(str);
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        b();
        return this.f427851d.getColumnIndexOrThrow(str);
    }

    @Override // android.database.Cursor
    public String getColumnName(int i16) {
        b();
        return this.f427851d.getColumnName(i16);
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        b();
        return this.f427851d.getColumnNames();
    }

    @Override // android.database.Cursor
    public int getCount() {
        b();
        return this.f427851d.getCount();
    }

    @Override // android.database.Cursor
    public double getDouble(int i16) {
        b();
        return this.f427851d.getDouble(i16);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int i16) {
        b();
        return this.f427851d.getFloat(i16);
    }

    @Override // android.database.Cursor
    public int getInt(int i16) {
        b();
        return this.f427851d.getInt(i16);
    }

    @Override // android.database.Cursor
    public long getLong(int i16) {
        b();
        return this.f427851d.getLong(i16);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        b();
        return this.f427851d.getPosition();
    }

    @Override // android.database.Cursor
    public short getShort(int i16) {
        b();
        return this.f427851d.getShort(i16);
    }

    @Override // android.database.Cursor
    public String getString(int i16) {
        b();
        return this.f427851d.getString(i16);
    }

    @Override // android.database.Cursor
    public int getType(int i16) {
        b();
        return this.f427851d.getType(i16);
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        b();
        return this.f427851d.isAfterLast();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        b();
        return this.f427851d.isBeforeFirst();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        Cursor cursor = this.f427851d;
        if (cursor == null) {
            return true;
        }
        return cursor.isClosed();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        b();
        return this.f427851d.isFirst();
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        b();
        return this.f427851d.isLast();
    }

    @Override // android.database.Cursor
    public boolean isNull(int i16) {
        b();
        return this.f427851d.isNull(i16);
    }

    @Override // android.database.Cursor
    public boolean move(int i16) {
        b();
        return this.f427851d.move(i16);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        b();
        return this.f427851d.moveToFirst();
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        b();
        return this.f427851d.moveToLast();
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        b();
        return this.f427851d.moveToNext();
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i16) {
        b();
        return this.f427851d.moveToPosition(i16);
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        b();
        return this.f427851d.moveToPrevious();
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return null;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}
