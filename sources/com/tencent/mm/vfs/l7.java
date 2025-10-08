package com.tencent.mm.vfs;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public class l7 implements nl.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f199755a;

    public l7(AtomicBoolean atomicBoolean) {
        this.f199755a = atomicBoolean;
    }

    @Override // nl.b0
    public String a() {
        return "VFS";
    }

    @Override // nl.b0
    public boolean b() {
        return this.f199755a.get();
    }
}
