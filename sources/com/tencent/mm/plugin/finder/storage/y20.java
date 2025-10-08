package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes.dex */
public final class y20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Exception f120685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(Exception exc) {
        super(0);
        this.f120685d = exc;
    }

    @Override // di5.a
    public Object invoke() {
        return "[checkOldConv] crash, errMsg" + this.f120685d.getMessage();
    }
}
