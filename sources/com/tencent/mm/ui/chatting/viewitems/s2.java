package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class s2 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f192360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192362c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192364e;

    public s2(h2 h2Var, com.tencent.mm.pluginsdk.model.app.m mVar, nx4.c cVar, rn0.q qVar, String str, com.tencent.mm.storage.i8 i8Var) {
        this.f192360a = mVar;
        this.f192361b = cVar;
        this.f192362c = qVar;
        this.f192363d = str;
        this.f192364e = i8Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f192360a;
        if (mVar != null) {
            nx4.c cVar = this.f192361b;
            com.tencent.mm.storage.i8 i8Var = this.f192364e;
            if (z16) {
                com.tencent.mm.ui.chatting.l5.c(this.f192361b, this.f192362c, this.f192363d, mVar, i8Var.P0(), 3, cVar.v());
            } else {
                com.tencent.mm.ui.chatting.l5.c(this.f192361b, this.f192362c, this.f192363d, mVar, i8Var.P0(), 7, cVar.v());
            }
        }
    }
}
