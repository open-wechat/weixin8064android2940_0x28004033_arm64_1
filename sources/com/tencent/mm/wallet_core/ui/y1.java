package com.tencent.mm.wallet_core.ui;

import android.content.Context;

/* loaded from: classes7.dex */
public class y1 extends com.tencent.mm.ui.contact.item.d {
    public final w1 A;

    /* renamed from: x, reason: collision with root package name */
    public String f200914x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f200915y;

    /* renamed from: z, reason: collision with root package name */
    public final x1 f200916z;

    public y1(int i16) {
        super(0, i16);
        this.f200916z = new x1(this);
        this.A = new w1(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, com.tencent.mm.ui.contact.item.b bVar) {
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public com.tencent.mm.ui.contact.item.c b() {
        return this.f200916z;
    }
}
