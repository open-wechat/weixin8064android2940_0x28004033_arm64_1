package t1;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes12.dex */
public final class t0 implements Map.Entry, ei5.e {

    /* renamed from: d, reason: collision with root package name */
    public final Object f360198d;

    /* renamed from: e, reason: collision with root package name */
    public Object f360199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f360200f;

    public t0(u0 u0Var) {
        this.f360200f = u0Var;
        Map.Entry entry = u0Var.f360206g;
        kotlin.jvm.internal.o.d(entry);
        this.f360198d = entry.getKey();
        Map.Entry entry2 = u0Var.f360206g;
        kotlin.jvm.internal.o.d(entry2);
        this.f360199e = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f360198d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f360199e;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        u0 u0Var = this.f360200f;
        if (u0Var.f360203d.b().f360153d != u0Var.f360205f) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f360199e;
        u0Var.f360203d.put(this.f360198d, obj);
        this.f360199e = obj;
        return obj2;
    }
}
