package com.google.gson;

import java.io.IOException;

/* loaded from: classes11.dex */
class TypeAdapter$1 extends r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f26304a;

    public TypeAdapter$1(r rVar) {
        this.f26304a = rVar;
    }

    @Override // com.google.gson.r
    public Object b(za.b bVar) throws IOException {
        if (bVar.I() != za.c.NULL) {
            return this.f26304a.b(bVar);
        }
        bVar.C();
        return null;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) throws IOException {
        if (obj == null) {
            dVar.q();
        } else {
            this.f26304a.c(dVar, obj);
        }
    }
}
