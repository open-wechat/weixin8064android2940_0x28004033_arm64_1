package fk;

import com.eclipsesource.mmv8.MultiContextV8;
import com.eclipsesource.mmv8.V8Context;

/* loaded from: classes8.dex */
public class g implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f229984a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f229985b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f229986c;

    public g(a aVar, int i16, int i17) {
        this.f229986c = aVar;
        this.f229984a = i16;
        this.f229985b = i17;
    }

    @Override // fk.i1
    public V8Context a() {
        MultiContextV8 multiContextV8 = this.f229986c.f229916a;
        if (multiContextV8 != null) {
            return multiContextV8.createContextFromSnapshot(this.f229984a, this.f229985b);
        }
        throw new IllegalStateException("createContext mV8 not ready!");
    }
}
