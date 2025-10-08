package com.tencent.mm.plugin.exdevice.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.tl3;
import wq4.ul3;

/* loaded from: classes10.dex */
public abstract class q0 {
    public static void a(zv1.b bVar, tl3 tl3Var, ul3 ul3Var) {
        if (bVar == null) {
            return;
        }
        if (ul3Var != null) {
            bVar.field_connProto = ul3Var.f411718g;
            bVar.field_connStrategy = ul3Var.f411719h;
            bVar.field_closeStrategy = ul3Var.f411720i;
            bVar.field_mac = ew1.i.h(ew1.i.k(ul3Var.f411717f));
            bVar.field_authKey = ul3Var.f411716e;
            bVar.field_brandName = ul3Var.f411715d;
            bVar.f248198y = ul3Var.f411724p;
            bVar.G = ul3Var.f411732x;
            bVar.D = ul3Var.f411729u;
            bVar.C = ul3Var.f411728t;
            bVar.B = ul3Var.f411727s;
            bVar.E = ul3Var.f411730v;
            bVar.f248199z = ul3Var.f411725q;
            bVar.F = ul3Var.f411731w;
            bVar.A = ul3Var.f411726r;
            bVar.H = ul3Var.f411733y;
            bVar.I = ul3Var.f411734z;
            bVar.f248179J = ul3Var.A;
            bVar.K = ul3Var.B;
            bVar.f248193t = true;
        }
        if (tl3Var != null) {
            bVar.field_deviceID = tl3Var.f410857e;
            bVar.field_deviceType = tl3Var.f410856d;
            bVar.field_md5Str = rj.k.g(new String(tl3Var.f410856d + tl3Var.f410857e).getBytes());
            if (x8.K0(bVar.field_brandName)) {
                bVar.field_brandName = tl3Var.f410856d;
            }
        }
    }

    public static boolean b(zv1.b bVar) {
        return bVar != null && (bVar.G & 1) == 1 && ej1.a.b();
    }

    public static boolean c(Context context, String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceLogic", "Jump to webview failed, url is null or nil.", null);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }
}
