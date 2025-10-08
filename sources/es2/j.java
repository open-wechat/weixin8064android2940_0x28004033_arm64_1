package es2;

import com.tencent.mm.plugin.fts.ui.k3;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f223675d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f223675d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f223675d;
        this.f223675d = i16 + 1;
        if (i16 == 0) {
            return k3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
