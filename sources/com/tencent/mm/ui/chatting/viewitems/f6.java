package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f191010f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        super(0);
        this.f191008d = cVar;
        this.f191009e = i8Var;
        this.f191010f = str;
    }

    @Override // di5.a
    public Object invoke() {
        ah0.v.J(null, new e6(this.f191008d, this.f191009e, this.f191010f));
        return oh5.f0.f319900a;
    }
}
