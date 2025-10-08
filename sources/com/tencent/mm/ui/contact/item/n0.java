package com.tencent.mm.ui.contact.item;

import android.content.Context;

/* loaded from: classes7.dex */
public class n0 extends d {

    /* renamed from: x, reason: collision with root package name */
    public String f193980x;

    /* renamed from: y, reason: collision with root package name */
    public final m0 f193981y;

    /* renamed from: z, reason: collision with root package name */
    public final l0 f193982z;

    public n0(int i16) {
        super(0, i16);
        this.f193981y = new m0(this);
        this.f193982z = new l0(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return this.f193981y;
    }
}
