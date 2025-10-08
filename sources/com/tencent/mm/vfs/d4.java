package com.tencent.mm.vfs;

import com.tencent.stubs.logger.Log;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class d4 implements Iterator {

    /* renamed from: d */
    public final Iterator f199582d;

    /* renamed from: e */
    public final /* synthetic */ e4 f199583e;

    public d4(e4 e4Var) {
        this.f199583e = e4Var;
        this.f199582d = new j65.m(e4Var.f199592d.iterator(), e4Var, e4Var, false);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        try {
            return ((j65.m) this.f199582d).hasNext();
        } catch (RuntimeException e16) {
            Log.w("VFS.NativeFileSystem", e16, "Cannot iterate through directory: " + this.f199583e.f199593e.toString());
            return false;
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        return ((j65.m) this.f199582d).next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
