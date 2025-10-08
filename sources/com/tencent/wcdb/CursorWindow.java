package com.tencent.wcdb;

import android.content.res.Resources;
import android.database.CharArrayBuffer;
import android.os.Parcel;
import android.os.Parcelable;
import com.eclipsesource.mmv8.Platform;
import com.tencent.wcdb.database.SQLiteClosable;

/* loaded from: classes10.dex */
public class CursorWindow extends SQLiteClosable implements Parcelable {
    public static final Parcelable.Creator<CursorWindow> CREATOR;
    private static final String STATS_TAG = "WCDB.CursorWindowStats";
    private static int sCursorWindowSize;
    private final String mName;
    private int mStartPos;
    public long mWindowPtr;

    static {
        int identifier = Resources.getSystem().getIdentifier("config_cursorWindowSize", "integer", Platform.ANDROID);
        if (identifier != 0) {
            sCursorWindowSize = Resources.getSystem().getInteger(identifier) * 1024;
        } else {
            sCursorWindowSize = 2097152;
        }
        CREATOR = new Parcelable.Creator<CursorWindow>() { // from class: com.tencent.wcdb.CursorWindow.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CursorWindow createFromParcel(Parcel parcel) {
                return new CursorWindow(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CursorWindow[] newArray(int i16) {
                return new CursorWindow[i16];
            }
        };
    }

    private void dispose() {
        long j16 = this.mWindowPtr;
        if (j16 != 0) {
            nativeDispose(j16);
            this.mWindowPtr = 0L;
        }
    }

    private static native boolean nativeAllocRow(long j16);

    private static native void nativeClear(long j16);

    private static native void nativeCopyStringToBuffer(long j16, int i16, int i17, CharArrayBuffer charArrayBuffer);

    private static native long nativeCreate(String str, int i16);

    private static native void nativeDispose(long j16);

    private static native void nativeFreeLastRow(long j16);

    private static native byte[] nativeGetBlob(long j16, int i16, int i17);

    private static native double nativeGetDouble(long j16, int i16, int i17);

    private static native long nativeGetLong(long j16, int i16, int i17);

    private static native int nativeGetNumRows(long j16);

    private static native String nativeGetString(long j16, int i16, int i17);

    private static native int nativeGetType(long j16, int i16, int i17);

    private static native boolean nativePutBlob(long j16, byte[] bArr, int i16, int i17);

    private static native boolean nativePutDouble(long j16, double d16, int i16, int i17);

    private static native boolean nativePutLong(long j16, long j17, int i16, int i17);

    private static native boolean nativePutNull(long j16, int i16, int i17);

    private static native boolean nativePutString(long j16, String str, int i16, int i17);

    private static native boolean nativeSetNumColumns(long j16, int i16);

    public static CursorWindow newFromParcel(Parcel parcel) {
        return CREATOR.createFromParcel(parcel);
    }

    public static int windowSize(int i16) {
        int i17 = sCursorWindowSize;
        if (i16 > 0) {
            sCursorWindowSize = i16;
        }
        return i17;
    }

    public boolean allocRow() {
        acquireReference();
        try {
            return nativeAllocRow(this.mWindowPtr);
        } finally {
            releaseReference();
        }
    }

    public void clear() {
        acquireReference();
        try {
            this.mStartPos = 0;
            nativeClear(this.mWindowPtr);
        } finally {
            releaseReference();
        }
    }

    public void copyStringToBuffer(int i16, int i17, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        acquireReference();
        try {
            nativeCopyStringToBuffer(this.mWindowPtr, i16 - this.mStartPos, i17, charArrayBuffer);
        } finally {
            releaseReference();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public void freeLastRow() {
        acquireReference();
        try {
            nativeFreeLastRow(this.mWindowPtr);
        } finally {
            releaseReference();
        }
    }

    public byte[] getBlob(int i16, int i17) {
        acquireReference();
        try {
            return nativeGetBlob(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public double getDouble(int i16, int i17) {
        acquireReference();
        try {
            return nativeGetDouble(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public float getFloat(int i16, int i17) {
        return (float) getDouble(i16, i17);
    }

    public int getInt(int i16, int i17) {
        return (int) getLong(i16, i17);
    }

    public long getLong(int i16, int i17) {
        acquireReference();
        try {
            return nativeGetLong(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public String getName() {
        return this.mName;
    }

    public int getNumRows() {
        acquireReference();
        try {
            return nativeGetNumRows(this.mWindowPtr);
        } finally {
            releaseReference();
        }
    }

    public short getShort(int i16, int i17) {
        return (short) getLong(i16, i17);
    }

    public int getStartPosition() {
        return this.mStartPos;
    }

    public String getString(int i16, int i17) {
        acquireReference();
        try {
            return nativeGetString(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public int getType(int i16, int i17) {
        acquireReference();
        try {
            return nativeGetType(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    @Deprecated
    public boolean isBlob(int i16, int i17) {
        int type = getType(i16, i17);
        return type == 4 || type == 0;
    }

    @Deprecated
    public boolean isFloat(int i16, int i17) {
        return getType(i16, i17) == 2;
    }

    @Deprecated
    public boolean isLong(int i16, int i17) {
        return getType(i16, i17) == 1;
    }

    @Deprecated
    public boolean isNull(int i16, int i17) {
        return getType(i16, i17) == 0;
    }

    @Deprecated
    public boolean isString(int i16, int i17) {
        int type = getType(i16, i17);
        return type == 3 || type == 0;
    }

    @Override // com.tencent.wcdb.database.SQLiteClosable
    public void onAllReferencesReleased() {
        dispose();
    }

    public boolean putBlob(byte[] bArr, int i16, int i17) {
        acquireReference();
        try {
            return nativePutBlob(this.mWindowPtr, bArr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public boolean putDouble(double d16, int i16, int i17) {
        acquireReference();
        try {
            return nativePutDouble(this.mWindowPtr, d16, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public boolean putLong(long j16, int i16, int i17) {
        acquireReference();
        try {
            return nativePutLong(this.mWindowPtr, j16, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public boolean putNull(int i16, int i17) {
        acquireReference();
        try {
            return nativePutNull(this.mWindowPtr, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public boolean putString(String str, int i16, int i17) {
        acquireReference();
        try {
            return nativePutString(this.mWindowPtr, str, i16 - this.mStartPos, i17);
        } finally {
            releaseReference();
        }
    }

    public boolean setNumColumns(int i16) {
        acquireReference();
        try {
            return nativeSetNumColumns(this.mWindowPtr, i16);
        } finally {
            releaseReference();
        }
    }

    public void setStartPosition(int i16) {
        this.mStartPos = i16;
    }

    public String toString() {
        return getName() + " {" + Long.toHexString(this.mWindowPtr) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        throw new UnsupportedOperationException();
    }

    public CursorWindow(String str) {
        this.mStartPos = 0;
        str = (str == null || str.length() == 0) ? "<unnamed>" : str;
        this.mName = str;
        long jNativeCreate = nativeCreate(str, sCursorWindowSize);
        this.mWindowPtr = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        throw new CursorWindowAllocationException("Cursor window allocation of " + (sCursorWindowSize / 1024) + " kb failed. ");
    }

    @Deprecated
    public CursorWindow(boolean z16) {
        this((String) null);
    }

    private CursorWindow(Parcel parcel) {
        throw new UnsupportedOperationException();
    }
}
