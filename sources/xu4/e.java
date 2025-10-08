package xu4;

import android.database.AbstractCursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class e extends AbstractCursor {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f427793d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f427794e;

    /* renamed from: f, reason: collision with root package name */
    public int f427795f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final int f427796g;

    public e(String[] strArr) {
        this.f427793d = strArr;
        int length = strArr.length;
        this.f427796g = length;
        this.f427794e = new Object[length * 16];
    }

    public void a(Object[] objArr) {
        int length = objArr.length;
        int i16 = this.f427796g;
        if (length != i16) {
            throw new IllegalArgumentException("columnNames.length = " + i16 + ", columnValues.length = " + objArr.length);
        }
        int i17 = this.f427795f;
        this.f427795f = i17 + 1;
        int i18 = i17 * i16;
        int i19 = i18 + i16;
        Object[] objArr2 = this.f427794e;
        if (i19 > objArr2.length) {
            int length2 = objArr2.length * 2;
            if (length2 >= i19) {
                i19 = length2;
            }
            Object[] objArr3 = new Object[i19];
            this.f427794e = objArr3;
            System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        }
        System.arraycopy(objArr, 0, this.f427794e, i18, i16);
    }

    public final Object b(int i16) {
        int i17 = this.f427796g;
        if (i16 < 0 || i16 >= i17) {
            throw new CursorIndexOutOfBoundsException("Requested column: " + i16 + ", # of columns: " + i17);
        }
        int i18 = ((AbstractCursor) this).mPos;
        if (i18 < 0) {
            throw new CursorIndexOutOfBoundsException("Before first row.");
        }
        if (i18 < this.f427795f) {
            return this.f427794e[(i18 * i17) + i16];
        }
        throw new CursorIndexOutOfBoundsException("After last row.");
    }

    public int c(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return 4;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return 2;
        }
        return ((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) ? 1 : 3;
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public void fillWindow(int i16, CursorWindow cursorWindow) {
        boolean zPutNull;
        if (i16 < 0 || i16 >= this.f427795f) {
            return;
        }
        cursorWindow.acquireReference();
        try {
            int position = getPosition();
            int columnCount = getColumnCount();
            cursorWindow.clear();
            cursorWindow.setStartPosition(i16);
            cursorWindow.setNumColumns(columnCount);
            if (moveToPosition(i16)) {
                while (cursorWindow.allocRow()) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= columnCount) {
                            break;
                        }
                        int iC = c(b(i17));
                        if (iC == 0) {
                            zPutNull = cursorWindow.putNull(i16, i17);
                        } else if (iC == 1) {
                            zPutNull = cursorWindow.putLong(getLong(i17), i16, i17);
                        } else if (iC == 2) {
                            zPutNull = cursorWindow.putDouble(getDouble(i17), i16, i17);
                        } else if (iC != 4) {
                            String string = getString(i17);
                            zPutNull = string != null ? cursorWindow.putString(string, i16, i17) : cursorWindow.putNull(i16, i17);
                        } else {
                            byte[] blob = getBlob(i17);
                            zPutNull = blob != null ? cursorWindow.putBlob(blob, i16, i17) : cursorWindow.putNull(i16, i17);
                        }
                        if (!zPutNull) {
                            cursorWindow.freeLastRow();
                            break;
                        }
                        i17++;
                    }
                    i16++;
                    if (!moveToNext()) {
                        break;
                    }
                }
            }
            moveToPosition(position);
        } catch (IllegalStateException unused) {
        } catch (Throwable th6) {
            cursorWindow.releaseReference();
            throw th6;
        }
        cursorWindow.releaseReference();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i16) {
        return (byte[]) b(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f427793d;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.f427795f;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return 0.0d;
        }
        return objB instanceof Number ? ((Number) objB).doubleValue() : x8.F(objB.toString(), 0.0d);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return 0.0f;
        }
        return objB instanceof Number ? ((Number) objB).floatValue() : x8.K(objB.toString(), 0.0f);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return 0;
        }
        return objB instanceof Number ? ((Number) objB).intValue() : x8.O(objB.toString(), 0);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return 0L;
        }
        return objB instanceof Number ? ((Number) objB).longValue() : x8.U(objB.toString(), 0L);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return (short) 0;
        }
        return objB instanceof Number ? ((Number) objB).shortValue() : Short.parseShort(objB.toString());
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int i16) {
        Object objB = b(i16);
        if (objB == null) {
            return null;
        }
        return objB.toString();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getType(int i16) {
        return c(b(i16));
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i16) {
        return b(i16) == null;
    }
}
