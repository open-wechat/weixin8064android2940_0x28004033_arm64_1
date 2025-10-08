package e65;

import android.util.Pair;

/* loaded from: classes8.dex */
public class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pair f219421a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f219422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RuntimeException f219423c;

    public k(q qVar, Pair pair, Object obj, RuntimeException runtimeException) {
        this.f219421a = pair;
        this.f219422b = obj;
        this.f219423c = runtimeException;
    }

    @Override // a65.a
    public Object call(Object obj) {
        try {
            ((f) this.f219421a.first).a(this.f219422b);
            return null;
        } catch (ClassCastException e16) {
            RuntimeException runtimeException = this.f219423c;
            if (runtimeException.getCause() != null) {
                throw runtimeException;
            }
            runtimeException.initCause(e16);
            throw runtimeException;
        }
    }
}
