package o35;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f316363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f316364e;

    public a(b bVar, RecyclerView recyclerView) {
        this.f316363d = bVar;
        this.f316364e = recyclerView;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        b bVar = this.f316363d;
        bVar.getClass();
        c2 adapter = this.f316364e.getAdapter();
        if (adapter == null || kotlin.jvm.internal.o.b(bVar.f316376a, adapter)) {
            return;
        }
        bVar.a(adapter);
        bVar.f316376a = adapter;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h3) {
            return super.contains((h3) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h3) {
            return super.indexOf((h3) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h3) {
            return super.lastIndexOf((h3) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof h3) {
            return super.remove((h3) obj);
        }
        return false;
    }
}
