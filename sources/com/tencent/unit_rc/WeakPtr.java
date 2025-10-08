package com.tencent.unit_rc;

import androidx.exifinterface.media.ExifInterface;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\r\u0010\u0011\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\tR\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/unit_rc/WeakPtr;", ExifInterface.GPS_DIRECTION_TRUE, "", "obj", "(Ljava/lang/Object;)V", "strongPtr", "Ljava/lang/Object;", "value", "getValue", "()Ljava/lang/Object;", "weakPtr", "Ljava/lang/ref/WeakReference;", "equals", "", "other", "hashCode", "", "lock", "unit_rc_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes9.dex */
public final class WeakPtr<T> {
    private T strongPtr;
    private WeakReference<T> weakPtr;

    /* JADX WARN: Illegal instructions before constructor call */
    public WeakPtr() {
        i iVar = null;
        this(iVar, 1, iVar);
    }

    private final T getValue() {
        T t16 = this.strongPtr;
        if (t16 != null) {
            return t16;
        }
        WeakReference<T> weakReference = this.weakPtr;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!o.b(WeakPtr.class, other != null ? other.getClass() : null)) {
            return false;
        }
        o.e(other, "null cannot be cast to non-null type com.tencent.unit_rc.WeakPtr<*>");
        return o.b(getValue(), ((WeakPtr) other).getValue());
    }

    public int hashCode() {
        T value = getValue();
        if (value != null) {
            return value.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T lock() {
        T value = getValue();
        if (!(value instanceof BaseObject)) {
            return value;
        }
        BaseObject baseObject = (BaseObject) value;
        return baseObject.isProxy() ? (T) baseObject.strongBaseRC() : value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WeakPtr(T t16) {
        if (t16 != 0) {
            if (t16 instanceof BaseObject) {
                BaseObject baseObject = (BaseObject) t16;
                if (baseObject.isProxy()) {
                    this.strongPtr = (T) baseObject.weakBaseRC();
                    return;
                }
            }
            this.weakPtr = new WeakReference<>(t16);
        }
    }

    public /* synthetic */ WeakPtr(Object obj, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : obj);
    }
}
