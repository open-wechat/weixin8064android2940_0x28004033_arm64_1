package com.tencent.mm.plugin.finder.feed;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class jh implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final jh f101242d = new jh();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        d52.b bVar = (d52.b) obj;
        d52.b bVar2 = (d52.b) obj2;
        int iD = bVar.f208196d.d();
        int iD2 = bVar2.f208196d.d();
        d52.c cVar = bVar.f208196d;
        d52.c cVar2 = bVar2.f208196d;
        return iD == iD2 ? kotlin.jvm.internal.o.j(cVar2.i(), cVar.i()) : kotlin.jvm.internal.o.i(cVar2.d(), cVar.d());
    }
}
