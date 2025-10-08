package com.tencent.mm.chatroom.ui;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class lb implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mb f61370d;

    public lb(mb mbVar) {
        this.f61370d = mbVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        com.tencent.mm.storage.d3 d3Var = ((nb) obj).f61421a;
        this.f61370d.getClass();
        return yy0.k.a(d3Var.k2()).compareToIgnoreCase(yy0.k.a(((nb) obj2).f61421a.k2()));
    }
}
