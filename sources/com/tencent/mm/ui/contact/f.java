package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class f implements o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193763a;

    public f(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193763a = addressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.o3
    public void a(int i16) {
        p3 p3Var = this.f193763a.G;
        if (p3Var == null) {
            return;
        }
        if (i16 <= 0) {
            p3Var.setVisibility(8);
        } else {
            p3Var.setVisibility(0);
        }
    }
}
