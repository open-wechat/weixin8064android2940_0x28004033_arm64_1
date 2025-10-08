package com.tencent.mm.plugin.finder.storage;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class qc0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f120284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f120285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(LinkedList linkedList, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f120284d = linkedList;
        this.f120285e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "[checkOldSessionInfo] status, total:" + this.f120284d.size() + ", failed:" + this.f120285e.f292775d;
    }
}
