package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f95789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95790e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(di5.l lVar, ArrayList arrayList) {
        super(0);
        this.f95789d = lVar;
        this.f95790e = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f95789d;
        ArrayList arrayList = this.f95790e;
        lVar.invoke(arrayList);
        w9.f95852c.addAll(arrayList);
        w9.f95853d = true;
        return oh5.f0.f319900a;
    }
}
