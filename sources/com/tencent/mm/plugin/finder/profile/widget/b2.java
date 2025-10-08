package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import dz0.w6;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class b2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ d2 f117624d;

    public b2(d2 d2Var) {
        this.f117624d = d2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        b2 b2Var;
        j9 j9Var = (j9) obj;
        StringBuilder sb6 = new StringBuilder("member reddot [SHOW NEW] red=");
        boolean z16 = true;
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeaderMemberWidget", sb6.toString(), null);
        if (j9Var == null || !j9Var.f99557a) {
            b2Var = this;
            z16 = false;
        } else {
            b2Var = this;
        }
        d2 d2Var = b2Var.f117624d;
        if (!z16 || !d2Var.f117675b) {
            d2Var.a().N.f429253e.setVisibility(8);
            d2Var.a().O.f429253e.setVisibility(8);
            return;
        }
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("AuthorProfileMemberShipZone");
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("AuthorProfileMemberShipZone");
        if (kr2VarG0 != null && raVarI0 != null) {
            fk2.q2.f230565a.e("3", raVarI0, kr2VarG0, 1, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
        }
        d2Var.a().N.f429253e.setVisibility(0);
        d2Var.a().O.f429253e.setVisibility(0);
    }
}
