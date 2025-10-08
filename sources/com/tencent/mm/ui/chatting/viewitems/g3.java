package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class g3 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f191066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rn0.q f191068c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191069d;

    public g3(t2 t2Var, com.tencent.mm.pluginsdk.model.app.m mVar, nx4.c cVar, rn0.q qVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191066a = mVar;
        this.f191067b = cVar;
        this.f191068c = qVar;
        this.f191069d = i8Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        if (this.f191066a != null) {
            nx4.c cVar = this.f191067b;
            com.tencent.mm.storage.i8 i8Var = this.f191069d;
            if (z16) {
                com.tencent.mm.ui.chatting.l5.c(this.f191067b, this.f191068c, nt0.w1.s(), this.f191066a, i8Var.P0(), 3, cVar.v());
            } else {
                com.tencent.mm.ui.chatting.l5.c(this.f191067b, this.f191068c, nt0.w1.s(), this.f191066a, i8Var.P0(), 7, cVar.v());
            }
        }
    }
}
