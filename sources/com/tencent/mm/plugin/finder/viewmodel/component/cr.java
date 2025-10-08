package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class cr extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dr f126017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f126018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(dr drVar, long j16) {
        super(1);
        this.f126017d = drVar;
        this.f126018e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it, this.f126017d.D3(this.f126018e)));
    }
}
