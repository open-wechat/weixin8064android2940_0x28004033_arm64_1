package tg;

import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes7.dex */
public final class d extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f364295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f364296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i16, String str) {
        super(i16);
        this.f364295d = i16;
        this.f364296e = str;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        if (super.size() >= this.f364295d) {
            super.remove(0);
            d();
        }
        super.add(i16, obj);
    }

    public final void d() {
        String str = "listOverHeat-" + this.f364296e;
        ((t0) t0.f344539d).A(str);
        ((t0) t0.f344539d).k(new c(this.f364296e, this), 60000L, str);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        if (super.size() >= this.f364295d) {
            super.remove(0);
            d();
        }
        return super.add(obj);
    }
}
