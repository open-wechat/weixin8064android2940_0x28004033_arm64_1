package com.google.gson.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* loaded from: classes11.dex */
public class m implements d0 {

    /* renamed from: a */
    public final /* synthetic */ Type f26449a;

    public m(r rVar, Type type) {
        this.f26449a = type;
    }

    @Override // com.google.gson.internal.d0
    public Object a() {
        Type type = this.f26449a;
        if (!(type instanceof ParameterizedType)) {
            throw new com.google.gson.l("Invalid EnumSet type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new com.google.gson.l("Invalid EnumSet type: " + type.toString());
    }
}
