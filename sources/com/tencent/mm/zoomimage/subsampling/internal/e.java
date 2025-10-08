package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f201560a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f201561b;

    /* renamed from: c, reason: collision with root package name */
    public final int f201562c;

    public e(int i16) {
        this.f201560a = i16;
        int i17 = 0;
        this.f201561b = i16 == 2 || i16 == 7 || i16 == 4 || i16 == 5;
        switch (i16) {
            case 3:
            case 4:
                i17 = 180;
                break;
            case 5:
            case 8:
                i17 = 270;
                break;
            case 6:
            case 7:
                i17 = 90;
                break;
        }
        this.f201562c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.f201560a == ((e) obj).f201560a;
    }

    public int hashCode() {
        return this.f201560a;
    }

    public String toString() {
        String strValueOf;
        StringBuilder sb6 = new StringBuilder("ExifOrientationHelper(");
        int i16 = this.f201560a;
        switch (i16) {
            case 0:
                strValueOf = "UNDEFINED";
                break;
            case 1:
                strValueOf = "NORMAL";
                break;
            case 2:
                strValueOf = "FLIP_HORIZONTAL";
                break;
            case 3:
                strValueOf = "ROTATE_180";
                break;
            case 4:
                strValueOf = "FLIP_VERTICAL";
                break;
            case 5:
                strValueOf = "TRANSPOSE";
                break;
            case 6:
                strValueOf = "ROTATE_90";
                break;
            case 7:
                strValueOf = "TRANSVERSE";
                break;
            case 8:
                strValueOf = "ROTATE_270";
                break;
            default:
                strValueOf = String.valueOf(i16);
                break;
        }
        sb6.append(strValueOf);
        sb6.append(')');
        return sb6.toString();
    }
}
