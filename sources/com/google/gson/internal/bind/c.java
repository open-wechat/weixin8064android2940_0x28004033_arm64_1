package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.r;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class c extends d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Field f26391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f26392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f26393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f26394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ya.a f26395h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f26396i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory, String str, boolean z16, boolean z17, Field field, boolean z18, r rVar, i iVar, ya.a aVar, boolean z19) {
        super(str, z16, z17);
        this.f26391d = field;
        this.f26392e = z18;
        this.f26393f = rVar;
        this.f26394g = iVar;
        this.f26395h = aVar;
        this.f26396i = z19;
    }
}
