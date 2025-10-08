package th5;

import di5.p;
import java.io.Serializable;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m implements l, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final m f364638d = new m();

    @Override // th5.l
    public Object fold(Object obj, p operation) {
        o.g(operation, "operation");
        return obj;
    }

    @Override // th5.l
    public i get(j key) {
        o.g(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // th5.l
    public l minusKey(j key) {
        o.g(key, "key");
        return this;
    }

    @Override // th5.l
    public l plus(l context) {
        o.g(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
