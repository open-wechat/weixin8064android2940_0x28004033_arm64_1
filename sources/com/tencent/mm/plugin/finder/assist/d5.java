package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;

/* loaded from: classes2.dex */
public final class d5 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ String f96613a;

    /* renamed from: b */
    public final /* synthetic */ Context f96614b;

    public d5(String str, Context context) {
        this.f96613a = str;
        this.f96614b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = g5.f96698b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        g5.f96698b = null;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            FinderContact contact = ((FinderUserPageResponse) fVar.f66523d).getContact();
            String username = contact != null ? contact.getUsername() : null;
            if (username == null || username.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "realUsername empty", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "realUsername:" + username, null);
                Intent intent = new Intent();
                intent.putExtra("finder_username", username);
                String str = this.f96613a;
                intent.putExtra("key_extra_info", str);
                String strRb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(11, 8, 32, intent);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21140, strRb, str, 0, username);
                }
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(strRb);
                ((j0) bv4.n0.c(j0.class)).pe(this.f96614b, intent);
            }
        }
        return oh5.f0.f319900a;
    }
}
