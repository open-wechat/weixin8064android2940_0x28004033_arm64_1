package qk5;

import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class f extends d {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f337792d;

    /* renamed from: e, reason: collision with root package name */
    public int f337793e;

    public f() {
        super(null);
        this.f337792d = new Object[20];
        this.f337793e = 0;
    }

    @Override // qk5.d
    public int d() {
        return this.f337793e;
    }

    @Override // qk5.d
    public void e(int i16, Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        Object[] objArr = this.f337792d;
        if (objArr.length <= i16) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i16);
            Object[] objArrCopyOf = Arrays.copyOf(this.f337792d, length);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
            this.f337792d = objArrCopyOf;
        }
        Object[] objArr2 = this.f337792d;
        if (objArr2[i16] == null) {
            this.f337793e++;
        }
        objArr2[i16] = value;
    }

    @Override // qk5.d
    public Object get(int i16) {
        return ph5.z.Q(this.f337792d, i16);
    }

    @Override // qk5.d, java.lang.Iterable
    public Iterator iterator() {
        return new e(this);
    }
}
