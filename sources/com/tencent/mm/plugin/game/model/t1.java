package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import vv2.i6;

/* loaded from: classes9.dex */
public abstract class t1 {
    public static b a(vv2.h hVar) {
        i6 i6Var;
        if (hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBData", "Invalid pb object", null);
            return null;
        }
        if (x8.K0(hVar.f386430d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBData", "No AppID field, abort", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePBData", "Parsing AppID: %s", hVar.f386430d);
        b bVar = new b();
        bVar.field_appId = hVar.f386430d;
        bVar.field_appName = hVar.f386432f;
        bVar.field_appIconUrl = hVar.f386431e;
        bVar.field_appType = ",1,";
        bVar.field_packageName = hVar.f386436m;
        bVar.field_appVersion = hVar.f386445v;
        bVar.field_appInfoFlag = hVar.f386440q;
        vv2.b0 b0Var = hVar.f386438o;
        if (b0Var != null) {
            bVar.I0(b0Var.f386281d);
            bVar.G0(hVar.f386438o.f386282e);
            bVar.F0(hVar.f386438o.f386285h);
            bVar.J0(hVar.f386438o.f386283f);
            vv2.b0 b0Var2 = hVar.f386438o;
            bVar.f131789r2 = b0Var2.f386287m;
            bVar.f131790s2 = b0Var2.f386286i;
            bVar.f131791t2 = b0Var2.f386288n;
        }
        vv2.b0 b0Var3 = hVar.f386438o;
        if (b0Var3 != null && (i6Var = b0Var3.f386284g) != null) {
            bVar.W = i6Var.f386511d;
            bVar.A = true;
            bVar.X = i6Var.f386512e;
            bVar.A = true;
            bVar.U = i6Var.f386513f;
            bVar.A = true;
            bVar.V = i6Var.f386514g;
            bVar.A = true;
            bVar.Z = i6Var.f386516i;
            bVar.A = true;
        }
        bVar.f131774c2 = hVar.f386433g;
        bVar.f131773b2 = hVar.f386434h;
        bVar.Z1 = hVar.f386439p;
        bVar.f131775d2 = hVar.f386435i;
        bVar.f131782k2 = hVar.f386437n;
        bVar.f131777f2 = hVar.f386441r;
        bVar.f131778g2 = hVar.f386442s;
        bVar.f131785n2 = hVar.f386448y;
        bVar.f131792u2 = hVar.A;
        bVar.f131793v2 = hVar.B;
        return bVar;
    }
}
