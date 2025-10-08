package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q f34179d = new q();

    public q() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(ProcessUIStartedStateOwner.INSTANCE.active());
    }
}
