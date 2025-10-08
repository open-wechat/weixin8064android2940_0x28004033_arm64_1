package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class z9 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f27421d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f27422e;

    /* renamed from: f, reason: collision with root package name */
    public Iterator f27423f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ba f27424g;

    public z9(ba baVar, u9 u9Var) {
        this.f27424g = baVar;
    }

    public final Iterator a() {
        if (this.f27423f == null) {
            this.f27423f = this.f27424g.f26548f.entrySet().iterator();
        }
        return this.f27423f;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i16 = this.f27421d + 1;
        ba baVar = this.f27424g;
        if (i16 >= baVar.f26547e.size()) {
            return !baVar.f26548f.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        this.f27422e = true;
        int i16 = this.f27421d + 1;
        this.f27421d = i16;
        ba baVar = this.f27424g;
        return i16 < baVar.f26547e.size() ? (Map.Entry) baVar.f26547e.get(this.f27421d) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f27422e) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f27422e = false;
        int i16 = ba.f26545m;
        ba baVar = this.f27424g;
        baVar.b();
        if (this.f27421d >= baVar.f26547e.size()) {
            a().remove();
            return;
        }
        int i17 = this.f27421d;
        this.f27421d = i17 - 1;
        baVar.i(i17);
    }
}
