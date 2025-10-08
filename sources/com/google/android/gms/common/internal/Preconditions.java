package com.google.android.gms.common.internal;

import android.content.ContentValues;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.util.ThreadUtils;
import oa.b;

/* loaded from: classes11.dex */
public final class Preconditions {
    private Preconditions() {
        throw new AssertionError("Uninstantiable");
    }

    public static void checkArgument(boolean z16) {
        if (!z16) {
            throw new IllegalArgumentException();
        }
    }

    public static int checkElementIndex(int i16, int i17) {
        return checkElementIndex(i16, i17, b.INDEX);
    }

    public static void checkHandlerThread(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static void checkMainThread(String str) {
        if (!ThreadUtils.isMainThread()) {
            throw new IllegalStateException(str);
        }
    }

    public static String checkNotEmpty(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    public static void checkNotMainThread() {
        checkNotMainThread("Must not be called on the main application thread");
    }

    public static <T> T checkNotNull(T t16) {
        if (t16 != null) {
            return t16;
        }
        throw new NullPointerException("null reference");
    }

    public static void checkNotNullIfPresent(String str, ContentValues contentValues) {
        if (contentValues.containsKey(str) && contentValues.get(str) == null) {
            throw new IllegalArgumentException(String.valueOf(str).concat(" cannot be set to null"));
        }
    }

    public static int checkNotZero(int i16) {
        if (i16 != 0) {
            return i16;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    public static int checkPositionIndex(int i16, int i17) {
        return checkPositionIndex(i16, i17, b.INDEX);
    }

    public static void checkPositionIndexes(int i16, int i17, int i18) {
        if (i16 < 0 || i17 < i16 || i17 > i18) {
            throw new IndexOutOfBoundsException((i16 < 0 || i16 > i18) ? zza(i16, i18, "start index") : (i17 < 0 || i17 > i18) ? zza(i17, i18, "end index") : format("end index (%s) must not be less than start index (%s)", Integer.valueOf(i17), Integer.valueOf(i16)));
        }
    }

    public static void checkState(boolean z16) {
        if (!z16) {
            throw new IllegalStateException();
        }
    }

    public static String checkTag(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Tag must not be empty or null");
        }
        if (str.length() <= 23) {
            return str;
        }
        throw new IllegalArgumentException("Tag must not be greater than 23 chars.");
    }

    private static String format(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb6 = new StringBuilder(str.length() + (objArr.length * 16));
        int i16 = 0;
        int i17 = 0;
        while (i16 < objArr.length && (iIndexOf = str.indexOf("%s", i17)) != -1) {
            sb6.append(str.substring(i17, iIndexOf));
            sb6.append(objArr[i16]);
            i17 = iIndexOf + 2;
            i16++;
        }
        sb6.append(str.substring(i17));
        if (i16 < objArr.length) {
            sb6.append(" [");
            sb6.append(objArr[i16]);
            for (int i18 = i16 + 1; i18 < objArr.length; i18++) {
                sb6.append(", ");
                sb6.append(objArr[i18]);
            }
            sb6.append("]");
        }
        return sb6.toString();
    }

    private static String zza(int i16, int i17, String str) {
        if (i16 < 0) {
            return format("%s (%s) must not be negative", str, Integer.valueOf(i16));
        }
        if (i17 >= 0) {
            return format("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i16), Integer.valueOf(i17));
        }
        StringBuilder sb6 = new StringBuilder(26);
        sb6.append("negative size: ");
        sb6.append(i17);
        throw new IllegalArgumentException(sb6.toString());
    }

    public static void checkArgument(boolean z16, Object obj) {
        if (!z16) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static int checkElementIndex(int i16, int i17, String str) {
        String str2;
        if (i16 >= 0 && i16 < i17) {
            return i16;
        }
        if (i16 < 0) {
            str2 = format("%s (%s) must not be negative", str, Integer.valueOf(i16));
        } else {
            if (i17 < 0) {
                StringBuilder sb6 = new StringBuilder(26);
                sb6.append("negative size: ");
                sb6.append(i17);
                throw new IllegalArgumentException(sb6.toString());
            }
            str2 = format("%s (%s) must be less than size (%s)", str, Integer.valueOf(i16), Integer.valueOf(i17));
        }
        throw new IndexOutOfBoundsException(str2);
    }

    public static String checkNotEmpty(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    public static void checkNotMainThread(String str) {
        if (ThreadUtils.isMainThread()) {
            throw new IllegalStateException(str);
        }
    }

    public static <T> T checkNotNull(T t16, Object obj) {
        if (t16 != null) {
            return t16;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static int checkNotZero(int i16, Object obj) {
        if (i16 != 0) {
            return i16;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static int checkPositionIndex(int i16, int i17, String str) {
        if (i16 < 0 || i16 > i17) {
            throw new IndexOutOfBoundsException(zza(i16, i17, str));
        }
        return i16;
    }

    public static void checkState(boolean z16, Object obj) {
        if (!z16) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z16, String str, Object... objArr) {
        if (!z16) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static long checkNotZero(long j16) {
        if (j16 != 0) {
            return j16;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    public static void checkState(boolean z16, String str, Object... objArr) {
        if (!z16) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static long checkNotZero(long j16, Object obj) {
        if (j16 != 0) {
            return j16;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }
}
