package com.tencent.mm.chatroom.ui;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class za implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f61656d;

    public za(ab abVar) {
        this.f61656d = abVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        com.tencent.mm.storage.d3 d3Var = ((ra) obj).f61503a;
        ab abVar = this.f61656d;
        return yy0.k.a(abVar.a(d3Var)).compareToIgnoreCase(yy0.k.a(abVar.a(((ra) obj2).f61503a)));
    }
}
