package ph5;

import java.util.RandomAccess;

/* loaded from: classes12.dex */
public final class u extends h implements RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float[] f327445e;

    public u(float[] fArr) {
        this.f327445e = fArr;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        float fFloatValue = ((Number) obj).floatValue();
        for (float f16 : this.f327445e) {
            if (Float.floatToIntBits(f16) == Float.floatToIntBits(fFloatValue)) {
                return true;
            }
        }
        return false;
    }

    @Override // ph5.b
    public int d() {
        return this.f327445e.length;
    }

    @Override // java.util.List
    public Object get(int i16) {
        return Float.valueOf(this.f327445e[i16]);
    }

    @Override // ph5.h, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Number) obj).floatValue();
        float[] fArr = this.f327445e;
        int length = fArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (Float.floatToIntBits(fArr[i16]) == Float.floatToIntBits(fFloatValue)) {
                return i16;
            }
        }
        return -1;
    }

    @Override // ph5.b, java.util.Collection
    public boolean isEmpty() {
        return this.f327445e.length == 0;
    }

    @Override // ph5.h, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Number) obj).floatValue();
        float[] fArr = this.f327445e;
        int length = fArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i16 = length - 1;
            if (Float.floatToIntBits(fArr[length]) == Float.floatToIntBits(fFloatValue)) {
                return length;
            }
            if (i16 < 0) {
                return -1;
            }
            length = i16;
        }
    }
}
