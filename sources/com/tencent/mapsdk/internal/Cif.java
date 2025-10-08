package com.tencent.mapsdk.internal;

import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.tencent.mapsdk.internal.if, reason: invalid class name */
/* loaded from: classes15.dex */
public final class Cif extends id {

    /* renamed from: g, reason: collision with root package name */
    private ArrayList<id> f31327g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Cif(id... idVarArr) {
        super(0L);
        long jMax = 0;
        this.f31327g = new ArrayList<>();
        for (int i16 = 0; i16 < idVarArr.length; i16++) {
            this.f31327g.add(idVarArr[i16]);
            jMax = Math.max(jMax, idVarArr[i16].a());
        }
        this.f31320e = jMax;
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void a(GL10 gl10, long j16) {
        ArrayList<id> arrayList = this.f31327g;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<id> it = this.f31327g.iterator();
        while (it.hasNext()) {
            id next = it.next();
            if (!next.c()) {
                next.a(gl10);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void b() {
        super.b();
        Iterator<id> it = this.f31327g.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void d() {
        super.d();
        Iterator<id> it = this.f31327g.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }
}
