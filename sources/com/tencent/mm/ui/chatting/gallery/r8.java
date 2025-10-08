package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class r8 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ga f189304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w9 f189305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189306c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189307d;

    public r8(ga gaVar, w9 w9Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189304a = gaVar;
        this.f189305b = w9Var;
        this.f189306c = i8Var;
        this.f189307d = i16;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.i0
    public void a(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ga gaVar = this.f189304a;
            gaVar.d();
            gaVar.f188967q.setVisibility(8);
            this.f189305b.M(this.f189306c, this.f189307d);
        }
    }
}
