package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class d9 implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ String f187255a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.storage.d3 f187256b;

    /* renamed from: c */
    public final /* synthetic */ n8 f187257c;

    public d9(n8 n8Var, String str, com.tencent.mm.storage.d3 d3Var) {
        this.f187257c = n8Var;
        this.f187255a = str;
        this.f187256b = d3Var;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (z16 && com.tencent.mm.sdk.platformtools.x8.D0(this.f187257c.f186947d.v(), str)) {
            rg0.j1.e().j(new c9(this));
        }
    }
}
