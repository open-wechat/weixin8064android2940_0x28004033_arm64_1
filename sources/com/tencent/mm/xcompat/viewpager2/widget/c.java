package com.tencent.mm.xcompat.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class c extends o {

    /* renamed from: a, reason: collision with root package name */
    public final List f201378a;

    public c(int i16) {
        this.f201378a = new ArrayList(i16);
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void a(int i16) {
        try {
            Iterator it = ((ArrayList) this.f201378a).iterator();
            while (it.hasNext()) {
                ((o) it.next()).a(i16);
            }
        } catch (ConcurrentModificationException e16) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e16);
        }
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void b(int i16, float f16, int i17) {
        try {
            Iterator it = ((ArrayList) this.f201378a).iterator();
            while (it.hasNext()) {
                ((o) it.next()).b(i16, f16, i17);
            }
        } catch (ConcurrentModificationException e16) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e16);
        }
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void c(int i16) {
        try {
            Iterator it = ((ArrayList) this.f201378a).iterator();
            while (it.hasNext()) {
                ((o) it.next()).c(i16);
            }
        } catch (ConcurrentModificationException e16) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e16);
        }
    }
}
