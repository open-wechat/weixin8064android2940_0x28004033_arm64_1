package ph5;

import java.util.RandomAccess;

/* loaded from: classes10.dex */
public final class t extends h implements RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f327444e;

    public t(int[] iArr) {
        this.f327444e = iArr;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return z.D(this.f327444e, ((Number) obj).intValue());
    }

    @Override // ph5.b
    public int d() {
        return this.f327444e.length;
    }

    @Override // java.util.List
    public Object get(int i16) {
        return Integer.valueOf(this.f327444e[i16]);
    }

    @Override // ph5.h, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        return z.R(this.f327444e, ((Number) obj).intValue());
    }

    @Override // ph5.b, java.util.Collection
    public boolean isEmpty() {
        return this.f327444e.length == 0;
    }

    @Override // ph5.h, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f327444e;
        kotlin.jvm.internal.o.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i16 = length - 1;
            if (iIntValue == iArr[length]) {
                return length;
            }
            if (i16 < 0) {
                return -1;
            }
            length = i16;
        }
    }
}
