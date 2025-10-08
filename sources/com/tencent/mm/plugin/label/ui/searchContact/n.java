package com.tencent.mm.plugin.label.ui.searchContact;

import pb3.t0;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ContactManagerUI contactManagerUI) {
        super(0);
        this.f134887d = contactManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        final ContactManagerUI contactManagerUI = this.f134887d;
        ContactDataItemList contactDataItemListL6 = contactManagerUI.L6();
        if (contactDataItemListL6 == null) {
            return null;
        }
        t0 t0Var = new t0(contactDataItemListL6, new c75.s() { // from class: com.tencent.mm.plugin.label.ui.searchContact.ContactManagerUI$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new e(contactManagerUI.L6());
            }
        }, false);
        t0Var.setHasStableIds(true);
        return t0Var;
    }
}
