package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class c0 implements d8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193698a;

    public c0(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193698a = addressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.d8
    public void a(int i16) {
        AddressUI.AddressUIFragment addressUIFragment = this.f193698a;
        f8 f8Var = addressUIFragment.F;
        if (f8Var == null || addressUIFragment.f193388z == null) {
            return;
        }
        if (i16 <= 0) {
            f8Var.setVisibility(8);
            addressUIFragment.f193388z.c(true);
        } else {
            f8Var.setVisibility(0);
            addressUIFragment.f193388z.c(false);
        }
    }
}
