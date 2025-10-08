package g5;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.CancellationSignal;
import e5.q;
import i5.h;

/* loaded from: classes11.dex */
public abstract class b {
    public static Cursor a(q qVar, h hVar, boolean z16, CancellationSignal cancellationSignal) {
        Cursor cursorG = qVar.g(hVar, cancellationSignal);
        if (z16 && (cursorG instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorG;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(abstractWindowedCursor.getColumnNames(), abstractWindowedCursor.getCount());
                    while (abstractWindowedCursor.moveToNext()) {
                        Object[] objArr = new Object[abstractWindowedCursor.getColumnCount()];
                        for (int i16 = 0; i16 < abstractWindowedCursor.getColumnCount(); i16++) {
                            int type = abstractWindowedCursor.getType(i16);
                            if (type == 0) {
                                objArr[i16] = null;
                            } else if (type == 1) {
                                objArr[i16] = Long.valueOf(abstractWindowedCursor.getLong(i16));
                            } else if (type == 2) {
                                objArr[i16] = Double.valueOf(abstractWindowedCursor.getDouble(i16));
                            } else if (type == 3) {
                                objArr[i16] = abstractWindowedCursor.getString(i16);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i16] = abstractWindowedCursor.getBlob(i16);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    return matrixCursor;
                } finally {
                    abstractWindowedCursor.close();
                }
            }
        }
        return cursorG;
    }
}
