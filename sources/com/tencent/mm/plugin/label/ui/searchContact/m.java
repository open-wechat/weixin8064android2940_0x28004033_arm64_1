package com.tencent.mm.plugin.label.ui.searchContact;

import pb3.n0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ContactManagerUI contactManagerUI) {
        super(0);
        this.f134886d = contactManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        ContactManagerUI contactManagerUI = this.f134886d;
        f fVarK6 = contactManagerUI.K6();
        if (fVarK6 != null) {
            return new ContactDataItemList(fVarK6, new n0(), contactManagerUI);
        }
        return null;
    }
}
