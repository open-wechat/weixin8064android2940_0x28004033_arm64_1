package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes13.dex */
public class j9 implements v9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t9 f180068a;

    public j9(t9 t9Var) {
        this.f180068a = t9Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v9
    public void a(boolean z16) {
        t9 t9Var = this.f180068a;
        if (z16) {
            t9Var.m(10, t9Var.f180249r.b());
        } else {
            t9Var.m(8, t9Var.f180249r.b());
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v9
    public void b(boolean z16) {
        t9 t9Var = this.f180068a;
        if (z16) {
            t9Var.m(9, t9Var.f180249r.b());
        } else {
            t9Var.m(7, t9Var.f180249r.b());
        }
    }
}
