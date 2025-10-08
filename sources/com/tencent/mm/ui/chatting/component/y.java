package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public final int f188352a;

    /* renamed from: b, reason: collision with root package name */
    public final String f188353b;

    /* renamed from: c, reason: collision with root package name */
    public u f188354c;

    /* renamed from: d, reason: collision with root package name */
    public t f188355d;

    public y(int i16, String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f188352a = i16;
        this.f188353b = talker;
    }

    public abstract rn0.q a();

    public final com.tencent.mm.storage.i8 b() {
        u uVar = this.f188354c;
        if (uVar != null) {
            return uVar.f188163a;
        }
        com.tencent.mm.storage.i8 i8VarC = c();
        this.f188354c = new u(i8VarC);
        return i8VarC;
    }

    public abstract com.tencent.mm.storage.i8 c();
}
