package com.tencent.mm.plugin.label.ui.searchContact;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ContactManagerUI contactManagerUI) {
        super(0);
        this.f134879d = contactManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        ContactManagerUI contactManagerUI = this.f134879d;
        String str = contactManagerUI.f134835o;
        if (str != null) {
            return new f(str, contactManagerUI.f134836p);
        }
        return null;
    }
}
