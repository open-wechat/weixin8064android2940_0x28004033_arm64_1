package com.google.gson;

/* loaded from: classes11.dex */
class Gson$FutureTypeAdapter<T> extends r {

    /* renamed from: a, reason: collision with root package name */
    public r f26303a;

    @Override // com.google.gson.r
    public Object b(za.b bVar) {
        r rVar = this.f26303a;
        if (rVar != null) {
            return rVar.b(bVar);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        r rVar = this.f26303a;
        if (rVar == null) {
            throw new IllegalStateException();
        }
        rVar.c(dVar, obj);
    }
}
