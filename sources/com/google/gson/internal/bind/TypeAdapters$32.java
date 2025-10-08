package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.s;

/* loaded from: classes11.dex */
class TypeAdapters$32 implements s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f26372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f26373e;

    public TypeAdapters$32(Class cls, r rVar) {
        this.f26372d = cls;
        this.f26373e = rVar;
    }

    @Override // com.google.gson.s
    public r a(i iVar, ya.a aVar) {
        if (aVar.f433343a == this.f26372d) {
            return this.f26373e;
        }
        return null;
    }

    public String toString() {
        return "Factory[type=" + this.f26372d.getName() + ",adapter=" + this.f26373e + "]";
    }
}
