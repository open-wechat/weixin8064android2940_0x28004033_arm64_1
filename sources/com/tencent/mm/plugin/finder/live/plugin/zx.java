package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class zx implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fy f109337d;

    public zx(fy fyVar) {
        this.f109337d = fyVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "receive multiStreamUpdateMock " + linkedList, null);
        kotlin.jvm.internal.o.d(linkedList);
        fy.s1(this.f109337d, linkedList);
    }
}
