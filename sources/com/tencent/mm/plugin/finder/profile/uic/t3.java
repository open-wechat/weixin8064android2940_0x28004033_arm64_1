package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes2.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(g4 g4Var) {
        super(1);
        this.f117342d = g4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", nt0.w1.s());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 22);
        oq4.l.j(this.f117342d.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        g4.P3(this.f117342d, "to_profile", 0, null, 0, null, 30, null);
        return oh5.f0.f319900a;
    }
}
