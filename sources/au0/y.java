package au0;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16) {
        super(i16);
        this.f9265d = i16;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        if (super.size() >= this.f9265d) {
            super.remove(0);
        }
        super.add(i16, obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        if (super.size() >= this.f9265d) {
            super.remove(0);
        }
        return super.add(obj);
    }
}
