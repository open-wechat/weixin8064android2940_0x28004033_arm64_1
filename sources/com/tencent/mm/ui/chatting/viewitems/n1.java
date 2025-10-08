package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class n1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f191843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f191845f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f191846g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f191847h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f191848i;

    public n1(h3 h3Var, String str, int i16, boolean z16, String str2, String str3) {
        this.f191843d = h3Var;
        this.f191844e = str;
        this.f191845f = i16;
        this.f191846g = z16;
        this.f191847h = str2;
        this.f191848i = str3;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        if (this.f191843d.f191347a) {
            return;
        }
        km.k0.c(this.f191844e, 1, this.f191845f, this.f191846g ? 1 : 2, 1, this.f191847h, this.f191848i);
    }
}
