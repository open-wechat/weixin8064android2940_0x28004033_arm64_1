package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.sqlite.CursorWrapper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new DataHolderCreator();
    private static final Builder zznt = new com.google.android.gms.common.data.zza(new String[0], null);
    private boolean mClosed;
    private final int zzal;
    private final int zzam;
    private final String[] zznm;
    private Bundle zznn;
    private final CursorWindow[] zzno;
    private final Bundle zznp;
    private int[] zznq;
    private int zznr;
    private boolean zzns;

    public static class Builder {
        private final String[] zznm;
        private final ArrayList<HashMap<String, Object>> zznu;
        private final String zznv;
        private final HashMap<Object, Integer> zznw;
        private boolean zznx;
        private String zzny;

        private Builder(String[] strArr, String str) {
            this.zznm = (String[]) Preconditions.checkNotNull(strArr);
            this.zznu = new ArrayList<>();
            this.zznv = str;
            this.zznw = new HashMap<>();
            this.zznx = false;
            this.zzny = null;
        }

        private final boolean zzg(String str) {
            Asserts.checkNotNull(str);
            return this.zznx && str.equals(this.zzny);
        }

        public DataHolder build(int i16) {
            return new DataHolder(this, i16, (Bundle) null, (com.google.android.gms.common.data.zza) (0 == true ? 1 : 0));
        }

        public boolean containsRowWithValue(String str, Object obj) {
            int size = this.zznu.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (Objects.equal(this.zznu.get(i16).get(str), obj)) {
                    return true;
                }
            }
            return false;
        }

        public Builder descendingSort(String str) {
            if (zzg(str)) {
                return this;
            }
            sort(str);
            Collections.reverse(this.zznu);
            return this;
        }

        public int getCount() {
            return this.zznu.size();
        }

        public void modifyUniqueRowValue(Object obj, String str, Object obj2) {
            Integer num;
            if (this.zznv == null || (num = this.zznw.get(obj)) == null) {
                return;
            }
            this.zznu.get(num.intValue()).put(str, obj2);
        }

        public Builder removeRowsWithValue(String str, Object obj) {
            for (int size = this.zznu.size() - 1; size >= 0; size--) {
                if (Objects.equal(this.zznu.get(size).get(str), obj)) {
                    this.zznu.remove(size);
                }
            }
            return this;
        }

        public Builder sort(String str) {
            if (zzg(str)) {
                return this;
            }
            Collections.sort(this.zznu, new zza(str));
            if (this.zznv != null) {
                this.zznw.clear();
                int size = this.zznu.size();
                for (int i16 = 0; i16 < size; i16++) {
                    Object obj = this.zznu.get(i16).get(this.zznv);
                    if (obj != null) {
                        this.zznw.put(obj, Integer.valueOf(i16));
                    }
                }
            }
            this.zznx = true;
            this.zzny = str;
            return this;
        }

        public Builder withRow(ContentValues contentValues) {
            Asserts.checkNotNull(contentValues);
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return withRow(map);
        }

        public /* synthetic */ Builder(String[] strArr, String str, com.google.android.gms.common.data.zza zzaVar) {
            this(strArr, str);
        }

        public DataHolder build(int i16, Bundle bundle) {
            return new DataHolder(this, i16, bundle, -1, (com.google.android.gms.common.data.zza) null);
        }

        public Builder withRow(HashMap<String, Object> map) {
            Object obj;
            int iIntValue;
            Asserts.checkNotNull(map);
            String str = this.zznv;
            if (str == null || (obj = map.get(str)) == null) {
                iIntValue = -1;
            } else {
                Integer num = this.zznw.get(obj);
                if (num == null) {
                    this.zznw.put(obj, Integer.valueOf(this.zznu.size()));
                    iIntValue = -1;
                } else {
                    iIntValue = num.intValue();
                }
            }
            if (iIntValue == -1) {
                this.zznu.add(map);
            } else {
                this.zznu.remove(iIntValue);
                this.zznu.add(iIntValue, map);
            }
            this.zznx = false;
            return this;
        }

        public DataHolder build(int i16, Bundle bundle, int i17) {
            return new DataHolder(this, i16, bundle, i17, (com.google.android.gms.common.data.zza) null);
        }
    }

    public static class DataHolderException extends RuntimeException {
        public DataHolderException(String str) {
            super(str);
        }
    }

    public static final class zza implements Comparator<HashMap<String, Object>> {
        private final String zznz;

        public zza(String str) {
            this.zznz = (String) Preconditions.checkNotNull(str);
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(HashMap<String, Object> map, HashMap<String, Object> map2) {
            Object objCheckNotNull = Preconditions.checkNotNull(map.get(this.zznz));
            Object objCheckNotNull2 = Preconditions.checkNotNull(map2.get(this.zznz));
            if (objCheckNotNull.equals(objCheckNotNull2)) {
                return 0;
            }
            if (objCheckNotNull instanceof Boolean) {
                return ((Boolean) objCheckNotNull).compareTo((Boolean) objCheckNotNull2);
            }
            if (objCheckNotNull instanceof Long) {
                return ((Long) objCheckNotNull).compareTo((Long) objCheckNotNull2);
            }
            if (objCheckNotNull instanceof Integer) {
                return ((Integer) objCheckNotNull).compareTo((Integer) objCheckNotNull2);
            }
            if (objCheckNotNull instanceof String) {
                return ((String) objCheckNotNull).compareTo((String) objCheckNotNull2);
            }
            if (objCheckNotNull instanceof Double) {
                return ((Double) objCheckNotNull).compareTo((Double) objCheckNotNull2);
            }
            if (objCheckNotNull instanceof Float) {
                return ((Float) objCheckNotNull).compareTo((Float) objCheckNotNull2);
            }
            String strValueOf = String.valueOf(objCheckNotNull);
            StringBuilder sb6 = new StringBuilder(strValueOf.length() + 24);
            sb6.append("Unknown type for lValue ");
            sb6.append(strValueOf);
            throw new IllegalArgumentException(sb6.toString());
        }
    }

    public DataHolder(int i16, String[] strArr, CursorWindow[] cursorWindowArr, int i17, Bundle bundle) {
        this.mClosed = false;
        this.zzns = true;
        this.zzal = i16;
        this.zznm = strArr;
        this.zzno = cursorWindowArr;
        this.zzam = i17;
        this.zznp = bundle;
    }

    public static Builder builder(String[] strArr) {
        return new Builder(strArr, null, 0 == true ? 1 : 0);
    }

    public static DataHolder empty(int i16) {
        return empty(i16, null);
    }

    private final void zza(String str, int i16) {
        Bundle bundle = this.zznn;
        if (bundle == null || !bundle.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i16 < 0 || i16 >= this.zznr) {
            throw new CursorIndexOutOfBoundsException(i16, this.zznr);
        }
    }

    public final void clearColumn(String str, int i16, int i17) {
        zza(str, i16);
        this.zzno[i17].putNull(i16, this.zznn.getInt(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                int i16 = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.zzno;
                    if (i16 >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i16].close();
                    i16++;
                }
            }
        }
    }

    public final void copyToBuffer(String str, int i16, int i17, CharArrayBuffer charArrayBuffer) {
        zza(str, i16);
        this.zzno[i17].copyStringToBuffer(i16, this.zznn.getInt(str), charArrayBuffer);
    }

    public final void disableLeakDetection() {
        this.zzns = false;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.zzns && this.zzno.length > 0 && !isClosed()) {
                close();
                new StringBuilder(String.valueOf(toString()).length() + 178);
            }
        } finally {
            super.finalize();
        }
    }

    public final boolean getBoolean(String str, int i16, int i17) {
        zza(str, i16);
        return Long.valueOf(this.zzno[i17].getLong(i16, this.zznn.getInt(str))).longValue() == 1;
    }

    public final byte[] getByteArray(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getBlob(i16, this.zznn.getInt(str));
    }

    public final int getCount() {
        return this.zznr;
    }

    public final double getDouble(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getDouble(i16, this.zznn.getInt(str));
    }

    public final float getFloat(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getFloat(i16, this.zznn.getInt(str));
    }

    public final int getInteger(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getInt(i16, this.zznn.getInt(str));
    }

    public final long getLong(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getLong(i16, this.zznn.getInt(str));
    }

    public final Bundle getMetadata() {
        return this.zznp;
    }

    public final int getStatusCode() {
        return this.zzam;
    }

    public final String getString(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].getString(i16, this.zznn.getInt(str));
    }

    public final int getWindowIndex(int i16) {
        int[] iArr;
        int i17 = 0;
        Preconditions.checkState(i16 >= 0 && i16 < this.zznr);
        while (true) {
            iArr = this.zznq;
            if (i17 >= iArr.length) {
                break;
            }
            if (i16 < iArr[i17]) {
                i17--;
                break;
            }
            i17++;
        }
        return i17 == iArr.length ? i17 - 1 : i17;
    }

    public final boolean hasColumn(String str) {
        return this.zznn.containsKey(str);
    }

    public final boolean hasNull(String str, int i16, int i17) {
        zza(str, i16);
        return this.zzno[i17].isNull(i16, this.zznn.getInt(str));
    }

    public final boolean isClosed() {
        boolean z16;
        synchronized (this) {
            z16 = this.mClosed;
        }
        return z16;
    }

    public final void logCursorMetadataForDebugging() {
        int length = this.zzno.length;
        int length2 = this.zznq.length;
        int i16 = 0;
        while (true) {
            int[] iArr = this.zznq;
            if (i16 >= iArr.length) {
                return;
            }
            int i17 = iArr[i16];
            this.zzno[i16].getNumRows();
            this.zzno[i16].getStartPosition();
            i16++;
        }
    }

    public final Uri parseUri(String str, int i16, int i17) {
        String string = getString(str, i16, i17);
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    public final void replaceValue(String str, int i16, int i17, double d16) {
        zza(str, i16);
        this.zzno[i17].putDouble(d16, i16, this.zznn.getInt(str));
    }

    public final void validateContents() {
        this.zznn = new Bundle();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            String[] strArr = this.zznm;
            if (i17 >= strArr.length) {
                break;
            }
            this.zznn.putInt(strArr[i17], i17);
            i17++;
        }
        this.zznq = new int[this.zzno.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.zzno;
            if (i16 >= cursorWindowArr.length) {
                this.zznr = numRows;
                return;
            }
            this.zznq[i16] = numRows;
            numRows += this.zzno[i16].getNumRows() - (numRows - cursorWindowArr[i16].getStartPosition());
            i16++;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeStringArray(parcel, 1, this.zznm, false);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.zzno, i16, false);
        SafeParcelWriter.writeInt(parcel, 3, getStatusCode());
        SafeParcelWriter.writeBundle(parcel, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(parcel, 1000, this.zzal);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        if ((i16 & 1) != 0) {
            close();
        }
    }

    public DataHolder(Cursor cursor, int i16, Bundle bundle) {
        this(new CursorWrapper(cursor), i16, bundle);
    }

    public static Builder builder(String[] strArr, String str) {
        Preconditions.checkNotNull(str);
        return new Builder(strArr, str, null);
    }

    public static DataHolder empty(int i16, Bundle bundle) {
        return new DataHolder(zznt, i16, bundle);
    }

    private static CursorWindow[] zza(Builder builder, int i16) {
        long jLongValue;
        if (builder.zznm.length == 0) {
            return new CursorWindow[0];
        }
        List listSubList = (i16 < 0 || i16 >= builder.zznu.size()) ? builder.zznu : builder.zznu.subList(0, i16);
        int size = listSubList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(builder.zznm.length);
        int i17 = 0;
        boolean z16 = false;
        while (i17 < size) {
            try {
                if (!cursorWindow.allocRow()) {
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i17);
                    cursorWindow.setNumColumns(builder.zznm.length);
                    arrayList.add(cursorWindow);
                    if (!cursorWindow.allocRow()) {
                        arrayList.remove(cursorWindow);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) listSubList.get(i17);
                boolean zPutDouble = true;
                for (int i18 = 0; i18 < builder.zznm.length && zPutDouble; i18++) {
                    String str = builder.zznm[i18];
                    Object obj = map.get(str);
                    if (obj == null) {
                        zPutDouble = cursorWindow.putNull(i17, i18);
                    } else if (obj instanceof String) {
                        zPutDouble = cursorWindow.putString((String) obj, i17, i18);
                    } else {
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else if (obj instanceof Integer) {
                            zPutDouble = cursorWindow.putLong(((Integer) obj).intValue(), i17, i18);
                        } else if (obj instanceof Boolean) {
                            jLongValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        } else if (obj instanceof byte[]) {
                            zPutDouble = cursorWindow.putBlob((byte[]) obj, i17, i18);
                        } else if (obj instanceof Double) {
                            zPutDouble = cursorWindow.putDouble(((Double) obj).doubleValue(), i17, i18);
                        } else {
                            if (!(obj instanceof Float)) {
                                String strValueOf = String.valueOf(obj);
                                StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 32 + strValueOf.length());
                                sb6.append("Unsupported object for column ");
                                sb6.append(str);
                                sb6.append(": ");
                                sb6.append(strValueOf);
                                throw new IllegalArgumentException(sb6.toString());
                            }
                            zPutDouble = cursorWindow.putDouble(((Float) obj).floatValue(), i17, i18);
                        }
                        zPutDouble = cursorWindow.putLong(jLongValue, i17, i18);
                    }
                }
                if (zPutDouble) {
                    z16 = false;
                } else {
                    if (z16) {
                        throw new DataHolderException("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    cursorWindow.freeLastRow();
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i17);
                    cursorWindow.setNumColumns(builder.zznm.length);
                    arrayList.add(cursorWindow);
                    i17--;
                    z16 = true;
                }
                i17++;
            } catch (RuntimeException e16) {
                int size2 = arrayList.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    ((CursorWindow) arrayList.get(i19)).close();
                }
                throw e16;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    public final void replaceValue(String str, int i16, int i17, long j16) {
        zza(str, i16);
        this.zzno[i17].putLong(j16, i16, this.zznn.getInt(str));
    }

    private DataHolder(Builder builder, int i16, Bundle bundle) {
        this(builder.zznm, zza(builder, -1), i16, bundle);
    }

    private static CursorWindow[] zza(CursorWrapper cursorWrapper) {
        int startPosition;
        ArrayList arrayList = new ArrayList();
        try {
            int count = cursorWrapper.getCount();
            CursorWindow window = cursorWrapper.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                startPosition = 0;
            } else {
                window.acquireReference();
                cursorWrapper.setWindow(null);
                arrayList.add(window);
                startPosition = window.getNumRows();
            }
            while (startPosition < count) {
                if (!cursorWrapper.moveToPosition(startPosition)) {
                    break;
                }
                CursorWindow window2 = cursorWrapper.getWindow();
                if (window2 != null) {
                    window2.acquireReference();
                    cursorWrapper.setWindow(null);
                } else {
                    window2 = new CursorWindow(false);
                    window2.setStartPosition(startPosition);
                    cursorWrapper.fillWindow(startPosition, window2);
                }
                if (window2.getNumRows() == 0) {
                    break;
                }
                arrayList.add(window2);
                startPosition = window2.getStartPosition() + window2.getNumRows();
            }
            cursorWrapper.close();
            return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
        } catch (Throwable th6) {
            cursorWrapper.close();
            throw th6;
        }
    }

    public final void replaceValue(String str, int i16, int i17, String str2) {
        zza(str, i16);
        this.zzno[i17].putString(str2, i16, this.zznn.getInt(str));
    }

    private DataHolder(Builder builder, int i16, Bundle bundle, int i17) {
        this(builder.zznm, zza(builder, i17), i16, bundle);
    }

    public final void replaceValue(String str, int i16, int i17, byte[] bArr) {
        zza(str, i16);
        this.zzno[i17].putBlob(bArr, i16, this.zznn.getInt(str));
    }

    public /* synthetic */ DataHolder(Builder builder, int i16, Bundle bundle, int i17, com.google.android.gms.common.data.zza zzaVar) {
        this(builder, i16, bundle, i17);
    }

    public /* synthetic */ DataHolder(Builder builder, int i16, Bundle bundle, com.google.android.gms.common.data.zza zzaVar) {
        this(builder, i16, (Bundle) null);
    }

    public DataHolder(CursorWrapper cursorWrapper, int i16, Bundle bundle) {
        this(cursorWrapper.getColumnNames(), zza(cursorWrapper), i16, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i16, Bundle bundle) {
        this.mClosed = false;
        this.zzns = true;
        this.zzal = 1;
        this.zznm = (String[]) Preconditions.checkNotNull(strArr);
        this.zzno = (CursorWindow[]) Preconditions.checkNotNull(cursorWindowArr);
        this.zzam = i16;
        this.zznp = bundle;
        validateContents();
    }
}
