package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.s;

/* loaded from: classes11.dex */
public final class TreeTypeAdapter<T> extends r {

    /* renamed from: a, reason: collision with root package name */
    public r f26367a;

    public static final class SingleTypeFactory implements s {
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            Class cls = aVar.f433343a;
            throw null;
        }
    }

    @Override // com.google.gson.r
    public Object b(za.b bVar) {
        r rVar = this.f26367a;
        if (rVar != null) {
            return rVar.b(bVar);
        }
        throw null;
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        r rVar = this.f26367a;
        if (rVar == null) {
            throw null;
        }
        rVar.c(dVar, obj);
    }
}
