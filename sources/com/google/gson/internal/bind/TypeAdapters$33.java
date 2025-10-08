package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.s;

/* loaded from: classes11.dex */
class TypeAdapters$33 implements s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f26374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Class f26375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f26376f;

    public TypeAdapters$33(Class cls, Class cls2, r rVar) {
        this.f26374d = cls;
        this.f26375e = cls2;
        this.f26376f = rVar;
    }

    @Override // com.google.gson.s
    public r a(i iVar, ya.a aVar) {
        Class cls = aVar.f433343a;
        if (cls == this.f26374d || cls == this.f26375e) {
            return this.f26376f;
        }
        return null;
    }

    public String toString() {
        return "Factory[type=" + this.f26375e.getName() + "+" + this.f26374d.getName() + ",adapter=" + this.f26376f + "]";
    }
}
