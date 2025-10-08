package com.tencent.mm.plugin.finder.feed;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm f100722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f100723e;

    public dm(fm fmVar, ArrayList arrayList) {
        this.f100722d = fmVar;
        this.f100723e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fm fmVar = this.f100722d;
        boolean z16 = fmVar.f100892m;
        ArrayList arrayList = fmVar.f100890h;
        int size = z16 ? arrayList.size() : fmVar.f100891i.size() + 1;
        ArrayList arrayList2 = this.f100723e;
        int size2 = arrayList2.size();
        if (fmVar.f100895p) {
            fmVar.f100895p = false;
            size = -1;
            size2 = -1;
        }
        arrayList.addAll(arrayList2);
        pm pmVar = fmVar.f100888f;
        if (pmVar != null) {
            pmVar.e(z16, size, size2);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
