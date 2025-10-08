package com.google.android.gms.common.images;

/* loaded from: classes.dex */
public final class Size {
    private final int zzps;
    private final int zzpt;

    public Size(int i16, int i17) {
        this.zzps = i16;
        this.zzpt = i17;
    }

    public static Size parseSize(String str) {
        if (str == null) {
            throw new IllegalArgumentException("string must not be null");
        }
        int iIndexOf = str.indexOf(42);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(120);
        }
        if (iIndexOf < 0) {
            throw zzi(str);
        }
        try {
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException unused) {
            throw zzi(str);
        }
    }

    private static NumberFormatException zzi(String str) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 16);
        sb6.append("Invalid Size: \"");
        sb6.append(str);
        sb6.append("\"");
        throw new NumberFormatException(sb6.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.zzps == size.zzps && this.zzpt == size.zzpt) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.zzpt;
    }

    public final int getWidth() {
        return this.zzps;
    }

    public final int hashCode() {
        int i16 = this.zzpt;
        int i17 = this.zzps;
        return i16 ^ ((i17 >>> 16) | (i17 << 16));
    }

    public final String toString() {
        int i16 = this.zzps;
        int i17 = this.zzpt;
        StringBuilder sb6 = new StringBuilder(23);
        sb6.append(i16);
        sb6.append("x");
        sb6.append(i17);
        return sb6.toString();
    }
}
