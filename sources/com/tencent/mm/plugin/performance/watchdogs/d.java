package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes10.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f144231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.f144231d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(Math.random() < 1.0d / ((double) this.f144231d.f144249b));
    }
}
