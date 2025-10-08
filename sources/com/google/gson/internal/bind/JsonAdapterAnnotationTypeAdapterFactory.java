package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.r;
import com.google.gson.s;

/* loaded from: classes11.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements s {

    /* renamed from: d, reason: collision with root package name */
    public final r f26347d;

    public JsonAdapterAnnotationTypeAdapterFactory(r rVar) {
        this.f26347d = rVar;
    }

    @Override // com.google.gson.s
    public com.google.gson.r a(i iVar, ya.a aVar) {
        va.a aVar2 = (va.a) aVar.f433343a.getAnnotation(va.a.class);
        if (aVar2 == null) {
            return null;
        }
        return b(this.f26347d, iVar, aVar, aVar2);
    }

    public com.google.gson.r b(r rVar, i iVar, ya.a aVar, va.a aVar2) {
        com.google.gson.r rVarA;
        Object objA = rVar.a(new ya.a(aVar2.value())).a();
        if (objA instanceof com.google.gson.r) {
            rVarA = (com.google.gson.r) objA;
        } else {
            if (!(objA instanceof s)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            rVarA = ((s) objA).a(iVar, aVar);
        }
        return (rVarA == null || !aVar2.nullSafe()) ? rVarA : rVarA.a();
    }
}
