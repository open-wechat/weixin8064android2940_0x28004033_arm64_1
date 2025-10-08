package com.tencent.mapsdk.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class be {

    /* renamed from: d */
    private final bd f30319d;

    /* renamed from: a */
    final CopyOnWriteArrayList<ez> f30316a = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    private final CopyOnWriteArrayList<ez> f30318c = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    final CopyOnWriteArrayList<ez> f30317b = new CopyOnWriteArrayList<>();

    public be(bd bdVar) {
        this.f30319d = bdVar;
    }

    private void a(ez ezVar) {
        synchronized (this.f30316a) {
            if (this.f30316a.contains(ezVar)) {
                return;
            }
            this.f30316a.add(ezVar);
        }
    }

    private void b(ez ezVar) {
        if (ezVar == null) {
            return;
        }
        synchronized (this.f30316a) {
            this.f30316a.remove(ezVar);
            this.f30317b.add(ezVar);
        }
    }

    private void a() {
        int iA;
        synchronized (this.f30316a) {
            ArrayList arrayList = new ArrayList();
            int size = this.f30317b.size();
            for (int i16 = 0; i16 < size; i16++) {
                ez ezVar = this.f30317b.get(i16);
                if ((ezVar instanceof qx) && (iA = ((qx) ezVar).a()) >= 0) {
                    arrayList.add(Integer.valueOf(iA));
                }
            }
            int size2 = arrayList.size();
            int[] iArr = new int[size2];
            for (int i17 = 0; i17 < size2; i17++) {
                iArr[i17] = ((Integer) arrayList.get(i17)).intValue();
            }
            this.f30319d.i().a(iArr, size2);
            this.f30317b.clear();
        }
    }

    public final boolean a(float f16, float f17) {
        synchronized (this.f30316a) {
            for (int size = this.f30316a.size() - 1; size >= 0; size--) {
                ez ezVar = this.f30316a.get(size);
                if (ezVar != null && ezVar.onTap(f16, f17)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Deprecated
    public final boolean a(GL10 gl10) {
        int iA;
        synchronized (this.f30316a) {
            ArrayList arrayList = new ArrayList();
            int size = this.f30317b.size();
            for (int i16 = 0; i16 < size; i16++) {
                ez ezVar = this.f30317b.get(i16);
                if ((ezVar instanceof qx) && (iA = ((qx) ezVar).a()) >= 0) {
                    arrayList.add(Integer.valueOf(iA));
                }
            }
            int size2 = arrayList.size();
            int[] iArr = new int[size2];
            for (int i17 = 0; i17 < size2; i17++) {
                iArr[i17] = ((Integer) arrayList.get(i17)).intValue();
            }
            this.f30319d.i().a(iArr, size2);
            this.f30317b.clear();
        }
        this.f30318c.clear();
        synchronized (this.f30316a) {
            this.f30318c.addAll(this.f30316a);
        }
        Iterator<ez> it = this.f30318c.iterator();
        while (it.hasNext()) {
            it.next().a(gl10);
        }
        return true;
    }
}
