package fk;

import com.eclipsesource.mmv8.MultiContextV8;
import com.eclipsesource.mmv8.V8Context;

/* loaded from: classes8.dex */
public class d implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f229958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f229959b;

    public d(a aVar, int i16) {
        this.f229959b = aVar;
        this.f229958a = i16;
    }

    @Override // fk.i1
    public V8Context a() {
        MultiContextV8 multiContextV8 = this.f229959b.f229916a;
        if (multiContextV8 != null) {
            return multiContextV8.createContext(this.f229958a);
        }
        throw new IllegalStateException("createContext mV8 not ready!");
    }
}
