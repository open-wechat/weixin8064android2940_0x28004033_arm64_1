package com.tencent.mm.plugin.appbrand.page;

import android.util.LongSparseArray;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public class n extends ue.g {

    /* renamed from: e */
    public ae f81793e;

    /* renamed from: f */
    public final /* synthetic */ ListIterator f81794f;

    /* renamed from: g */
    public final /* synthetic */ m f81795g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, ListIterator listIterator, ListIterator listIterator2) {
        super(listIterator);
        this.f81795g = mVar;
        this.f81794f = listIterator2;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        ae aeVar = (ae) this.f81794f.next();
        this.f81793e = aeVar;
        return aeVar;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        ce ceVar;
        AppBrandRuntime appBrandRuntime;
        this.f81794f.remove();
        ae aeVar = this.f81793e;
        if (aeVar == null || (ceVar = this.f81795g.f81753d) == null || (appBrandRuntime = (AppBrandRuntime) ((p5) ceVar).C.get()) == null || appBrandRuntime.d0() == null) {
            return;
        }
        ia iaVar = appBrandRuntime.d0().f81564x;
        LongSparseArray longSparseArray = iaVar.f81664c;
        long j16 = aeVar.f81369d;
        longSparseArray.remove(j16);
        iaVar.f81662a.remove(j16);
        iaVar.f81663b.remove(j16);
    }
}
