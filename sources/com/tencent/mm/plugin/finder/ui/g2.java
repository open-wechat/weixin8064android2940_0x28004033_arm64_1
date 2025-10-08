package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f121598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f121599e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(Context context, boolean z16) {
        super(1);
        this.f121598d = context;
        this.f121599e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        String strS = nt0.w1.s();
        intent.putExtra("Contact_User", strS);
        if (strS != null) {
            if (strS.length() > 0) {
                intent.putExtra("CONTACT_INFO_UI_SOURCE", 22);
                oq4.l.j(this.f121598d, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            }
        }
        if (this.f121599e) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.Mc((fk2.f3) mVarC, this.f121598d, 12L, 5L, false, 0, 0, null, 120, null);
        }
        return oh5.f0.f319900a;
    }
}
