package com.tencent.mm.plugin.finder.assist;

import org.chromium.net.NetError;
import wq4.nt2;
import wq4.qt2;

/* loaded from: classes.dex */
public final class v3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ di5.r f97127a;

    /* renamed from: b */
    public final /* synthetic */ String f97128b;

    public v3(di5.r rVar, String str) {
        this.f97127a = rVar;
        this.f97128b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        nt2 nt2Var;
        nt2 nt2Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        di5.r rVar = this.f97127a;
        if (i16 == 0 && fVar.f66521b == 0) {
            qt2 qt2Var = (qt2) fVar.f66523d;
            if ((qt2Var != null ? (nt2) qt2Var.getCustom(1) : null) != null) {
                if (md2.j4.f304079a.E()) {
                    qt2 qt2Var2 = (qt2) fVar.f66523d;
                    String string = (qt2Var2 == null || (nt2Var2 = (nt2) qt2Var2.getCustom(1)) == null) ? null : nt2Var2.getString(3);
                    if (string == null || string.length() == 0) {
                        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "img is empty", 0).show();
                    }
                }
                StringBuilder sb6 = new StringBuilder("imgUrl: ");
                qt2 qt2Var3 = (qt2) fVar.f66523d;
                sb6.append((qt2Var3 == null || (nt2Var = (nt2) qt2Var3.getCustom(1)) == null) ? null : nt2Var.getString(3));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMpLinkVerifier", sb6.toString(), null);
                qt2 qt2Var4 = (qt2) fVar.f66523d;
                rVar.E(0, "", this.f97128b, qt2Var4 != null ? (nt2) qt2Var4.getCustom(1) : null);
            } else {
                rVar.E(Integer.valueOf(NetError.ERR_CACHE_MISS), "", "", null);
            }
        } else {
            rVar.E(Integer.valueOf(fVar.f66521b), fVar.f66522c, "", null);
        }
        return oh5.f0.f319900a;
    }
}
