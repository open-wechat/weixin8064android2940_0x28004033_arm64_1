package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f189398d;

    /* renamed from: e, reason: collision with root package name */
    public Object f189399e;

    /* renamed from: f, reason: collision with root package name */
    public Object f189400f;

    /* renamed from: g, reason: collision with root package name */
    public Object f189401g;

    /* renamed from: h, reason: collision with root package name */
    public Object f189402h;

    /* renamed from: i, reason: collision with root package name */
    public Object f189403i;

    /* renamed from: m, reason: collision with root package name */
    public int f189404m;

    /* renamed from: n, reason: collision with root package name */
    public int f189405n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w9 f189406o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f189407p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189408q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ga f189409r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ d74.d f189410s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(w9 w9Var, int i16, com.tencent.mm.storage.i8 i8Var, ga gaVar, d74.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f189406o = w9Var;
        this.f189407p = i16;
        this.f189408q = i8Var;
        this.f189409r = gaVar;
        this.f189410s = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u9(this.f189406o, this.f189407p, this.f189408q, this.f189409r, this.f189410s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0183  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.u9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
