package com.tencent.mapsdk.internal;

import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes15.dex */
public final class ii extends id {

    /* renamed from: g, reason: collision with root package name */
    private ArrayList<id> f31334g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ii(id... idVarArr) {
        super(0L);
        long jA = 0;
        this.f31334g = new ArrayList<>();
        for (int i16 = 0; i16 < idVarArr.length; i16++) {
            this.f31334g.add(idVarArr[i16]);
            jA += idVarArr[i16].a();
        }
        this.f31320e = jA;
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void a(GL10 gl10) {
        a(gl10, 0L);
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void b() {
        super.b();
        Iterator<id> it = this.f31334g.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // com.tencent.mapsdk.internal.id
    public final boolean c() {
        Iterator<id> it = this.f31334g.iterator();
        while (it.hasNext()) {
            if (!it.next().c()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void d() {
        super.d();
        Iterator<id> it = this.f31334g.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void a(GL10 gl10, long j16) {
        ArrayList<id> arrayList = this.f31334g;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<id> it = this.f31334g.iterator();
        while (it.hasNext()) {
            id next = it.next();
            if (!next.c()) {
                next.a(gl10);
                return;
            }
        }
    }
}
