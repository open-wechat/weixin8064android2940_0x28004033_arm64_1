package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class b0 implements e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193679a;

    public b0(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193679a = addressUIFragment;
    }

    @Override // com.tencent.mm.ui.contact.e8
    public void a(boolean z16) {
        BizContactEntranceView bizContactEntranceView = this.f193679a.f193388z;
        if (bizContactEntranceView == null) {
            return;
        }
        bizContactEntranceView.c(!z16);
    }
}
