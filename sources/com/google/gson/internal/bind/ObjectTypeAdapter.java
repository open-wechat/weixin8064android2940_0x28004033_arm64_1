package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.c0;
import com.google.gson.r;
import com.google.gson.s;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class ObjectTypeAdapter extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final s f26354b = new s() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            if (aVar.f433343a == Object.class) {
                return new ObjectTypeAdapter(iVar);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final i f26355a;

    public ObjectTypeAdapter(i iVar) {
        this.f26355a = iVar;
    }

    @Override // com.google.gson.r
    public Object b(za.b bVar) throws IOException {
        int iOrdinal = bVar.I().ordinal();
        if (iOrdinal == 0) {
            ArrayList arrayList = new ArrayList();
            bVar.a();
            while (bVar.n()) {
                arrayList.add(b(bVar));
            }
            bVar.i();
            return arrayList;
        }
        if (iOrdinal == 2) {
            c0 c0Var = new c0();
            bVar.b();
            while (bVar.n()) {
                c0Var.put(bVar.A(), b(bVar));
            }
            bVar.j();
            return c0Var;
        }
        if (iOrdinal == 5) {
            return bVar.E();
        }
        if (iOrdinal == 6) {
            return Double.valueOf(bVar.v());
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(bVar.u());
        }
        if (iOrdinal != 8) {
            throw new IllegalStateException();
        }
        bVar.C();
        return null;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) throws IOException {
        if (obj == null) {
            dVar.q();
            return;
        }
        Class<?> cls = obj.getClass();
        i iVar = this.f26355a;
        iVar.getClass();
        r rVarD = iVar.d(new ya.a(cls));
        if (!(rVarD instanceof ObjectTypeAdapter)) {
            rVarD.c(dVar, obj);
        } else {
            dVar.c();
            dVar.j();
        }
    }
}
