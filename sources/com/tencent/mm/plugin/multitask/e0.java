package com.tencent.mm.plugin.multitask;

import java.util.List;

/* loaded from: classes8.dex */
public final class e0 implements c93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f141620a;

    public e0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f141620a = rVar;
    }

    @Override // c93.b
    public final void a(List list) {
        this.f141620a.a(new MultiTaskListParcel(list));
    }
}
