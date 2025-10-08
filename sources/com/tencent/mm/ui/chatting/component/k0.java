package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class k0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f187627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f187628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f187629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f187630d;

    public k0(l0 l0Var, String str, String str2, boolean z16) {
        this.f187630d = l0Var;
        this.f187627a = str;
        this.f187628b = str2;
        this.f187629c = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        this.f187630d.f186947d.w();
        if (z16) {
            b45.u5 u5Var = (b45.u5) p53.s1.a();
            String str2 = this.f187627a;
            String str3 = this.f187628b;
            u5Var.ga(str2, str3, this.f187629c, null);
            ((b45.u5) p53.s1.a()).ma(str, str3);
        }
    }
}
