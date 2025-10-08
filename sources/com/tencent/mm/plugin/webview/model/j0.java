package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import nt0.w6;
import nt0.x7;

/* loaded from: classes8.dex */
public abstract class j0 {

    /* renamed from: a */
    public static final List f172918a = new LinkedList();

    public static void a(Context context, String str, String str2, h0 h0Var) {
        if (context == null || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "context or username is null", null);
            if (h0Var != null) {
                h0Var.a(str, false);
                return;
            }
            return;
        }
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "acc not ready", null);
            if (h0Var != null) {
                h0Var.a(str, false);
                return;
            }
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        String strK2 = d3VarN != null ? d3VarN.k2() : "";
        if (!x8.K0(strK2)) {
            b(context, str, str2, strK2, h0Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "displayname is nil, should pull from service", null);
            ((w6) x7.a()).a(str, "", new e0(h0Var, str, context, str2));
        }
    }

    public static void b(Context context, String str, String str2, String str3, h0 h0Var) throws NoSuchAlgorithmException {
        boolean z16;
        Cursor cursorQuery;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content:///favorites?notify=true"), new String[]{FFmpegMetadataRetriever.METADATA_KEY_TITLE, "iconResource"}, "title=?", new String[]{str3}, null);
        } catch (Exception unused) {
        }
        if (cursorQuery != null) {
            z16 = cursorQuery.getCount() > 0;
            cursorQuery.close();
        } else {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewShrotcutManager", "shortcut has exist", null);
            if (h0Var != null) {
                h0Var.a(str, true);
                return;
            }
            return;
        }
        f0 f0Var = new f0(str, context, h0Var, str2, str3);
        LinkedList linkedList = (LinkedList) f172918a;
        linkedList.add(f0Var);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(f0Var);
        Bitmap bitmapF = f(context, str);
        if (bitmapF == null || bitmapF.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "getAvatarBitmap fail, bmp is null, start timer.", null);
            new com.tencent.mm.sdk.platformtools.e4(new i0(new g0(f0Var, h0Var, str)), false).c(5000L, 5000L);
            return;
        }
        linkedList.remove(f0Var);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().n(f0Var);
        Intent intentC = c(context, str, str2, str3, bitmapF, true);
        if (intentC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "intent is null", null);
            if (h0Var != null) {
                h0Var.a(str, false);
                return;
            }
            return;
        }
        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
        qi1.c.a(context, intentC, null, null, false);
        if (h0Var != null) {
            h0Var.a(str, true);
        }
    }

    public static Intent c(Context context, String str, String str2, String str3, Bitmap bitmap, boolean z16) throws NoSuchAlgorithmException {
        String strG;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewShrotcutManager", "buildIntent, install = %b", Boolean.valueOf(z16));
        if (bitmap == null && z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "no bmp", null);
            return null;
        }
        String strE = e(str);
        if (x8.K0(strE)) {
            return null;
        }
        Intent intent = new Intent(z16 ? "com.android.launcher.action.INSTALL_SHORTCUT" : "com.android.launcher.action.UNINSTALL_SHORTCUT");
        intent.putExtra("android.intent.extra.shortcut.NAME", str3);
        intent.putExtra("duplicate", false);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
        if (q0VarQ0 != null) {
            strG = rj.k.g((str3 + q0VarQ0.d()).getBytes());
        } else {
            strG = "";
        }
        Intent intent2 = new Intent("com.tencent.mm.action.WX_SHORTCUT");
        intent2.putExtra("type", 2);
        intent2.putExtra(gl.d4.COL_ID, strE);
        intent2.putExtra("ext_info", e(str2));
        intent2.putExtra("ext_info_1", e(str3));
        intent2.putExtra("token", d(str2, "" + rg0.j1.b().h()));
        intent2.putExtra("digest", strG);
        intent2.setPackage(context.getPackageName());
        intent2.addFlags(67108864);
        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
        return intent;
    }

    public static String d(String str, String str2) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rj.k.g(str.getBytes()));
        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
        sb6.append(qi1.c.h(str2, str));
        return rj.k.g(sb6.toString().getBytes());
    }

    public static String e(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        String str2 = "" + rg0.j1.b().h() + "_" + System.currentTimeMillis();
        ((l90.e) hVar).getClass();
        String strH = qi1.c.h(str, str2);
        if (x8.K0(strH)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("shortcut_");
        m90.h hVar2 = (m90.h) bv4.n0.c(m90.h.class);
        byte[] bytes = strH.getBytes();
        ((l90.e) hVar2).getClass();
        sb6.append(qi1.c.o(bytes));
        return sb6.toString();
    }

    public static Bitmap f(Context context, String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null || bitmapA.isRecycled()) {
            return bitmapA;
        }
        int i16 = (int) (context.getResources().getDisplayMetrics().density * 48.0f);
        return Bitmap.createScaledBitmap(bitmapA, i16, i16, false);
    }
}
