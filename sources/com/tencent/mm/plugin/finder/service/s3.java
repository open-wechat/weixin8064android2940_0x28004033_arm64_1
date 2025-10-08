package com.tencent.mm.plugin.finder.service;

import pp2.r9;

/* loaded from: classes2.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f118757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118758e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(r9 r9Var, String str) {
        super(4);
        this.f118757d = r9Var;
        this.f118758e = str;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f118757d.a(this.f118758e, ((Boolean) obj).booleanValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), (String) obj4);
        return oh5.f0.f319900a;
    }
}
